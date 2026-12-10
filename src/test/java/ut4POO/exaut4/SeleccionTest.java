package ut4POO.exaut4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

public class SeleccionTest {

    // Puntuación máxima = 10
    private static double puntos = 0.0;

    private static int testsCorrectos = 0;
    private static int testsIncorrectos = 0;

    // =====================================================
    // 1. IntegranteSeleccionXXX (2 puntos)
    // =====================================================
    @Test
    void testIntegranteSeleccion() {

        IntegranteSeleccionNapaPerez integrante =
                new IntegranteSeleccionNapaPerez(
                        1,
                        "Juan",
                        "XXX",
                        40);

        assertNotNull(integrante.toString());

        puntos += 2.0;
        testsCorrectos++;
    }
 // =====================================================
    // 2. JugadorXXX (1 punto)
    // =====================================================
    @Test
    void testJugador() {

        JugadorNapaPerez jugador =
                new JugadorNapaPerez(
                        10,
                        "Pau",
                        "Gasol",
                        35,
                        4,
                        "Pivot");

        assertNotNull(jugador.toString());

        puntos += 1.0;
        testsCorrectos++;
    }
 // =====================================================
    // 3. EntrenadorXXX (1 punto)
    // =====================================================
    @Test
    void testEntrenador() {

        EntrenadorNapaPerez entrenador =
                new EntrenadorNapaPerez(
                        20,
                        "Sergio",
                        "Scariolo",
                        55,
                        "FEB001");

        assertNotNull(entrenador.toString());

        puntos += 1.0;
        testsCorrectos++;
    }
 // =====================================================
    // 4. MasajistaXXX (1 punto)
    // =====================================================
    @Test
    void testMasajista() {

        MasajistaNapaPerez masajista =
                new MasajistaNapaPerez(
                        30,
                        "Luis",
                        "Perez",
                        45,
                        "Fisioterapia",
                        15);

        assertNotNull(masajista.toString());

        puntos += 1.0;
        testsCorrectos++;
    }

    // =====================================================
    // 5. Creación de objetos (2 puntos)
    // =====================================================
    @Test
    void testCreacionObjetos() {

        EntrenadorNapaPerez entrenador =
                new EntrenadorNapaPerez(1, "A", "B", 50, "FED1");

        JugadorNapaPerez jugador1 =
                new JugadorNapaPerez(2, "C", "D", 25, 7, "Base");

        JugadorNapaPerez jugador2 =
                new JugadorNapaPerez(3, "E", "F", 27, 9, "Alero");

        MasajistaNapaPerez masajista =
                new MasajistaNapaPerez(4, "G", "H", 40,
                        "Fisioterapia", 10);

        assertAll(
                () -> assertNotNull(entrenador),
                () -> assertNotNull(jugador1),
                () -> assertNotNull(jugador2),
                () -> assertNotNull(masajista)
        );

        puntos += 2.0;
        testsCorrectos++;
    }

    // =====================================================
    // 6. Entrenador (1 punto)
    // =====================================================
    @Test
    void testMetodosEntrenador() {

        EntrenadorNapaPerez entrenador =
                new EntrenadorNapaPerez(1, "A", "B", 50, "FED1");

        entrenador.concentrarse();
        entrenador.viajar();
        entrenador.dirigirEntrenamiento();
        entrenador.dirigirPartido();

        assertTrue(true);

        puntos += 1.0;
        testsCorrectos++;
    }

    // =====================================================
    // 7. Jugadores (1 punto)
    // =====================================================
    @Test
    void testMetodosJugadores() {

        JugadorNapaPerez jugador =
                new JugadorNapaPerez(
                        2,
                        "Jugador",
                        "Uno",
                        24,
                        10,
                        "Base");

        jugador.concentrarse();
        jugador.viajar();
        jugador.entrenar();
        jugador.jugarPartido();

        assertTrue(true);

        puntos += 1.0;
        testsCorrectos++;
    }

    // =====================================================
    // 8. Masajista (1 punto)
    // =====================================================
    @Test
    void testMetodosMasajista() {

        MasajistaNapaPerez masajista =
                new MasajistaNapaPerez(
                        3,
                        "Luis",
                        "Perez",
                        50,
                        "Fisio",
                        20);

        masajista.concentrarse();
        masajista.viajar();
        masajista.darMasaje();

        assertTrue(true);

        puntos += 1.0;
        testsCorrectos++;
    }

    // =====================================================
    // RESULTADO FINAL
    // =====================================================
    @AfterAll
    static void mostrarResultadoFinal() {

        testsIncorrectos = 8 - testsCorrectos;

        System.out.println("\n==============================");
        System.out.println("RESULTADO FINAL");
        System.out.println("==============================");
        System.out.println("Tests correctos : " + testsCorrectos);
        System.out.println("Tests incorrectos: " + testsIncorrectos);
        System.out.println("Nota final sobre 10: " + puntos);
        System.out.println("==============================");
    }
}
