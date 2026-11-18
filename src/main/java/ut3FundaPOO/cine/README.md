# Simulacro UT3-POO: Cine# Simulacro UT3-POO: Cine

## Objetivo

Desarrollar una aplicación Java utilizando los principios de la **Programación Orientada a Objetos (POO)**, junto con **condicionales (`if`), `switch` y bucles (`for`, `while`)**.

La aplicación simulará un cine con una sala en la que se proyecta una película. Se podrán vender entradas de distintos tipos, comprobar si una persona tiene edad para ver la película y mostrar la ocupación de la sala.

Todas las clases deberán pertenecer al siguiente paquete:

```java
package ut3FundaPOO.cine;
```

---

# Requisitos

Se deberán implementar las siguientes clases:

- `Pelicula`
- `Sala`
- `Cine`

---

# Diagrama de clases

```text
┌─────────────────────────────────────┐
│                Cine                 │
├─────────────────────────────────────┤
│ Atributos                           │
│ - nombre : String                   │
│ - ciudad : String                   │
│ - sala : Sala                       │
├─────────────────────────────────────┤
│ Métodos                             │
│ + Cine(nombre:String,               │
│     ciudad:String)                  │
│ + registrarSala(sala:Sala) : void   │
│ + puedeEntrar(edad:int) : boolean   │
│ + getNombre() : String              │
│ + getCiudad() : String              │
│ + getSala() : Sala                  │
│ + toString() : String               │
└─────────────────┬───────────────────┘
                  │ contiene
                  ▼

┌─────────────────────────────────────┐
│                Sala                 │
├─────────────────────────────────────┤
│ Atributos                           │
│ - numero : int                      │
│ - aforo : int                       │
│ - entradasVendidas : int            │
│ - precioBase : double               │
│ - recaudacion : double              │
│ - pelicula : Pelicula               │
├─────────────────────────────────────┤
│ Métodos                             │
│ + Sala(numero:int, aforo:int,       │
│     precioBase:double,              │
│     pelicula:Pelicula)              │
│ + calcularPrecio(                   │
│     tipoEntrada:String) : double    │
│ + plazasLibres() : int              │
│ + venderEntradas(cantidad:int,      │
│     tipoEntrada:String) : boolean   │
│ + venderHastaCompletar(             │
│     solicitadas:int,                │
│     tipoEntrada:String) : int       │
│ + dibujarOcupacion() : String       │
│ + getNumero() : int                 │
│ + getAforo() : int                  │
│ + getEntradasVendidas() : int       │
│ + getPrecioBase() : double          │
│ + getRecaudacion() : double         │
│ + getPelicula() : Pelicula          │
│ + toString() : String               │
└─────────────────┬───────────────────┘
                  │ proyecta
                  ▼

┌─────────────────────────────────────┐
│              Pelicula               │
├─────────────────────────────────────┤
│ Atributos                           │
│ - titulo : String                   │
│ - duracion : int                    │
│ - clasificacion : String            │
│ - totalPeliculas : int {static}     │
├─────────────────────────────────────┤
│ Métodos                             │
│ + Pelicula(titulo:String,           │
│     duracion:int,                   │
│     clasificacion:String)           │
│ + esApta(edad:int) : boolean        │
│ + getTitulo() : String              │
│ + getDuracion() : int               │
│ + getClasificacion() : String       │
│ + getTotalPeliculas() : int         │
│   {static}                          │
│ + toString() : String               │
└─────────────────────────────────────┘
```

---

# Clase Pelicula

Representa una película que se proyecta en el cine.

## Atributos

```java
private String titulo;
private int duracion;          // en minutos
private String clasificacion;  // "TP", "+7", "+12", "+16" o "+18"

private static int totalPeliculas;
```

## Constructor

```java
public Pelicula(String titulo,
                int duracion,
                String clasificacion)
```

Cada vez que se cree un objeto `Pelicula`, deberá incrementarse el atributo estático `totalPeliculas`.

## Métodos

```java
public boolean esApta(int edad)
```

Indica si una persona de la edad recibida puede ver la película. **Debe resolverse con un `switch` sobre `clasificacion`:**

| Clasificación | Resultado |
|---------------|-----------|
| `"TP"`        | `true` para cualquier edad |
| `"+7"`        | `true` si `edad >= 7` |
| `"+12"`       | `true` si `edad >= 12` |
| `"+16"`       | `true` si `edad >= 16` |
| `"+18"`       | `true` si `edad >= 18` |
| cualquier otra | `false` |

```java
public static int getTotalPeliculas()
```

Debe ser estático.

```java
public String toString()
```

Formato: `Pelicula [titulo=..., duracion=..., clasificacion=...]`

---

# Clase Sala

Representa una sala del cine donde se proyecta una película y se venden entradas.

## Atributos

```java
private int numero;
private int aforo;              // número total de plazas de la sala
private int entradasVendidas;   // plazas ocupadas
private double precioBase;      // precio de una entrada de tipo "NORMAL"
private double recaudacion;     // dinero total ingresado por las entradas vendidas

private Pelicula pelicula;
```

El atributo `precioBase` es el precio de una entrada normal. El resto de tipos de entrada se calculan a partir de él (con descuento o recargo), como se explica en `calcularPrecio()`.

## Constructor

```java
public Sala(int numero,
            int aforo,
            double precioBase,
            Pelicula pelicula)
```

`entradasVendidas` y `recaudacion` deben empezar en `0`.

## Métodos

### calcularPrecio

```java
public double calcularPrecio(String tipoEntrada)
```

Devuelve el precio de una entrada según su tipo. **Debe resolverse con un `switch`:**

| Tipo           | Precio |
|----------------|--------|
| `"NORMAL"`     | `precioBase` |
| `"ESTUDIANTE"` | `precioBase` con un 25 % de descuento (`precioBase * 0.75`) |
| `"JUBILADO"`   | la mitad de `precioBase` |
| `"VIP"`        | `precioBase` con un 50 % de recargo (`precioBase * 1.5`) |
| cualquier otro (`default`) | `-1` |

**¿Qué significa el `-1`?** Un precio nunca puede ser negativo, así que el valor `-1` se usa como señal de que el tipo de entrada recibido no existe (por ejemplo, `"GRATIS"` o `"normal"` en minúsculas). El método no imprime ni lanza ninguna excepción: simplemente devuelve `-1`.

Esta señal se aprovecha en `venderEntradas()`: si `calcularPrecio()` devuelve un valor menor que 0, el tipo no es válido y la venta se rechaza.

Ejemplo con `precioBase = 8.0`:

| Llamada | Resultado |
|---------|-----------|
| `calcularPrecio("NORMAL")` | `8.0` |
| `calcularPrecio("ESTUDIANTE")` | `6.0` |
| `calcularPrecio("JUBILADO")` | `4.0` |
| `calcularPrecio("VIP")` | `12.0` |
| `calcularPrecio("GRATIS")` | `-1.0` |

### plazasLibres

```java
public int plazasLibres()
```

Devuelve cuántas plazas quedan libres (`aforo - entradasVendidas`).

### venderEntradas

```java
public boolean venderEntradas(int cantidad,
                              String tipoEntrada)
```

Venta de todo o nada. Devuelve `false` y **no modifica nada** si:

- `cantidad` es menor o igual que 0.
- El tipo de entrada no es válido.
- No hay plazas libres suficientes para toda la cantidad.

En caso contrario, suma `cantidad` a `entradasVendidas`, suma `cantidad * precio` a `recaudacion` y devuelve `true`.

### venderHastaCompletar

```java
public int venderHastaCompletar(int solicitadas,
                                String tipoEntrada)
```

Vende entradas hasta alcanzar `solicitadas` o hasta que la sala se llene, lo que ocurra primero. Devuelve cuántas entradas se han vendido realmente. **Debe resolverse con un bucle `while`.**

**¿Qué significa "de una en una"?** En cada vuelta del bucle se vende **una sola entrada** (por ejemplo, reutilizando `venderEntradas(1, tipoEntrada)`). El bucle se repite mientras no se hayan vendido las `solicitadas` y todavía se pueda vender. Por eso, a diferencia de `venderEntradas()`, que es de todo o nada, este método hace ventas **parciales**: si se piden más entradas de las que caben, vende las que quedan y devuelve ese número.

Ejemplo con una sala de aforo 5 que ya tiene 2 entradas vendidas (quedan 3 plazas):

| Llamada | Entradas vendidas | Devuelve |
|---------|-------------------|----------|
| `venderHastaCompletar(10, "NORMAL")` | 3 (se llena la sala) | `3` |
| `venderHastaCompletar(2, "NORMAL")` | 2 | `2` |
| `venderHastaCompletar(3, "GRATIS")` | 0 (tipo no válido) | `0` |

### dibujarOcupacion

```java
public String dibujarOcupacion()
```

Devuelve un `String` con un carácter por cada plaza de la sala: `"X"` si está ocupada y `"O"` si está libre. **Debe resolverse con un bucle `for`.**

Ejemplo: una sala de aforo 5 con 2 entradas vendidas devuelve `"XXOOO"`.

### toString

```java
public String toString()
```

Formato: `Sala [numero=..., aforo=..., entradasVendidas=..., precioBase=..., recaudacion=..., pelicula=...]`

---

# Clase Cine

Representa el cine.

## Atributos

```java
private String nombre;
private String ciudad;

private Sala sala;
```

## Constructor

```java
public Cine(String nombre,
            String ciudad)
```

## Métodos

```java
public void registrarSala(Sala sala)
```

Almacena la referencia a la sala recibida como parámetro.

```java
public boolean puedeEntrar(int edad)
```

Devuelve `true` solo si el cine tiene sala, la sala tiene película y la película es apta para esa edad. Si falta la sala o la película, devuelve `false` (sin lanzar ninguna excepción).

```java
public String toString()
```

Formato: `Cine [nombre=..., ciudad=..., sala=...]`

---

# Programa principal de prueba con JUnit

Se proporciona el fichero `CineTest.java`, que valida el ejercicio con 5 pruebas:

| Prueba | Qué comprueba | Puntos |
|--------|---------------|--------|
| 1 | `Pelicula`: constructor, `esApta()` (switch) y contador estático | 2 |
| 2 | `Sala.calcularPrecio()` (switch) | 2 |
| 3 | `Sala.venderEntradas()` (condicionales) | 2 |
| 4 | `Sala.venderHastaCompletar()` y `dibujarOcupacion()` (bucles) | 2 |
| 5 | Relación completa `Cine` → `Sala` → `Pelicula` y `puedeEntrar()` | 2 |
| | **Total** | **10** |

---

# Restricciones

- Todos los atributos deberán ser `private`.
- No se permite el uso de colecciones (`ArrayList`, `LinkedList`, etc.) ni de arrays.
- No se permite modificar el nombre de las clases ni de los atributos.
- `calcularPrecio()` y `esApta()` deben usar `switch`.
- `venderHastaCompletar()` debe usar `while`.
- `dibujarOcupacion()` debe usar `for`.
- El contador estático deberá gestionarse mediante el atributo:

```java
private static int totalPeliculas;
```

- El método `getTotalPeliculas()` deberá ser estático.

---

# Evaluación automática

La práctica será corregida mediante un conjunto de pruebas automáticas utilizando **JUnit**.

Por este motivo es importante:

- Respetar exactamente los nombres de las clases.
- Respetar exactamente los nombres de los atributos.
- Respetar exactamente las firmas de los constructores y métodos indicados en el enunciado.
- Respetar exactamente los textos de los tipos de entrada y las clasificaciones (en mayúsculas, tal como aparecen).
- Mantener todas las clases dentro del paquete:

```java
ut3FundaPOO.cine
```