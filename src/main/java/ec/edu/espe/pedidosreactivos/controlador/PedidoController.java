package ec.edu.espe.pedidosreactivos.controlador;

import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import ec.edu.espe.pedidosreactivos.servicio.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public Flux<Pedido> listar(){
        return pedidoService.listar();
    }

    @GetMapping("/aprobados")
    public Flux<Pedido> listarAprobados(){
        return pedidoService.listarAprobados();
    }

    @GetMapping("/clientes-aprobados")
    public Mono<List<String>> clientesAprobados(){
        return pedidoService.clientesAprobados();
    }

    @GetMapping("/estado")
    public Mono<String> estado(){
        return pedidoService.estado();
    }

    @GetMapping(value = "/eventos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<Pedido>> eventos(){
        return pedidoService.emitirEventos()
                .map(pedido -> ServerSentEvent.<Pedido>builder(pedido)
                        .id(String.valueOf(pedido.id()))
                        .event("pedido").build());
    }

    @GetMapping("/{id}")
    public Mono<Pedido> buscarPorId(@PathVariable Long id){
        return pedidoService.buscarPorId(id);
    }

}
