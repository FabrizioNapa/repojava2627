# Ejercicios de Programación en Java — DAW (2026/2027)

Repositorio con las prácticas, ejercicios y pruebas unitarias de **Java** desarrollados durante el Ciclo Formativo de Grado Superior en **Desarrollo de Aplicaciones Web (DAW)** en el **IES Pío Baroja** (Madrid).

El proyecto está estructurado con **Maven** y cubre desde los fundamentos del lenguaje hasta la Programación Orientada a Objetos (clases, encapsulamiento, herencia y abstracción).

---

## Contenidos por unidad

* **UT1 — Introducción a la programación (`ut1IntroProg`):** variables, tipos de datos primitivos, operadores, conversiones de tipo y entrada/salida por consola.
* **UT2 — Estructuras de control (`ut2EstructControl`):** condicionales (`if`, `else`, `switch`) y bucles (`for`, `while`, `do-while`).
* **UT3 — Fundamentos de POO (`ut3FundaPOO`):** definición de clases, atributos, métodos, constructores y encapsulamiento aplicados a casos prácticos (`adif`, `cine`, `Liga`, `simula`).
* **UT4 — POO avanzada (`ut4POO`):** herencia, polimorfismo y clases abstractas (`animales`, `animalabstract`, `geometria`, `tiendaelec`, `tiendaelecv1`).
* **Pruebas unitarias (`src/test/java`):** baterías de tests para verificar el funcionamiento de las clases y métodos desarrollados.

---

## Estructura del proyecto

```text
repojava2627/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── ut1IntroProg/        # Fundamentos de programación
│   │       ├── ut2EstructControl/   # Condicionales y bucles
│   │       ├── ut3FundaPOO/         # Clases, objetos y encapsulamiento (adif, cine, Liga, simula)
│   │       └── ut4POO/              # Herencia y clases abstractas (animales, geometria, tiendaelec)
│   └── test/
│       └── java/                    # Tests unitarios por unidad temática
├── pom.xml                          # Configuración y dependencias de Maven
└── README.md
