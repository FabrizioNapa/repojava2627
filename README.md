# Ejercicios de Programación en Java — DAW (2026/2027)

![Java 17](https://img.shields.io/badge/Java-17-orange)
![Maven](https://img.shields.io/badge/build-Maven-blue)
![JUnit 5](https://img.shields.io/badge/tests-JUnit%205-green)

Repositorio con las prácticas, ejercicios, simulacros de examen y pruebas unitarias de **Java** que voy desarrollando en el Ciclo Formativo de Grado Superior en **Desarrollo de Aplicaciones Web (DAW)**, modalidad intensiva, en el **IES Pío Baroja** (Madrid).

El proyecto usa **Maven** y avanza desde los fundamentos del lenguaje hasta la Programación Orientada a Objetos (clases, encapsulamiento, herencia, polimorfismo y abstracción).

---

## Tabla de contenidos

- [Contenidos por unidad](#contenidos-por-unidad)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Ejercicios destacados](#ejercicios-destacados)
- [Tecnologías y dependencias](#tecnologías-y-dependencias)
- [Requisitos](#requisitos)
- [Pruebas unitarias](#pruebas-unitarias)
- [Estado del repositorio](#estado-del-repositorio)

---

## Contenidos por unidad

| Unidad | Paquete | Qué se practica |
|--------|---------|-----------------|
| **UT1** — Introducción a la programación | `ut1IntroProg` | Variables, tipos primitivos, operadores, conversiones de tipo (*casting*), entrada por consola con `Scanner` y primeras condiciones (mayoría de edad, par/impar, media, circunferencia...). |
| **UT2** — Estructuras de control | `ut2EstructControl` | `if`/`else`, `switch`, bucles `for`, `while` y `do-while`. Ejercicios clásicos: tabla de multiplicar, factorial, números primos, conversión decimal-binario, caja registradora, cadenas y estadísticas. |
| **UT3** — Fundamentos de POO | `ut3FundaPOO` | Clases, objetos, atributos, constructores, métodos, encapsulamiento (`private` + getters/setters), atributos `static` y relaciones entre clases (asociación). |
| **UT4** — POO avanzada | `ut4POO` | Herencia, polimorfismo, clases abstractas, sobrescritura (`@Override`), `enum`, validación con excepciones (`IllegalArgumentException`) y uso de librerías externas. |

---

## Estructura del proyecto

```text
repojava2627/
├── src/
│   ├── main/java/
│   │   ├── ut1IntroProg/          # Fundamentos: variables, operadores, entrada/salida
│   │   ├── ut2EstructControl/     # Condicionales y bucles (ejercicios y simulacros de examen)
│   │   ├── ut3FundaPOO/           # Clases y objetos
│   │   │   ├── adif/              #   Trenes: Locomotora, Vagon, Maquinista, Mecanico, JefeEstacion
│   │   │   ├── cine/              #   Simulacro: Cine, Sala, Pelicula   (incluye README con el enunciado)
│   │   │   ├── exaut3/            #   Examen UT3: Academia, Alumno, Curso (incluye README con el enunciado)
│   │   │   ├── simula/            #   Simulacro: TiendaVideojuegos, Cliente, Videojuego (incluye README)
│   │   │   └── Liga/              #   Liga de fútbol: EquipoFutbol, Portero, Defensa, Centrocampista, Delantero, Entrenador
│   │   └── ut4POO/                # Herencia, abstracción y polimorfismo
│   │       ├── animales/          #   Herencia básica
│   │       ├── animalabstract/    #   Clase abstracta Animal
│   │       ├── geometria/         #   Figura, Circulo, Rectangulo, Triangulo
│   │       ├── tiendaelec/        #   Electrodomestico y Television
│   │       ├── tiendaelecv1/      #   Versión mejorada con enum Marca
│   │       ├── profesores/        #   Profesor (abstracta), ProfesorTitular, ProfesorInterino
│   │       ├── costesFlota/       #   Vehiculo (abstracta), furgoneta eléctrica, moto de gasolina + gráfico
│   │       ├── Encriptador/       #   Cifrado de contraseñas con Jasypt
│   │       ├── gramola/           #   Generación de sonido con javax.sound
│   │       └── game/              #   Piedra, papel o tijera (usa una librería externa del curso)
│   └── test/java/                 # Tests JUnit 5, con la misma estructura de paquetes
│       └── ut1IntroProg/ ut2EstructControl/ ut3FundaPOO/ ut4POO/
├── pom.xml                        # Configuración y dependencias de Maven
└── README.md
```

---

## Ejercicios destacados

- **Cine (`ut3FundaPOO.cine`)** — Simulación de una sala de cine: precios por tipo de entrada con `switch`, venta de entradas "todo o nada" y venta parcial con `while`, y ocupación de la sala dibujada con `for`. El enunciado completo, con diagrama de clases, está en su propio [README](src/main/java/ut3FundaPOO/cine/README.md).
- **Academia (`ut3FundaPOO.exaut3`)** — Examen de la UT3: relación `Academia → Alumno → Curso` y contador estático de cursos. Ver [enunciado](src/main/java/ut3FundaPOO/exaut3/README.md).
- **Tienda de videojuegos (`ut3FundaPOO.simula`)** — Simulacro de la UT3 con asociación entre clases y atributo `static`. Ver [enunciado](src/main/java/ut3FundaPOO/simula/README.md).
- **Costes de flota (`ut4POO.costesFlota`)** — Jerarquía con clase abstracta `Vehiculo` y dos implementaciones que calculan el coste de una ruta. `ComparativaCostesMain` genera un gráfico de líneas con **JFreeChart** comparando costes por distancia.
- **Profesores (`ut4POO.profesores`)** — Clase abstracta con un `enum` de asignaturas, método abstracto `importeNomina` y `equals` sobrescrito.
- **Encriptador (`ut4POO.Encriptador`)** — Servicio que cifra y verifica contraseñas con **Jasypt**.

---

## Tecnologías y dependencias

| Herramienta | Versión | Uso |
|-------------|---------|-----|
| Java (JDK) | 17 | Lenguaje |
| Maven | — | Gestión del proyecto y dependencias |
| JUnit Jupiter | 5.10.2 | Tests unitarios |
| Mockito | 5.11.0 | *Mocks* en tests |
| JFreeChart | 1.5.6 | Gráficos (`costesFlota`) |
| Jasypt | 1.9.3 | Cifrado de contraseñas |
| Jakarta XML Bind + JAXB | 3.0.1 / 3.0.2 | Declaradas para trabajar con XML |
| Gson | 2.10.1 | Declarada para generar JSON |

---

## Requisitos

- **JDK 17** o superior
- **Eclipse IDE** (el proyecto está configurado como proyecto Maven de Eclipse; se ejecuta todo desde ahí)

---

## Pruebas unitarias

Los tests están en `src/test/java` y usan **JUnit 5**. Cada simulacro de examen incluye su batería de pruebas con puntuación (por ejemplo, 5 pruebas de 2 puntos = 10 puntos).

---

## Estado del repositorio

Es un repositorio **en construcción**, que crece a medida que avanza el curso.

- [x] UT1 — Introducción a la programación
- [x] UT2 — Estructuras de control
- [x] UT3 — Fundamentos de POO
- [x] UT4 — POO avanzada (herencia, abstracción, polimorfismo)

**Notas:**

- El paquete `ut4POO.game` importa `pio.daw.catalog.game`, una librería del curso que no está declarada en el `pom.xml`, por lo que ese paquete no compila con Maven hasta añadirla como dependencia.
- Varias clases de `src/main/java` terminadas en `Test` (por ejemplo `ContadorTest` o `AnimalTest`) son programas de prueba con método `main`, no tests de JUnit. Los tests automáticos están en `src/test/java`.

---

## Autor

**Fabrizio Napa** — Estudiante de DAW · [GitHub](https://github.com/FabrizioNapa)
