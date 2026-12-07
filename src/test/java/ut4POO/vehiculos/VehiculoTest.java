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