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