package ec.edu.espe.pedidosreactivos.funcional;


import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/********
 * Interfaces funcionales reutilizables para procesar pedidos
 ********/
public final class PedidoFunciones {

    private static final Logger LOG = LoggerFactory.getLogger(PedidoFunciones.class);

    public static final double TOTAL_MINIMO = 100.0;

    // Dado un pedido, indica si su estado es APROBADO
    public static final Predicate<Pedido> ES_APROBADO =
            pedido -> "APROBADO".equals(pedido.estado());

    // Dado un pedido, indica si su total es mayor o igual a 100
    public static final Predicate<Pedido> TOTAL_MAYOR_O_IGUAL_AL_MINIMO =
            pedido -> pedido.total() >= TOTAL_MINIMO;

    // Regla de negocio: pedido APROBADO con total mayor o igual a 100
    public static final Predicate<Pedido> APROBADO_CON_TOTAL_MINIMO =
            ES_APROBADO.and(TOTAL_MAYOR_O_IGUAL_AL_MINIMO);

    // Dado un pedido, devuelve el nombre del cliente en UPPER CASE
    public static final Function<Pedido, String> CLIENTE_EN_MAYUSCULAS =
            pedido -> pedido.cliente().toUpperCase(Locale.ROOT);

    // Recibe un pedido y muestra su resumen en consola
    public static final Consumer<Pedido> MOSTRAR_RESUMEN =
            pedido -> LOG.info("Pedido {} | {} | {} | {}", pedido.id(),
                    CLIENTE_EN_MAYUSCULAS.apply(pedido), pedido.estado(),
                    String.format(Locale.US, "%.2f", pedido.total())
                    );

    private PedidoFunciones(){}
}
