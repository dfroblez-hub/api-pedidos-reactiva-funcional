package ec.edu.espe.pedidosreactivos.excepcion;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;

import java.net.URI;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PedidoNoEncontradoException.class)
    public ProblemDetail manejarPedidoNoEncontrado(PedidoNoEncontradoException ex, ServerWebExchange exchange){
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problema.setTitle("Pedido no encontrado");
        problema.setInstance(URI.create(exchange.getRequest().getPath().value()));
        return problema;
    }
}
