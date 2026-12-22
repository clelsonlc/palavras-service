package br.com.clelson.palavrasservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Palavras Service API",
                version = "v1.0.0",
                description = """
                        Microsserviço responsável pelo carregamento em memória e fornecimento aleatório de palavras a partir de uma base em arquivo texto.
                        
                        **Características Arquiteturais:**
                        * **Baixa latência:** Leitura de disco realizada exclusivamente na inicialização (`@PostConstruct`).
                        * **Padronização de erros:** Respostas de falha estruturadas segundo a RFC 9457 (`ProblemDetail`).
                        * **Suporte a codificação:** Decodificação configurável via propriedades da aplicação com entrega padronizada em UTF-8.
                        """,
                contact = @Contact(
                        name = "Clelson",
                        url = "https://github.com/clelsonlc"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8081", description = "Ambiente Local de Desenvolvimento")
        }
)
public class OpenApiConfig {
}
