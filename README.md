# Interactividad y Layouts Anidados (Ejercicio 2)

Este proyecto evoluciona la interfaz básica añadiendo interactividad mediante eventos de usuario y organizando los componentes con múltiples contenedores de diseño.

## 🚀 Funcionalidades
* **Manejo de Eventos:** Implementa acciones de respuesta mediante el método `setOnAction`, permitiendo que la aplicación reaccione al clic del usuario.
* **Expresiones Lambda:** Utiliza sintaxis de Java 8+ (`event -> ...`) para definir el comportamiento de los botones de forma compacta y eficiente.
* **Layouts Combinados:** Organiza la interfaz utilizando una estructura jerárquica donde un `HBox` (horizontal) se anida dentro de un `VBox` (vertical).
* **Salida por Consola:** Demuestra la comunicación entre la interfaz gráfica (Frontend) y el flujo de datos lógico (Backend).

## 🛠️ Estructura técnica
El código profundiza en la gestión del grafo de escena (*Scene Graph*):
* **`setOnAction(EventHandler)`**: Registra un escuchador que se activa cuando ocurre un evento de acción (clic o pulsación de tecla espacio sobre el botón).
* **Anidación de Nodos**: El `VBox` actúa como el nodo raíz de la escena, conteniendo a su vez un `HBox` y un `Button`, lo que permite una disposición compleja de los elementos.
* **VBox (Vertical Box)**: Contenedor que apila sus nodos hijos verticalmente en una sola columna.
* **Separación de Eventos**: Cada instancia de `Button` tiene su propia lógica de evento independiente, demostrando la naturaleza modular de los objetos en JavaFX.