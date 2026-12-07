# PRÁCTICA UT4-POO y Maven: Comparativa de costes de climatización (`gestion-climatizacion`)

# Objetivo

Practicar **Programación Orientada a Objetos (POO)** en Java (clases abstractas, encapsulación con validaciones, herencia, polimorfismo y sobrescritura de `toString()`) integrando una librería externa (**JFreeChart**) mediante **Maven** (`pom.xml`) para generar un **gráfico de barras** comparativo de costes.

La aplicación permitirá comparar el coste de uso de distintos equipos de climatización (bombas de calor y calefactores de gas) según las horas de funcionamiento.

Todas las clases deberán pertenecer al siguiente paquete:

```java
package ut4POO.climatizacion;
```

---

# Requisitos

Se deberán implementar las siguientes clases:

- `Climatizador` (clase abstracta)
- `BombaCalor`
- `CalefactorGas`
- `ComparativaClimatizacionMain` (se proporciona su código)

Dependencia de **JFreeChart** que debe estar declarada en el `pom.xml`:

```xml
<dependency>
    <groupId>org.jfree</groupId>
    <artifactId>jfreechart</artifactId>
    <version>1.5.6</version>
</dependency>
```

---

# Diagrama de clases

```text
┌─────────────────────────────────────────────┐
│ <<abstract>>                                │
│ Climatizador                                │
├─────────────────────────────────────────────┤
│ Atributos                                   │
│ - codigo : String                           │
│ - potenciaKw : double                       │
│ - enFuncionamiento : boolean                │
├─────────────────────────────────────────────┤
│ Métodos                                     │
│ + Climatizador(                             │
│     codigo:String,                          │
│     potenciaKw:double,                      │
│     enFuncionamiento:boolean)               │
│ + calcularCosteUso(                         │
│     horas:double,                           │
│     precioUnidad:double)                    │
│     : double  {abstract}                    │
│ + getCodigo() : String                      │
│ + getPotenciaKw() : double                  │
│ + isEnFuncionamiento() : boolean            │
│ + setCodigo(codigo:String) : void           │
│ + setPotenciaKw(                            │
│     potenciaKw:double) : void               │
│ + setEnFuncionamiento(                      │
│     enFuncionamiento:boolean) : void        │
└─────────────────────────────────────────────┘
            △                      △
            │ hereda de            │ hereda de
            │ Climatizador         │ Climatizador
┌───────────────────────────────┐  ┌───────────────────────────────┐
│ BombaCalor                    │  │ CalefactorGas                 │
├───────────────────────────────┤  ├───────────────────────────────┤
│ Atributos                     │  │ Atributos                     │
│ - kwhPorHora : double         │  │ - m3PorHora : double          │
│ - cop : double                │  ├───────────────────────────────┤
├───────────────────────────────┤  │ Métodos                       │
│ Métodos                       │  │ + CalefactorGas(              │
│ + BombaCalor(                 │  │     ...datos de Climatizador, │
│     ...datos de Climatizador, │  │     m3PorHora:double)         │
│     kwhPorHora:double,        │  │ + calcularCosteUso(           │
│     cop:double)               │  │     horas:double,             │
│ + calcularCosteUso(           │  │     precioUnidad:double)      │
│     horas:double,             │  │     : double                  │
│     precioUnidad:double)      │  │ + toString() : String         │
│     : double                  │  └───────────────────────────────┘
│ + toString() : String         │
└───────────────────────────────┘
```

---

# Clase Climatizador

Clase abstracta que representa un equipo de climatización. **No se puede instanciar**.

## Atributos

```java
private String codigo;
private double potenciaKw;
private boolean enFuncionamiento;
```

## Constructor

```java
public Climatizador(String codigo,
                    double potenciaKw,
                    boolean enFuncionamiento)
```

## Validaciones (en constructor y *setters*)

| Atributo | Condición | Si no se cumple |
|----------|-----------|-----------------|
| `codigo` | No nulo ni vacío | `IllegalArgumentException` |
| `potenciaKw` | Mayor que `0` | `IllegalArgumentException` |
| `enFuncionamiento` | Sin validación | — |

> **Truco:** llama a los *setters* desde el constructor para no repetir las validaciones.

## Métodos

```java
public abstract double calcularCosteUso(double horas,
                                        double precioUnidad);

public String getCodigo();

public double getPotenciaKw();

public boolean isEnFuncionamiento();

public void setCodigo(String codigo);

public void setPotenciaKw(double potenciaKw);

public void setEnFuncionamiento(boolean enFuncionamiento);
```

Cada subclase deberá validar en `calcularCosteUso()` que `horas > 0` y `precioUnidad > 0`, lanzando `IllegalArgumentException` en caso contrario.

---

# Clase BombaCalor

Representa una bomba de calor eléctrica. Hereda de `Climatizador` (no se usan interfaces).

## Atributos

```java
private double kwhPorHora;
private double cop;
```

## Constructor

```java
public BombaCalor(String codigo,
                  double potenciaKw,
                  boolean enFuncionamiento,
                  double kwhPorHora,
                  double cop)
```

Deberá llamar al constructor de la clase padre mediante `super(...)`.

## Validaciones

- `kwhPorHora`: mayor que `0`.
- `cop` (coeficiente de rendimiento): mayor que `1`.

En ambos casos se lanzará `IllegalArgumentException` si no se cumple.

## Métodos

```java
@Override
public double calcularCosteUso(double horas,
                               double precioUnidad);

@Override
public String toString();
```

La bomba de calor aprovecha su rendimiento (COP), por lo que consume menos electricidad de la nominal. El precio de la energía es `precioUnidad` (€/kWh):

```text
coste = horas × (kwhPorHora / cop) × precioUnidad
```

### toString

Deberá devolver exactamente el siguiente formato:

```text
BombaCalor [codigo=BC-001, potenciaKw=3.5, enFuncionamiento=true, kwhPorHora=2.4, cop=3.0]
```

---

# Clase CalefactorGas

Representa un calefactor de gas. Hereda de `Climatizador` (no se usan interfaces).

## Atributos

```java
private double m3PorHora;
```

## Constructor

```java
public CalefactorGas(String codigo,
                     double potenciaKw,
                     boolean enFuncionamiento,
                     double m3PorHora)
```

Deberá llamar al constructor de la clase padre mediante `super(...)`.

## Validaciones

- `m3PorHora`: mayor que `0` (`IllegalArgumentException` si no se cumple).

## Métodos

```java
@Override
public double calcularCosteUso(double horas,
                               double precioUnidad);

@Override
public String toString();
```

El precio del gas es `precioUnidad` (€/m³):

```text
coste = horas × m3PorHora × precioUnidad
```

### toString

Deberá devolver exactamente el siguiente formato:

```text
CalefactorGas [codigo=CG-001, potenciaKw=9.0, enFuncionamiento=true, m3PorHora=0.35]
```

---

# Clase ComparativaClimatizacionMain

Clase principal que:

- Define las constantes de tarifa `COSTE_KWH` (€/kWh) y `COSTE_GAS_M3` (€/m³).
- Instancia **2 ejemplos de `BombaCalor`** y **2 ejemplos de `CalefactorGas`**.
- Calcula los costes para varias duraciones de uso y genera un **gráfico de barras** (`comparativa_climatizacion.png`) mediante **JFreeChart**.

Copia este código en `src/main/java/ut4POO/climatizacion/ComparativaClimatizacionMain.java`:

```java
package ut4POO.climatizacion;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ComparativaClimatizacionMain {

    public static final double COSTE_KWH = 0.17;
    public static final double COSTE_GAS_M3 = 1.12;

    public static void main(String[] args) throws IOException {
        // codigo, potenciaKw, enFuncionamiento, consumo, (cop)
        List<Climatizador> equipos = List.of(
            new BombaCalor("BC-001", 3.5, true, 2.4, 3.0),
            new BombaCalor("BC-002", 5.0, false, 3.2, 3.8),
            new CalefactorGas("CG-001", 9.0, true, 0.35),
            new CalefactorGas("CG-002", 12.0, false, 0.48)
        );

        for (Climatizador c : equipos) {
            System.out.println(c);
        }

        double[] horasUso = {1, 2, 4, 6, 8, 12};
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Climatizador c : equipos) {
            double precioUnidad = (c instanceof BombaCalor)
                ? COSTE_KWH
                : COSTE_GAS_M3;

            for (double h : horasUso) {
                double coste = c.calcularCosteUso(h, precioUnidad);
                dataset.addValue(coste, c.getCodigo(), (int) h + " h");
            }
        }

        JFreeChart grafico = ChartFactory.createBarChart(
            "Comparativa de coste por horas de uso",
            "Horas de uso",
            "Coste (€)",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );

        File salida = new File("comparativa_climatizacion.png");
        ChartUtils.saveChartAsPNG(salida, grafico, 900, 550);

        System.out.println("Gráfico generado en: " + salida.getAbsolutePath());
    }
}
```

---

# Compilación y ejecución con Maven

Para compilar el proyecto desde la raíz:

```bash
mvn compile
```

Para ejecutar los tests:

```bash
mvn test
```

---

# Ejemplo de resultados

Con las tarifas `COSTE_KWH = 0.17` y `COSTE_GAS_M3 = 1.12`:

| Equipo | Horas | Cálculo | Coste |
|--------|-------|---------|-------|
| `BombaCalor` (2.4 kWh/h, COP 3.0) | 10 | 10 × (2.4 / 3.0) × 0.17 | **1.36 €** |
| `CalefactorGas` (0.35 m³/h) | 10 | 10 × 0.35 × 1.12 | **3.92 €** |

---

# Evaluación mediante JUnit

La práctica será corregida automáticamente mediante un conjunto de pruebas **JUnit 5**.

Las pruebas comprobarán:

1. Cálculo del coste de `BombaCalor`.
2. Cálculo del coste de `CalefactorGas`.
3. Validaciones de los constructores.
4. Validaciones de los *setters* y de `calcularCosteUso()`.
5. Polimorfismo, getters/setters y formato de `toString()`.

Cada prueba tendrá un valor de **2 puntos**, obteniendo un máximo de **10 puntos**.

---

# JUnit Test utilizado para la corrección

```java
package ut4POO.climatizacion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
class ClimatizadorTest {

    @Test
    @DisplayName("Prueba 1 (2 puntos): Coste de una BombaCalor")
    void testCosteBombaCalor() {

        BombaCalor bomba =
                new BombaCalor(
                        "BC-001",
                        3.5,
                        true,
                        2.4,
                        3.0);

        assertEquals(
                1.36,
                bomba.calcularCosteUso(10, 0.17),
                0.0001);
    }

    @Test
    @DisplayName("Prueba 2 (2 puntos): Coste de un CalefactorGas")
    void testCosteCalefactorGas() {

        CalefactorGas calefactor =
                new CalefactorGas(
                        "CG-001",
                        9.0,
                        true,
                        0.35);

        assertEquals(
                3.92,
                calefactor.calcularCosteUso(10, 1.12),
                0.0001);
    }

    @Test
    @DisplayName("Prueba 3 (2 puntos): Validaciones en los constructores")
    void testValidacionesConstructores() {

        // código vacío
        assertThrows(IllegalArgumentException.class,
                () -> new CalefactorGas("", 9.0, true, 0.35));

        // código nulo
        assertThrows(IllegalArgumentException.class,
                () -> new BombaCalor(null, 3.5, true, 2.4, 3.0));

        // potencia no válida
        assertThrows(IllegalArgumentException.class,
                () -> new CalefactorGas("CG-001", 0, true, 0.35));

        // kwhPorHora no válido
        assertThrows(IllegalArgumentException.class,
                () -> new BombaCalor("BC-001", 3.5, true, 0, 3.0));

        // COP no mayor que 1
        assertThrows(IllegalArgumentException.class,
                () -> new BombaCalor("BC-001", 3.5, true, 2.4, 1.0));

        // m3PorHora no válido
        assertThrows(IllegalArgumentException.class,
                () -> new CalefactorGas("CG-001", 9.0, true, -0.5));
    }

    @Test
    @DisplayName("Prueba 4 (2 puntos): Validaciones en setters y en calcularCosteUso")
    void testValidacionesSettersYCalculo() {

        BombaCalor bomba =
                new BombaCalor(
                        "BC-001",
                        3.5,
                        true,
                        2.4,
                        3.0);

        CalefactorGas calefactor =
                new CalefactorGas(
                        "CG-001",
                        9.0,
                        true,
                        0.35);

        assertThrows(IllegalArgumentException.class,
                () -> bomba.setCodigo(null));

        assertThrows(IllegalArgumentException.class,
                () -> bomba.setCodigo(""));

        assertThrows(IllegalArgumentException.class,
                () -> bomba.setPotenciaKw(0));

        assertThrows(IllegalArgumentException.class,
                () -> bomba.calcularCosteUso(0, 0.17));

        assertThrows(IllegalArgumentException.class,
                () -> bomba.calcularCosteUso(10, 0));

        assertThrows(IllegalArgumentException.class,
                () -> calefactor.calcularCosteUso(-1, 1.12));

        assertThrows(IllegalArgumentException.class,
                () -> calefactor.calcularCosteUso(10, -1.12));
    }

    @Test
    @DisplayName("Prueba 5 (2 puntos): Polimorfismo, getters/setters y toString")
    void testPolimorfismoYToString() {

        Climatizador equipo =
                new BombaCalor(
                        "BC-001",
                        3.5,
                        true,
                        2.4,
                        3.0);

        assertEquals("BC-001", equipo.getCodigo());
        assertEquals(3.5, equipo.getPotenciaKw(), 0.0001);
        assertTrue(equipo.isEnFuncionamiento());

        equipo.setEnFuncionamiento(false);
        assertFalse(equipo.isEnFuncionamiento());

        equipo.setPotenciaKw(4.0);
        assertEquals(4.0, equipo.getPotenciaKw(), 0.0001);

        String texto = equipo.toString();

        assertTrue(texto.contains("BC-001"));
        assertTrue(texto.contains("4.0"));
        assertTrue(texto.contains("false"));
        assertTrue(texto.contains("2.4"));
        assertTrue(texto.contains("3.0"));

        Climatizador gas =
                new CalefactorGas(
                        "CG-001",
                        9.0,
                        true,
                        0.35);

        assertTrue(gas.toString().contains("CG-001"));
        assertTrue(gas.toString().contains("0.35"));
    }

}
```

---

# Restricciones

- Todos los atributos deberán ser `private`.
- `Climatizador` deberá ser una clase `abstract`.
- No se permite el uso de interfaces.
- No se permite modificar el nombre de las clases ni de los atributos.
- No se permite modificar los nombres de los métodos indicados.
- Las validaciones deberán lanzar `IllegalArgumentException`.
- Los constructores de las subclases deberán utilizar `super(...)` y **guardar sus atributos propios** (`this.cop = cop;`).
- Los métodos sobrescritos deberán llevar la anotación `@Override`.

---

# Evaluación automática

Para superar correctamente la práctica es imprescindible:

- Respetar exactamente los nombres de las clases.
- Respetar exactamente los nombres de los atributos.
- Respetar exactamente las firmas de constructores y métodos.
- Mantener todas las clases dentro del paquete:

```java
package ut4POO.climatizacion;
```

Las pruebas automáticas verificarán el cálculo del coste en cada subclase, las validaciones con `IllegalArgumentException`, el polimorfismo a través de la clase abstracta y el formato de `toString()`.

---

# Para ir un paso más allá (opcional)

- Añade una tercera subclase `CalefactorElectrico` cuyo coste sea `horas × potenciaKw × precioUnidad`.
- Añade en `ComparativaClimatizacionMain` un método que devuelva el equipo **más barato** para un número de horas dado.
- Cambia el gráfico de barras por un gráfico lineal (`ChartFactory.createLineChart`) y compara el resultado.
