package br.com.clelson.palavrasservice.controller;

import br.com.clelson.palavrasservice.dto.PalavraResponse;
import br.com.clelson.palavrasservice.service.PalavraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/palavras")
public class PalavraController {
    private final PalavraService palavraService;

    public PalavraController(PalavraService palavraService) {
        this.palavraService = palavraService;
    }

    @GetMapping("/aleatoria")
    public ResponseEntity<PalavraResponse> obterPalavraAleatoria() {
        String palavra = palavraService.sortearPalavra();
        return ResponseEntity.ok(new PalavraResponse(palavra));
    }
}
