package br.com.clelson.palavrasservice.controller;

import br.com.clelson.palavrasservice.dto.PalavraResponse;
import br.com.clelson.palavrasservice.service.PalavraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/palavras")
@Tag(name = "Palavras", description = "Endpoints responsáveis pelo sorteio e fornecimento de palavras")
public class PalavraController {
    private final PalavraService palavraService;

    public PalavraController(PalavraService palavraService) {
        this.palavraService = palavraService;
    }

    @Operation(
            summary = "Sorteia uma palavra aleatória",
            description = """
                    Retorna uma única palavra selecionada aleatoriamente a partir de uma lista pré-carregada em memória.
                    
                    **Funcionamento Interno:**
                    * Na inicialização da aplicação (`@PostConstruct`), o serviço lê o arquivo texto configurado (`app.palavras.arquivo`) utilizando o charset definido (`app.palavras.encoding`), remove espaços nas extremidades e descarta linhas em branco.
                    * O sorteio utiliza `ThreadLocalRandom` diretamente sobre a lista em memória RAM, garantindo baixa latência e segurança em requisições concorrentes sem acesso ao disco.
                    * O retorno é padronizado em JSON com codificação `UTF-8`.
                    
                    **Condições e Restrições:**
                    * **Sem controle de repetição:** Como o sorteio é puramente aleatório, a mesma palavra pode ser retornada em chamadas consecutivas.
                    * **Lista estática em tempo de execução:** Alterações feitas no arquivo texto após a subida da aplicação não refletem nas respostas até que o microsserviço seja reiniciado.
                    * **Disponibilidade:** Caso o arquivo esteja vazio ou não contenha palavras válidas, a requisição falhará com status HTTP `503`.
                    """
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Palavra sorteada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PalavraResponse.class))
            ),
            @ApiResponse(
                    responseCode = "503",
                    description = "Serviço indisponível (nenhuma palavra carregada na lista para sorteio)",
                    content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno inesperado no servidor",
                    content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class))
            )
    })
    @GetMapping("/aleatoria")
    public ResponseEntity<PalavraResponse> obterPalavraAleatoria() {
        String palavra = palavraService.sortearPalavra();
        return ResponseEntity.ok(new PalavraResponse(palavra));
    }
}
