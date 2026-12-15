package ec.edu.espe.pedidosreactivos.repositorio;

import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PedidoRepository {
    private final List<Pedido> pedidos;

    // Constructor usado por Spring: Carga los 6 pedidos iniciales
    public PedidoRepository(){
        this(List.of(
                new Pedido(1L, "Sofía", 150.00, "APROBADO"),
                new Pedido(2L, "Luis", 100.00, "APROBADO"),
                new Pedido(3L, "Ana", 80.00, "APROBADO"),
                new Pedido(4L, "Sofía", 220.00, "APROBADO"),
                new Pedido(5L, "Carlos", 300.00, "PENDIENTE"),
                new Pedido(6L, "Ana", 120.00, "APROBADO")));
    }
    // Constructor usado por las pruebas unitarias para preparar datos propios
    public PedidoRepository(List<Pedido> pedidos){
        this.pedidos = List.copyOf(pedidos);
    }

    public List<Pedido> findAll(){
        return pedidos;
    }
}
