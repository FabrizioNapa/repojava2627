# EJERCICIO UT4-POO: Alquiler de Vehículos

# Objetivo

Desarrollar una aplicación Java utilizando los principios de la **Programación Orientada a Objetos (POO)**: herencia, clases abstractas, polimorfismo y enumerados.

La aplicación permitirá gestionar los vehículos de una empresa de alquiler, calculando el precio del alquiler según el tipo de vehículo (turismo o furgoneta) y comparando vehículos entre sí.

Todas las clases deberán pertenecer al siguiente paquete:

```java
package ut4POO.vehiculos;
```

---

# Requisitos

Se deberán implementar las siguientes clases:

- `Vehiculo` (clase abstracta, con el enumerado interno `Categorias`)
- `VehiculoTurismo`
- `VehiculoFurgoneta`

---

# Diagrama de clases

```text
┌─────────────────────────────────────────────┐
│ <<abstract>>                                │
│ Vehiculo                                    │
├─────────────────────────────────────────────┤
│ Atributos                                   │
│ - matricula : String                        │
│ - marca : String                            │
│ - modelo : String                           │
│ - anioFabricacion : int                     │
│ - precioAlquiler : float                    │
│ # categoria : Categorias                    │
├─────────────────────────────────────────────┤
│ Métodos                                     │
│ + Vehiculo(                                 │
│     matricula:String,                       │
│     marca:String,                           │
│     modelo:String,                          │
│     anioFabricacion:int,                    │
│     categoria:Categorias)                   │
│ + importeAlquiler(                          │
│     tarifaDiaria:float,                     │
│     dias:int) : void  {abstract}            │
│ + getPrecioAlquiler() : float               │
│ + setPrecioAlquiler(                        │
│     precioAlquiler:float) : void            │
│ + equals(obj:Object) : boolean              │
│ + toString() : String                       │
└──────────────┬──────────────────────────────┘
               │ usa (categoria)
               ▼
┌─────────────────────────────────────────────┐
│ <<enum>>                                    │
│ Categorias                                  │
├─────────────────────────────────────────────┤
│ ECONOMICO                                   │
│ COMPACTO                                    │
│ FAMILIAR                                    │
│ LUJO                                        │
│ DEPORTIVO                                   │
└─────────────────────────────────────────────┘

            △ hereda de Vehiculo △
            │                    │
┌───────────┴─────────────────┐  ┌───────────┴─────────────────┐
│ VehiculoTurismo             │  │ VehiculoFurgoneta           │
├─────────────────────────────┤  ├─────────────────────────────┤
│ Atributos                   │  │ Atributos                   │
│ - numPlazas : int           │  │ - cargaMaximaKg : float     │
├─────────────────────────────┤  ├─────────────────────────────┤
│ Métodos                     │  │ Métodos                     │
│ + VehiculoTurismo(          │  │ + VehiculoFurgoneta(        │
│     ...datos de Vehiculo,   │  │     ...datos de Vehiculo,   │
│     numPlazas:int)          │  │     cargaMaximaKg:float)    │
│ + importeAlquiler(          │  │ + importeAlquiler(          │
│     tarifaDiaria:float,     │  │     tarifaDiaria:float,     │
│     dias:int) : void        │  │     dias:int) : void        │
└─────────────────────────────┘  └─────────────────────────────┘
```

---

# Clase Vehiculo

Clase abstracta que representa un vehículo de la empresa de alquiler. **No se puede instanciar**.

## Enumerado interno

```java
public enum Categorias {
    ECONOMICO, COMPACTO, FAMILIAR, LUJO, DEPORTIVO
}
```

## Atributos

```java
private String matricula;
private String marca;
private String modelo;
private int anioFabricacion;
private float precioAlquiler;

protected Categorias categoria;
```

## Constructor

```java
public Vehiculo(String matricula,
                String marca,
                String modelo,
                int anioFabricacion,
                Categorias categoria)
```

El precio de alquiler **no** se recibe por constructor. Se calculará posteriormente mediante `importeAlquiler()`.

## Métodos

```java
public abstract void importeAlquiler(float tarifaDiaria,
                                     int dias);

public float getPrecioAlquiler();

public void setPrecioAlquiler(float precioAlquiler);

public boolean equals(Object obj);

public String toString();
```

### equals

Dos vehículos son iguales si tienen el **mismo precio de alquiler**. Deberá utilizarse `instanceof` y casting, siguiendo el mismo esquema del ejercicio de los profesores.

### toString

Deberá devolver exactamente el siguiente formato:

```text
Vehiculo [matricula=1234ABC, marca=Seat, modelo=Leon, anioFabricacion=2022, precioAlquiler=145.0, categoria=FAMILIAR]
```

---

# Clase VehiculoTurismo

Representa un turismo. Hereda de `Vehiculo`.

## Atributos

```java
private int numPlazas;
```

## Constructor

```java
public VehiculoTurismo(String matricula,
                       String marca,
                       String modelo,
                       int anioFabricacion,
                       Categorias categoria,
                       int numPlazas)
```

Deberá llamar al constructor de la clase padre mediante `super(...)`.

## Métodos

```java
@Override
public void importeAlquiler(float tarifaDiaria,
                            int dias);
```

El precio se calcula como:

```text
precio = tarifaDiaria * dias + 5 * numPlazas
```

y se guarda mediante `setPrecioAlquiler()`.

---

# Clase VehiculoFurgoneta

Representa una furgoneta. Hereda de `Vehiculo`.

## Atributos

```java
private float cargaMaximaKg;
```

## Constructor

```java
public VehiculoFurgoneta(String matricula,
                         String marca,
                         String modelo,
                         int anioFabricacion,
                         Categorias categoria,
                         float cargaMaximaKg)
```

Deberá llamar al constructor de la clase padre mediante `super(...)`.

## Métodos

```java
@Override
public void importeAlquiler(float tarifaDiaria,
                            int dias);
```

El precio se calcula como:

```text
precio = tarifaDiaria * dias + 0.02 * cargaMaximaKg
```

y se guarda mediante `setPrecioAlquiler()`.

---

# Ejemplo de resultados

Con una tarifa diaria de **40 €** y **3 días** de alquiler:

| Vehículo            | Cálculo                | Importe   |
|---------------------|------------------------|-----------|
| `VehiculoTurismo` (5 plazas)       | 40 × 3 + 5 × 5       | **145.0** |
| `VehiculoFurgoneta` (1000 kg)      | 40 × 3 + 0.02 × 1000 | **140.0** |

`turismo.equals(furgoneta)` → `false`

---

# Evaluación mediante JUnit

La práctica será corregida automáticamente mediante un conjunto de pruebas **JUnit 5**.

No es necesario crear una clase `Main` ni un método `main()`.

Las pruebas comprobarán:

1. Cálculo del importe de alquiler de `VehiculoTurismo`.
2. Cálculo del importe de alquiler de `VehiculoFurgoneta`.
3. `equals` devuelve `false` con vehículos de distinto precio.
4. `equals` devuelve `true` con vehículos de igual precio.
5. Polimorfismo y formato de `toString()`.

Cada prueba tendrá un valor de **2 puntos**, obteniendo un máximo de **10 puntos**.

---

# JUnit Test utilizado para la corrección

```java
package ut4POO.vehiculos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ut4POO.vehiculos.Vehiculo.Categorias;

/**
 * Evaluación:
 *
 * Prueba 1 -> 2 puntos
 * Prueba 2 -> 2 puntos
 * Prueba 3 -> 2 puntos
 * Prueba 4 -> 2 puntos
 * Prueba 5 -> 2 puntos
 *
 * TOTAL -> 10 puntos
 */
class VehiculoTest {

    @Test
    @DisplayName("Prueba 1 (2 puntos): Importe de alquiler de un turismo")
    void testImporteTurismo() {

        VehiculoTurismo turismo =
                new VehiculoTurismo(
                        "1234ABC",
                        "Seat",
                        "Leon",
                        2022,
                        Categorias.FAMILIAR,
                        5);

        turismo.importeAlquiler(40f, 3);

        assertEquals(
                145.0f,
                turismo.getPrecioAlquiler(),
                0.001f);
    }

    @Test
    @DisplayName("Prueba 2 (2 puntos): Importe de alquiler de una furgoneta")
    void testImporteFurgoneta() {

        VehiculoFurgoneta furgoneta =
                new VehiculoFurgoneta(
                        "5678DEF",
                        "Renault",
                        "Kangoo",
                        2020,
                        Categorias.ECONOMICO,
                        1000f);

        furgoneta.importeAlquiler(40f, 3);

        assertEquals(
                140.0f,
                furgoneta.getPrecioAlquiler(),
                0.001f);
    }

    @Test
    @DisplayName("Prueba 3 (2 puntos): equals con vehículos de distinto precio")
    void testEqualsDistintoPrecio() {

        VehiculoTurismo turismo =
                new VehiculoTurismo(
                        "1234ABC",
                        "Seat",
                        "Leon",
                        2022,
                        Categorias.FAMILIAR,
                        5);

        VehiculoFurgoneta furgoneta =
                new VehiculoFurgoneta(
                        "5678DEF",
                        "Renault",
                        "Kangoo",
                        2020,
                        Categorias.ECONOMICO,
                        1000f);

        turismo.importeAlquiler(40f, 3);
        furgoneta.importeAlquiler(40f, 3);

        assertFalse(
                turismo.equals(furgoneta));
    }

    @Test
    @DisplayName("Prueba 4 (2 puntos): equals con vehículos de igual precio")
    void testEqualsMismoPrecio() {

        VehiculoTurismo turismo1 =
                new VehiculoTurismo(
                        "1111AAA",
                        "Seat",
                        "Ibiza",
                        2021,
                        Categorias.ECONOMICO,
                        4);

        VehiculoTurismo turismo2 =
                new VehiculoTurismo(
                        "2222BBB",
                        "Ford",
                        "Focus",
                        2023,
                        Categorias.COMPACTO,
                        4);

        turismo1.importeAlquiler(40f, 3);
        turismo2.importeAlquiler(40f, 3);

        assertTrue(
                turismo1.equals(turismo2));

        assertTrue(
                turismo1.equals(turismo1));

        assertFalse(
                turismo1.equals("no soy un vehiculo"));
    }

    @Test
    @DisplayName("Prueba 5 (2 puntos): Polimorfismo y toString")
    void testPolimorfismoYToString() {

        Vehiculo vehiculo =
                new VehiculoTurismo(
                        "1234ABC",
                        "Seat",
                        "Leon",
                        2022,
                        Categorias.FAMILIAR,
                        5);

        vehiculo.importeAlquiler(40f, 3);

        assertEquals(
                145.0f,
                vehiculo.getPrecioAlquiler(),
                0.001f);

        String texto = vehiculo.toString();

        assertTrue(texto.contains("1234ABC"));
        assertTrue(texto.contains("Seat"));
        assertTrue(texto.contains("Leon"));
        assertTrue(texto.contains("2022"));
        assertTrue(texto.contains("145.0"));
        assertTrue(texto.contains("FAMILIAR"));
    }

}
```

---

# Restricciones

- Todos los atributos deberán ser `private`, **excepto** `categoria`, que será `protected`.
- `Vehiculo` deberá ser una clase `abstract`.
- No se permite el uso de colecciones (`ArrayList`, `LinkedList`, etc.).
- No se permite modificar el nombre de las clases ni de los atributos.
- No se permite modificar los nombres de los métodos indicados.
- Los constructores de las subclases deberán utilizar `super(...)`.
- Los métodos sobrescritos deberán llevar la anotación `@Override`.

---

# Evaluación automática

Para superar correctamente la práctica es imprescindible:

- Respetar exactamente los nombres de las clases.
- Respetar exactamente los nombres de los atributos.
- Respetar exactamente las firmas de constructores y métodos.
- Mantener todas las clases dentro del paquete:

```java
package ut4POO.vehiculos;
```

Las pruebas automáticas verificarán el cálculo del importe en cada subclase, el funcionamiento de `equals`, el polimorfismo a través de la clase abstracta y el formato de `toString()`.

---

# Para ir un paso más allá (opcional)

- Añade a `Vehiculo` un método `getCategoria()`.
- Sobrescribe también `hashCode()` de forma coherente con `equals`. ¿Por qué deberían ir siempre juntos?
- Añade una tercera subclase `VehiculoMoto` con atributo `cilindrada` y un descuento de 10 € si la cilindrada es menor de 125.
