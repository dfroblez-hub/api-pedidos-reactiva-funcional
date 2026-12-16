package ec.edu.espe.pedidosreactivos.servicio;

import ec.edu.espe.pedidosreactivos.excepcion.PedidoNoEncontradoException;
import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import ec.edu.espe.pedidosreactivos.repositorio.PedidoRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;

import static ec.edu.espe.pedidosreactivos.funcional.PedidoFunciones.*;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final Supplier<String> mensajeEstado;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.mensajeEstado = ()-> "Servicio de pedidos operativo: "
                + pedidoRepository.findAll().size() + " pedidos en memoria";
    }

    // Stream API: Clientes de pedidos aprobados >= 100, en UPPERCASE, sin duplicados y ordenados
    public List<String> obtenerClientesAprobados(){
        return pedidoRepository.findAll().stream()
                .filter(APROBADO_CON_TOTAL_MINIMO)
                .map(CLIENTE_EN_MAYUSCULAS)
                .distinct()
                .sorted()
                .toList();
    }

    public Flux<Pedido> listar(){
        return Flux.fromIterable(pedidoRepository.findAll());
    }

    public Flux<Pedido> listarAprobados(){
        return listar()
                .filter(APROBADO_CON_TOTAL_MINIMO)
                .doOnNext(MOSTRAR_RESUMEN);
    }

    public Mono<Pedido> buscarPorId(Long id){
        return listar()
                .filter(pedido -> pedido.id().equals(id))
                .next()
                .switchIfEmpty(Mono.error( ()-> new PedidoNoEncontradoException(id)));
    }

    public Mono<List<String>> clientesAprobados(){
        return Mono.fromSupplier(this::obtenerClientesAprobados);
    }

    public Mono<String> estado(){
        return Mono.fromSupplier(mensajeEstado);
    }

    public Flux<Pedido> emitirEventos(){
        return listar().delayElements(Duration.ofSeconds(1));
    }
}
