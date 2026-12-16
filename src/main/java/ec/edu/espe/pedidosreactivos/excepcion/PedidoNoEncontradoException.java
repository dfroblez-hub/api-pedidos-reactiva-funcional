package ec.edu.espe.pedidosreactivos.excepcion;

public class PedidoNoEncontradoException extends RuntimeException {

    public PedidoNoEncontradoException(Long id){
        super("No existe un pedido con id " + id);
    }

}
