package br.com.clelson.palavrasservice.health;

import br.com.clelson.palavrasservice.service.PalavraService;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("palavras")
public class PalavrasHealthIndicator implements HealthIndicator {

    private final PalavraService palavraService;

    public PalavrasHealthIndicator(PalavraService palavraService) {
        this.palavraService = palavraService;
    }

    @Override
    public Health health() {
        int totalPalavras = palavraService.getTotalPalavras();

        if (totalPalavras > 0) {
            return Health.up()
                    .withDetail("totalPalavrasCarregadas", totalPalavras)
                    .withDetail("mensagem", "Base de palavras carregada e pronta para sorteio.")
                    .build();
        }

        return Health.down()
                .withDetail("totalPalavrasCarregadas", 0)
                .withDetail("motivo", "Nenhuma palavra válida foi carregada na memória.")
                .build();
    }
}
