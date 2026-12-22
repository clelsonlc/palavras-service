package br.com.clelson.palavrasservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objeto de resposta contendo a palavra sorteada")
public record PalavraResponse(
        @Schema(description = "Palavra selecionada aleatoriamente da base", example = "algoritmo")
        String palavra
) {
}
