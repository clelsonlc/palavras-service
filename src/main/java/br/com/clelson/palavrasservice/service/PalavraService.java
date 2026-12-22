package br.com.clelson.palavrasservice.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PalavraService {

    // Mantidos como atributos de classe para que as dependências injetadas no construtor
    // fiquem acessíveis ao método de inicialização (@PostConstruct), servindo de exemplo
    // didático do ciclo de vida dos beans no Spring.
    private final String nomeArquivo;
    private final Charset charsetArquivo;
    private List<String> palavras;

    public PalavraService(
            @Value("${app.palavras.arquivo:palavras.txt}") String nomeArquivo,
            @Value("${app.palavras.encoding:UTF-8}") String encoding) {
        this.nomeArquivo = nomeArquivo;
        try {
            this.charsetArquivo = Charset.forName(encoding);
        } catch (UnsupportedCharsetException e) {
            throw new IllegalArgumentException("Codificação inválida configurada em app.palavras.encoding: " + encoding, e);
        }
    }

    /**
     * Executado automaticamente pelo Spring logo após a construção do bean e a injeção
     * das dependências. Carrega o arquivo na memória uma única vez para evitar I/O a cada requisição.
     */
    @PostConstruct
    public void carregarPalavras() throws IOException {
        ClassPathResource resource = new ClassPathResource(nomeArquivo);

        if (!resource.exists())
            throw new FileNotFoundException("Arquivo de palavras não encontrado no classpath: " + nomeArquivo);

        // Decodifica os bytes do arquivo usando o charset configurado (ex: ISO-8859-1)
        // para que as Strings na memória já fiquem prontas para serialização em UTF-8.
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), charsetArquivo))) {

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

    public int getTotalPalavras() {
        return palavras == null ? 0 : palavras.size();
    }
}
