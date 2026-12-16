package ec.edu.espe.pedidosreactivos.funcional;

import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static ec.edu.espe.pedidosreactivos.funcional.PedidoFunciones.APROBADO_CON_TOTAL_MINIMO;
import static ec.edu.espe.pedidosreactivos.funcional.PedidoFunciones.CLIENTE_EN_MAYUSCULAS;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Pruebas unitarias de las interfaces funcionales")
public class PedidoFuncionesTest {

    @Test
    @DisplayName("Un pedido APROBADO con total exactamente 100 cumple la regla")
    void aprobadoConTotalAlMinimo_cumpleLaRegla(){
        // Arrange
        Pedido pedido = new Pedido(10L, "Luis", 100.00, "APROBADO");
        // Act
        boolean resultado = APROBADO_CON_TOTAL_MINIMO.test(pedido);
        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Un pedido APROBADO con total 99.99 no cumple la regla")
    void aprobadoConTotalMenorAlMinimo_noCumpleLaRegla(){
        // Arrange
        Pedido pedido = new Pedido(11L, "Ana", 99.99, "APROBADO");
        // Act
        boolean resultado = APROBADO_CON_TOTAL_MINIMO.test(pedido);
        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("La función convierte el nombre del cliente a mayúsculas")
    void clienteEnMayusculas_convierteElNombre(){
        // Arrange
        Pedido pedido = new Pedido(12L, "Sofía", 150.00, "APROBADO");
        // Act
        String nombre = CLIENTE_EN_MAYUSCULAS.apply(pedido);
        // Assert
        assertEquals("SOFÍA", nombre);
    }
}
