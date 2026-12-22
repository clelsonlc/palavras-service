package br.com.clelson.palavrasservice.controller;

import br.com.clelson.palavrasservice.exception.GlobalExceptionHandler;
import br.com.clelson.palavrasservice.service.PalavraService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PalavraController.class)
@Import(GlobalExceptionHandler.class)
class PalavraControllerWebTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PalavraService palavraService;

    @Test
    @DisplayName("Deve retornar JSON 503 quando PalavraService lançar IllegalStateException")
    void deveRetornar503QuandoListaVazia() throws Exception {
        when(palavraService.sortearPalavra())
                .thenThrow(new IllegalStateException("Nenhuma palavra disponível para sorteio."));

        mockMvc.perform(get("/api/v1/palavras/aleatoria"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.title").value("Serviço indisponível"))
                .andExpect(jsonPath("$.detail").value("Nenhuma palavra disponível para sorteio."))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    @DisplayName("Deve retornar JSON 404 ao chamar rota inexistente")
    void deveRetornar404ParaRotaInexistente() throws Exception {
        mockMvc.perform(get("/api/v1/palavras/nao-existe"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Recurso não encontrado"))
                .andExpect(jsonPath("$.detail").value("O endpoint solicitado não existe."))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
