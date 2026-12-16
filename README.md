# API reactiva de pedidos

API REST de consulta de pedidos desarrollada con **Spring Boot 4.2.0** y **Spring WebFlux** para el Taller Individual 2.1 de Programación Avanzada (ESPE, NRC 36759). Integra programación funcional (lambdas, interfaces funcionales y Streams API), programación reactiva (Mono y Flux) y pruebas automatizadas con JUnit 5, StepVerifier y WebTestClient.

Los pedidos se guardan en memoria, sin base de datos.

## Tecnologías

| Componente | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 4.2.0 |
| Spring WebFlux y Reactor Netty | Incluidos en Spring Boot |
| Project Reactor y reactor-test | 3.9 |
| JUnit | 5 (Jupiter) |
| Maven | Maven Wrapper incluido |

## Requisitos

- JDK 21 instalado y configurado en `JAVA_HOME`.
- Conexión a Internet en la primera ejecución, para descargar las dependencias.

## Ejecución

En Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

En Linux o macOS:

```bash
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Endpoints

| Método | Ruta | Respuesta | Tipo reactivo |
|---|---|---|---|
| GET | `/api/pedidos` | Todos los pedidos | `Flux<Pedido>` |
| GET | `/api/pedidos/aprobados` | Pedidos APROBADOS con total mayor o igual a 100 | `Flux<Pedido>` |
| GET | `/api/pedidos/{id}` | Un pedido, o 404 con `application/problem+json` si no existe | `Mono<Pedido>` |
| GET | `/api/pedidos/eventos` | Un evento SSE por pedido, uno por segundo | `Flux<ServerSentEvent<Pedido>>` |
| GET | `/api/pedidos/clientes-aprobados` | Clientes de pedidos aprobados, en mayúsculas, sin duplicados y ordenados | `Mono<List<String>>` |
| GET | `/api/pedidos/estado` | Mensaje de estado del servicio | `Mono<String>` |

Ejemplo de flujo SSE:

```powershell
curl.exe -N http://localhost:8080/api/pedidos/eventos
```

## Pruebas

```powershell
.\mvnw.cmd test
```

| Tipo | Clase | Cantidad |
|---|---|---|
| Unitarias | `PedidoFuncionesTest` | 3 |
| Unitarias (StepVerifier) | `PedidoServiceTest` | 6 |
| Integración (WebTestClient) | `PedidoControllerIntegrationTest` | 4 |
| Carga del contexto | `PedidosReactivosApplicationTests` | 1 |

## Estructura

```text
src/main/java/ec/edu/espe/pedidosreactivos
├── PedidosReactivosApplication.java
├── controlador/PedidoController.java
├── excepcion/GlobalExceptionHandler.java
├── excepcion/PedidoNoEncontradoException.java
├── funcional/PedidoFunciones.java
├── modelo/Pedido.java
├── repositorio/PedidoRepository.java
└── servicio/PedidoService.java
```

## Autor

Diego Fabricio Roblez Espinoza · Universidad de las Fuerzas Armadas ESPE
