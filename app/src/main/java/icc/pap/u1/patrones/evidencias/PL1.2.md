
#  SnakeLab — Minijuego con patrones de diseño

## Integrantes

- Sebastian Arenillas
- Jorge Luis Padilla
- Jordan Sagbay

## Descripción
SnakeLab es un videojuego de escritorio desarrollado en Java Swing. Consiste en controlar una serpiente dentro de un tablero de 20 × 20 casillas, consumir alimentos, aumentar la puntuación y evitar colisiones.

## Funcionalidades
- Movimiento mediante las flechas del teclado.
- Crecimiento de la serpiente y sistema de puntuación.
- Detección de colisiones.
- Controles para iniciar, pausar, reanudar y reiniciar.
- Generación manual y aleatoria de comida.
- Alimentos normales y especiales.
- Efectos de puntuación doble y velocidad.

## Patrones de diseño implementados

### 1. State (Comportamiento)
Controla los estados de la partida mediante:
- EstadoPreparado
- EstadoJugando
- EstadoPausado
- EstadoTerminado

Permite controlar las operaciones y transiciones según el estado actual.

### 2. Decorator (Estructural)
Permite incorporar efectos especiales sin modificar las reglas originales:
- DecoradorPuntuacionDoble.
- DecoradorVelocidad.

Los efectos pueden combinarse mediante composición.

### 3. Prototype (Creacional)
Permite crear nuevos alimentos mediante la clonación de objetos prototipo.

Clases principales:
- Comida.
- RegistroComidas.

### Patrón complementario: Observer
Notifica a la interfaz gráfica cuando cambian la puntuación, el estado o los alimentos consumidos.

**Versión de compilación:** Java 21.

**Versión mínima prevista:** Java 21, pendiente de verificar mediante la ejecución del JAR.

## Diseño del proyecto

**Mockup:** 
![alt text](Prototipo.png)

**Diagrama UML:** 
![alt text](diagrama-clases.svg)

## Evidencias de ejecución

CA01. Abrir SnakeLab
- Operación: Ejecutar la aplicación.
- Resultado esperado: Se visualiza el tablero y la partida inicia en estado PREPARADO, sin movimiento.
- Evidencia:
![alt text](CA01.png)

CA02. Iniciar y cambiar dirección
- Operación: Presionar Iniciar y utilizar las flechas del teclado.
- Resultado esperado: La serpiente se desplaza y no permite un giro directo de 180°.
- Evidencia:
![alt text](CA02.png)

CA03. Pausar y reanudar
- Operación: Iniciar la partida, pausarla y posteriormente reanudarla.
- Resultado esperado: La serpiente conserva su posición durante la pausa y los efectos no reducen su duración mientras está pausada.
- Evidencia:
![alt text](CA03.png)

CA04. Colisión con el borde
- Operación: Dirigir la serpiente hacia uno de los límites del tablero.
- Resultado esperado: La partida cambia al estado TERMINADO y detiene el movimiento.
- Evidencia:
![alt text](CA04.png)

CA05. Colisión con el cuerpo
- Operación: Dirigir la serpiente contra uno de sus propios segmentos.
- Resultado esperado: La partida finaliza al producirse la colisión.
- Evidencia:
![alt text](CA05.png)

CA06. Consumir comida normal
- Operación: Consumir una comida de tipo NORMAL.
- Resultado esperado: La serpiente aumenta su longitud y se actualiza el puntaje.
- Evidencia:
![alt text](CA06.png)

CA07. Ubicar comida manualmente
- Operación: Seleccionar un tipo de comida, ingresar X e Y y presionar Ubicar comida.
- Resultado esperado: La comida aparece exactamente en las coordenadas ingresadas, siempre que estén libres.
- Evidencia:
![alt text](CA07.png)

CA08. Validar coordenadas incorrectas
- Operación: Ingresar texto no numérico o coordenadas fuera de los límites del tablero.
- Resultado esperado: Se rechaza la operación y se conserva la comida existente.
- Evidencia:
![alt text](CA08.png)

CA09. Ubicar comida sobre la serpiente
- Operación: Ingresar coordenadas que coincidan con una casilla ocupada por la serpiente.
- Resultado esperado: Se rechaza la ubicación y se conserva la comida anterior.
- Evidencia:
![alt text](CA09.png)

CA10. Generar comida aleatoria
- Operación: Presionar el botón Aleatoria.
- Resultado esperado: La comida aparece dentro del tablero y fuera del cuerpo de la serpiente.
- Evidencia:
![alt text](CA10.png)

CA11. Tablero sin casillas disponibles
- Operación: Intentar generar comida cuando todas las casillas disponibles están ocupadas.
- Resultado esperado: El sistema informa que el tablero está completo y realiza una transición coherente de la partida.
- Evidencia:
![alt text](CA11.png)

CA12. Activar puntuación doble
- Operación: Consumir una comida de tipo PUNTUACION_DOBLE.
- Resultado esperado: Se activa el efecto de puntuación doble y se modifica el puntaje durante su vigencia.
- Evidencia:
![alt text](CA12.png)

CA13. Activar efecto de velocidad
- Operación: Consumir una comida de tipo VELOCIDAD.
- Resultado esperado: Se activa el efecto y disminuye el intervalo de desplazamiento.
- Evidencia:
![alt text](CA13.png)

CA14. Mantener ambos efectos activos
- Operación: Consumir una comida de puntuación doble y otra de velocidad antes de que expire el primer efecto.
- Resultado esperado: Los dos decoradores funcionan simultáneamente y finalizan al completar su duración.
- Evidencia:
![alt text](CA14.png)

CA15. Reiniciar la partida
- Operación: Iniciar una partida, acumular puntos y activar efectos; después presionar Reiniciar.
- Resultado esperado: Se restablecen la serpiente, el puntaje, la velocidad, la comida y los efectos. La partida vuelve a PREPARADO.
- Evidencia:
![alt text](CA15.png)

CA16. Ejecutar el patrón Prototype
- Operación: Crear una comida mediante el registro de prototipos y utilizarla en el tablero.
- Resultado esperado: RegistroComidas obtiene el prototipo correspondiente, genera una copia mediante clone() y asigna las coordenadas solicitadas.
- Evidencia:
![alt text](CA16.png)

CA17. Ejecutar SnakeLab.jar desde terminal
- Operación: Ejecutar java -jar SnakeLab.jar desde la raíz del repositorio, sin iniciar el IDE.
- Resultado esperado: La aplicación se abre correctamente utilizando una versión de Java compatible.
- Evidencia:
![alt text](CA17.png)

## Conclusiones

1. El patrón State permite organizar y controlar correctamente los estados y las transiciones de la partida.
2. Decorator facilita incorporar y combinar efectos especiales sin modificar las reglas base del juego.
3. Prototype permite crear alimentos mediante la clonación de prototipos, mejorando la reutilización del código.
4. El patron Observer perimite que Partida avise cuando cambia el juego y VistaJuego se actualice sola, sin que Partida sepa quién la está viendo ni tenga que preguntar a cada rato.


## 7. JAR ejecutable

**Mínimo para ejecutar:** Java 21

### Ejecutar 
```bash
java -jar SnakeLab.jar

