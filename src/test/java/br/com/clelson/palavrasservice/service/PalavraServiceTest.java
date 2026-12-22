package br.com.clelson.palavrasservice.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PalavraServiceTest {
    @Test
    @DisplayName("Deve carregar palavras do arquivo e sortear uma palavra válida")
    void deveCarregarESortearPalavraValida() throws IOException {
        PalavraService service = new PalavraService("palavras-teste.txt", "UTF-8");
        service.carregarPalavras();

        String palavraSorteada = service.sortearPalavra();

        assertNotNull(palavraSorteada);
        assertTrue(List.of("java", "spring", "microsserviço").contains(palavraSorteada));
    }

    @Test
    @DisplayName("Deve lançar FileNotFoundException quando o arquivo não existir")
    void deveLancarExcecaoQuandoArquivoNaoExistir() {
        PalavraService service = new PalavraService("arquivo-inexistente.txt", "UTF-8");

        assertThrows(FileNotFoundException.class, service::carregarPalavras);
    }

    @Test
    @DisplayName("Deve lançar IllegalArgumentException quando a codificação for inválida")
    void deveLancarExcecaoQuandoEncodingForInvalido() {
        assertThrows(IllegalArgumentException.class,
                () -> new PalavraService("palavras-teste.txt", "ENCODING-INVALIDO"));
    }

    @Test
    @DisplayName("Deve lançar IllegalStateException ao tentar sortear de um arquivo vazio")
    void deveLancarExcecaoQuandoListaEstiverVazia() throws IOException {
        PalavraService service = new PalavraService("palavras-vazio.txt", "UTF-8");
        service.carregarPalavras();

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                service::sortearPalavra
        );

        assertEquals("Nenhuma palavra disponível para sorteio.", exception.getMessage());
    }
}
