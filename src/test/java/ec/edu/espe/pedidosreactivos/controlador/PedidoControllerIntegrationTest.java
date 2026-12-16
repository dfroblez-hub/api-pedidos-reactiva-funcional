package ec.edu.espe.pedidosreactivos.controlador;

import ec.edu.espe.pedidosreactivos.modelo.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
@DisplayName("Pruebas de integración HTTP de PedidoController")
public class PedidoControllerIntegrationTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    @DisplayName("GET /api/pedidos/aprobados responde 200 solo con aprobados >= 100")
    void aprobados_responde200(){
        webTestClient.get().uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBodyList(Pedido.class)
                .hasSize(4)
                .value(pedidos -> assertThat(pedidos).
                        allMatch(p->"APROBADO".equals(p.estado()) && p.total()>=100));
    }

    @Test
    @DisplayName("GET /api/pedidos/{id} inexistente responde 404 con ProblemDetail")
    void idInexistente_responde404(){
        webTestClient.get().uri("/api/pedidos/{id}", 99)
                .exchange()
                .expectStatus().isNotFound()
                .expectHeader().contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody()
                .jsonPath("$.status").isEqualTo(404)
                .jsonPath("$.detail").isEqualTo("No existe un pedido con id 99")
                .jsonPath("$.instance").isEqualTo("/api/pedidos/99");
    }

    @Test
    @DisplayName("GET /api/pedidos responde 200 con los 6 pedidos")
    void listar_responder200ConSeisPedidos(){
        webTestClient.get().uri("/api/pedidos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(6);
    }

    @Test
    @DisplayName("GET /api/pedidos/{id} existente responde 200 con el pedido")
    void idExistente_responde200(){
        webTestClient.get().uri("/api/pedidos/{id}",1)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.cliente").isEqualTo("Sofía");
    }
}
