package ec.edu.espe.pedidosreactivos.excepcion;

public class PedidoNoEncontradoExcepcion extends RuntimeException {

    public PedidoNoEncontradoExcepcion(Long id){
        super("No existe un pedido con id " + id);
    }

}
