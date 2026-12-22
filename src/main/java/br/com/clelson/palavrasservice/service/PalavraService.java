package br.com.clelson.palavrasservice.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PalavraService {
    private final String nomeArquivo;
    private List<String> palavras;

    public PalavraService(@Value("${app.palavras.arquivo:palavras.txt}") String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    @PostConstruct
    public void carregarPalavras() throws IOException {
        ClassPathResource resource = new ClassPathResource(nomeArquivo);

        if (!resource.exists())
            throw new FileNotFoundException("Arquivo de palavras não encontrado no classpath: " + nomeArquivo);

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

            this.palavras = reader.lines()
                    .map(String::trim)
                    .filter(linha -> !linha.isEmpty())
                    .toList();
        }
    }

    public String sortearPalavra() {
        if (palavras == null || palavras.isEmpty())
            throw new IllegalStateException("Nenhuma palavra disponível para sorteio.");
        int indice = ThreadLocalRandom.current().nextInt(palavras.size());
        return palavras.get(indice);
    }
}
