package ec.edu.espe.pedidosreactivos.servicio;

import ec.edu.espe.pedidosreactivos.excepcion.PedidoNoEncontradoException;
import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import ec.edu.espe.pedidosreactivos.repositorio.PedidoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Pruebas unitarias de PedidoService")
public class PedidoServiceTest {

    @Test
    @DisplayName("a) Filtra solo los pedidos APROBADOS con total >= 100")
    void listarAprobados_devuelveSoloAprobadosConTotalMinimo(){
        // Arrange
        PedidoService servicio = new PedidoService(new PedidoRepository());
        // Act
        var resultado = servicio.listarAprobados().map(Pedido::id);
        // Assert
        StepVerifier.create(resultado).
                    expectNext(1L, 2L, 4L, 6L)
                    .verifyComplete();
    }

    @Test
    @DisplayName("b) Excluye un pedido PENDIENTE aunque su total supere 100")
    void listarAprobados_excluyePedidoPendiente(){
        // Arrange
        Pedido pendiente = new Pedido(1L, "Carlos", 500.00, "PENDIENTE");
        Pedido aprobado = new Pedido(2L, "Luis", 150.00, "APROBADO");
        PedidoService servicio = new PedidoService(new PedidoRepository(List.of(pendiente, aprobado)));
        // Act
        var resultado = servicio.listarAprobados();
        // Assert
        StepVerifier.create(resultado).expectNext(aprobado).verifyComplete();
    }

    @Test
    @DisplayName("c) Ordena los nombres y elimina los duplicados sin modificar la colección original")
    void obtenerClientesAprobados_ordenaYEliminaDuplicados(){
        // Arrange
        PedidoRepository repositorio = new PedidoRepository();
        List<Pedido> originalAntes = List.copyOf(repositorio.findAll());
        PedidoService servicio = new PedidoService(repositorio);
        // Act
        List<String> clientes = servicio.obtenerClientesAprobados();
        // Assert
        assertEquals(List.of("ANA", "LUIS", "SOFÍA"), clientes);
        assertEquals(originalAntes, repositorio.findAll());
    }

    @Test
    @DisplayName("d) Un id inexistente emite PedidoNoEncontradoException")
    void buscarPorId_inexistente_emiteError() {
        // Arrange
        PedidoService servicio = new PedidoService(new PedidoRepository());
        // Act
        var resultado = servicio.buscarPorId(99L);
        // Assert
        StepVerifier.create(resultado)
                .expectErrorMatches(error-> error instanceof PedidoNoEncontradoException && error.getMessage().equals("No existe un pedido con id 99"))
                .verify();
    }

    @Test
    @DisplayName("Un id existente emite el pedido solicitado")
    void buscarPorId_existente_emitePedido(){
        // Arrange
        PedidoService servicio = new PedidoService(new PedidoRepository());
        // Act
        var resultado = servicio.buscarPorId(3L);
        // Assert
        StepVerifier.create(resultado)
                .expectNext(new Pedido(3L, "Ana", 80.00, "APROBADO"))
                .verifyComplete();
    }

    @Test
    @DisplayName("Los eventos se emiten 1 por segundo con tiempo virtual")
    void emitirEventos_emiteUnPedidoPorSegundo(){
        // Arrange
        PedidoService servicio = new PedidoService(new PedidoRepository());
        // Act y assert (Stepverifier con tiempo virtual, sin esperar 6 segundos reales)
        StepVerifier.withVirtualTime(servicio::emitirEventos)
                .expectSubscription()
                .expectNoEvent(Duration.ofSeconds(1))
                .expectNextMatches(pedido ->pedido.id() == 1L)
                .thenAwait(Duration.ofSeconds(5))
                .expectNextCount(5)
                .verifyComplete();
    }

}
