# Buscaminas en Consola — POO (Java 21)

Implementación en consola del juego **Buscaminas** desarrollada como Examen Práctico de **Programación Orientada a Objetos** (Universidad Politécnica Salesiana), aplicando arquitectura **MVC**, **TDD (Test-Driven Development)** con JUnit 5, manejo robusto de excepciones, persistencia binaria de partidas y principios de código limpio (**DRY / KISS**).

---

## Características del Juego

- **Tablero fijo de 10×10** (`A`–`J` en filas, `1`–`10` en columnas) con **10 minas** ubicadas aleatoriamente.
- **Símbolos del tablero**:
  - `.` : Casilla cubierta.
  - `V` : Espacio vacío descubierto (0 minas alrededor).
  - `1`–`8` : Cantidad de minas adyacentes (incluyendo diagonales).
  - `M` : Casilla marcada con bandera por el jugador.
  - `X` : Ubicación de una mina.
- **Revelado en cascada (BFS)** al descubrir una casilla sin minas adyacentes hasta encontrar casillas numeradas.
- **Marcado / desmarcado** de casillas sospechosas para evitar pisar minas accidentalmente.
- **Guardar y cargar partida** en formato binario (`.dat`) mediante serialización de objetos Java.
- **Validación y manejo robusto de errores** sin caídas ante entradas inválidas.

---

## Arquitectura del Proyecto (MVC + POO)

| Paquete | Responsabilidad | Clases / Interfaces |
| :--- | :--- | :--- |
| `buscaminas.app` | Punto de entrada de la aplicación | `Main` |
| `buscaminas.controlador` | Coordinación del flujo del juego, validaciones y excepciones | `ControladorJuego` |
| `buscaminas.vista` | Interacción con el usuario por consola | `VistaConsola` |
| `buscaminas.modelo` | Lógica de negocio, entidades, herencia y polimorfismo | `Casilla`, `CasillaMina`, `CasillaSegura`, `Tablero`, `Jugador`, `EstadoPartida`, `Marcable` |
| `buscaminas.persistencia` | Serialización y carga binaria de partidas | `IGestorPersistencia`, `GestorArchivos` |
| `buscaminas.excepciones` | Excepciones personalizadas de dominio y persistencia | `CasillaYaDescubiertaException`, `CasillaMarcadaException`, `CoordenadaInvalidaException`, `PersistenciaException` |

### Diagrama de Clases UML

![Diagrama de Clases UML](docs/diagrama_clases_uml.png)

> También disponible en formato vectorial: [diagrama_clases_uml.svg](docs/diagrama_clases_uml.svg).

---

## Requisitos e Instalación

- **Java JDK 21** (o superior; compatible con ejecución `JavaSE-21`).
- **Eclipse IDE** (con soporte JUnit 5 incluido en `.classpath`) o terminal con `javac` / `java`.

### Clonar el repositorio

```bash
git clone https://github.com/AngelCab97/ExmPractico-buscaminas-poo.git
cd ExmPractico-buscaminas-poo
```

---

## Cómo Compilar y Ejecutar

### Opción 1: Desde Eclipse IDE
1. `File` → `Import...` → `Existing Projects into Workspace` y selecciona la carpeta del proyecto.
2. Para ejecutar las **pruebas unitarias (28 tests JUnit 5)**: clic derecho en `test` → `Run As` → `JUnit Test`.
3. Para ejecutar el **juego**: abre `src/buscaminas/app/Main.java` → clic derecho → `Run As` → `Java Application`.

### Opción 2: Desde consola (Windows PowerShell)

```powershell
mkdir bin -Force
javac --release 21 -d bin (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp bin buscaminas.app.Main
```

---

## Cómo Jugar

1. En el **Menú Principal**, elige:
   - `1` para iniciar una **Nueva partida** (ingresa tu nombre).
   - `2` para **Cargar partida guardada** desde `partidas/buscaminas.dat`.
   - `3` para **Salir**.
2. Durante la partida, selecciona una acción:
   - `1` **Descubrir casilla**: ingresa una coordenada combinando fila (`A`–`J`) y columna (`1`–`10`), por ejemplo `A5` o `J10`.
   - `2` **Marcar / Desmarcar casilla**: coloca o retira una bandera `M` sobre una casilla cubierta.
   - `3` **Guardar partida**: almacena el estado actual (`Jugador` y `Tablero`) en archivo binario.
   - `4` **Volver al menú principal**.
3. **Victoria / Derrota**: ganas cuando descubres las **90 casillas seguras**; pierdes si descubres una mina (`X`).

### Ejemplo de Ejecución

```text
=========================================
          BUSCAMINAS EN CONSOLA          
=========================================

--- MENU PRINCIPAL ---
1. Nueva partida
2. Cargar partida guardada
3. Salir
Elige una opcion: 1
Ingresa tu nombre: Angel

Jugador: Angel | Movimientos: 1 | Minas: 10 | Marcadas: 1 | Seguras restantes: 74

      1   2   3   4   5   6   7   8   9  10
    +---+---+---+---+---+---+---+---+---+---+
  A | V | V | 1 | . | M | . | . | . | . | . |
    +---+---+---+---+---+---+---+---+---+---+
  B | V | V | 1 | 1 | 1 | . | . | . | . | . |
    +---+---+---+---+---+---+---+---+---+---+
  ...
Leyenda: [.] Cubierta | [V] Vacia | [1-8] Minas cerca | [M] Marcada | [X] Mina
```

---

## Pruebas Unitarias y Metodología TDD

El proyecto fue desarrollado aplicando **TDD (Red → Green → Refactor)** con **28 pruebas unitarias en JUnit 5** distribuidas en:
- `test/buscaminas/modelo/CasillaTest.java` (8 pruebas)
- `test/buscaminas/modelo/TableroTest.java` (10 pruebas)
- `test/buscaminas/modelo/JugadorTest.java` (4 pruebas)
- `test/buscaminas/persistencia/GestorArchivosTest.java` (4 pruebas con `@TempDir`)
- `test/buscaminas/controlador/ControladorJuegoTest.java` (2 pruebas de flujo y manejo de `InputMismatchException` / coordenadas inválidas)

---

## Autor

- **Ángel Cabrera** — `acabrerac11@est.ups.edu.ec`
- Repositorio: [https://github.com/AngelCab97/ExmPractico-buscaminas-poo](https://github.com/AngelCab97/ExmPractico-buscaminas-poo)
