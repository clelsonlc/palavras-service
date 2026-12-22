package br.com.clelson.palavrasservice.controller;

import br.com.clelson.palavrasservice.dto.PalavraResponse;
import br.com.clelson.palavrasservice.service.PalavraService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PalavraControllerTest {
    @Mock
    private PalavraService palavraService;

    @InjectMocks
    private PalavraController palavraController;

    @Test
    @DisplayName("Deve retornar status 200 OK e o DTO com a palavra sorteada")
    void deveRetornarPalavraAleatoriaComSucesso() {
        when(palavraService.sortearPalavra()).thenReturn("algoritmo");

        ResponseEntity<PalavraResponse> response = palavraController.obterPalavraAleatoria();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("algoritmo", response.getBody().palavra());
        verify(palavraService, times(1)).sortearPalavra();
    }
}
