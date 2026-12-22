package br.com.clelson.palavrasservice.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {
    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    @DisplayName("Deve retornar ProblemDetail com status 404 para NoResourceFoundException")
    void deveTratarNoResourceFoundException() {
        NoResourceFoundException exception = new NoResourceFoundException(
                HttpMethod.GET,
                "/rota-invalida",
                "rota-invalida"
        );

        ProblemDetail problem = handler.handleNotFound(exception);

        assertEquals(HttpStatus.NOT_FOUND.value(), problem.getStatus());
        assertEquals("Recurso não encontrado", problem.getTitle());
        assertEquals("O endpoint solicitado não existe.", problem.getDetail());
        assertNotNull(problem.getProperties());
        assertNotNull(problem.getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Deve retornar ProblemDetail com status 503 para IllegalStateException")
    void deveTratarIllegalStateException() {
        IllegalStateException exception = new IllegalStateException("Nenhuma palavra disponível para sorteio.");

        ProblemDetail problem = handler.handleIllegalState(exception);

        assertEquals(HttpStatus.SERVICE_UNAVAILABLE.value(), problem.getStatus());
        assertEquals("Serviço indisponível", problem.getTitle());
        assertEquals("Nenhuma palavra disponível para sorteio.", problem.getDetail());
        assertNotNull(problem.getProperties());
        assertNotNull(problem.getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Deve retornar ProblemDetail com status 500 para exceções genéricas")
    void deveTratarGenericException() {
        Exception exception = new RuntimeException("Falha inesperada de sistema");

        ProblemDetail problem = handler.handleGenericException(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), problem.getStatus());
        assertEquals("Erro interno", problem.getTitle());
        assertEquals("Ocorreu um erro interno inesperado no servidor.", problem.getDetail());
        assertNotNull(problem.getProperties());
        assertNotNull(problem.getProperties().get("timestamp"));
    }
}
