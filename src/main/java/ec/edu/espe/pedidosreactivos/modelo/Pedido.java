package ec.edu.espe.pedidosreactivos.modelo;

/********
 * Pedido registrado en la tienda
 * @param id        identificador único del pedido
 * @param cliente   nombre del cliente que realizó el pedido
 * @param total     valor total del pedido en dólares
 * @param estado    estado del pedido: APROBADO o PENDIENTE
 ********/

public record Pedido(Long id, String cliente, double total, String estado) {
}
