package ut3FundaPOO.adif;


import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests de las clases del paquete adif.
 *
 * Las clases Maquinista, Mecanico, Vagon, JefeEstacion y Locomotora no tienen
 * getters, así que sus atributos privados se leen mediante reflexión.
 * Tren se prueba además a través de lo que imprime enganchaVagon().
 */
class AdifTest {

	// ------------------------------------------------------------------
	// UTILIDADES
	// ------------------------------------------------------------------

	/** Lee el valor de un atributo privado mediante reflexión. */
	private static Object leerCampo(Object objeto, String nombreCampo) {
		try {
			Field campo = objeto.getClass().getDeclaredField(nombreCampo);
			campo.setAccessible(true);
			return campo.get(objeto);
		} catch (ReflectiveOperationException e) {
			throw new AssertionError("No se pudo leer el campo '" + nombreCampo + "'", e);
		}
	}

	private final ByteArrayOutputStream salidaCapturada = new ByteArrayOutputStream();
	private final PrintStream salidaOriginal = System.out;

	@BeforeEach
	void capturarSalida() {
		System.setOut(new PrintStream(salidaCapturada));
	}

	@AfterEach
	void restaurarSalida() {
		System.setOut(salidaOriginal);
	}

	private String salida() {
		return salidaCapturada.toString();
	}

	// ------------------------------------------------------------------
	// MAQUINISTA
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Maquinista")
	class MaquinistaTest {

		@Test
		@DisplayName("El constructor asigna todos los atributos")
		void testConstructor() {
			Maquinista m = new Maquinista("Luis Pérez", "12345678A", 2100.50, "Senior");

			assertAll(
				() -> assertEquals("Luis Pérez", leerCampo(m, "nombre")),
				() -> assertEquals("12345678A", leerCampo(m, "dni")),
				() -> assertEquals(2100.50, (double) leerCampo(m, "sueldo"), 0.0001),
				() -> assertEquals("Senior", leerCampo(m, "rango"))
			);
		}

		@Test
		@DisplayName("Dos maquinistas mantienen datos independientes")
		void testIndependencia() {
			Maquinista a = new Maquinista("Ana", "111A", 1800, "Junior");
			Maquinista b = new Maquinista("Berta", "222B", 2500, "Jefe");

			assertAll(
				() -> assertNotEquals(leerCampo(a, "nombre"), leerCampo(b, "nombre")),
				() -> assertNotEquals(leerCampo(a, "dni"), leerCampo(b, "dni")),
				() -> assertNotEquals(leerCampo(a, "rango"), leerCampo(b, "rango"))
			);
		}

		@Test
		@DisplayName("Acepta sueldo cero")
		void testSueldoCero() {
			Maquinista m = new Maquinista("Becario", "000A", 0, "Prácticas");
			assertEquals(0.0, (double) leerCampo(m, "sueldo"), 0.0001);
		}

		@Test
		@DisplayName("Sin validación: acepta valores nulos")
		void testValoresNulos() {
			Maquinista m = new Maquinista(null, null, 0, null);
			assertAll(
				() -> assertNull(leerCampo(m, "nombre")),
				() -> assertNull(leerCampo(m, "dni")),
				() -> assertNull(leerCampo(m, "rango"))
			);
		}

		@Test
		@DisplayName("Todos los atributos son privados")
		void testAtributosPrivados() {
			for (Field f : Maquinista.class.getDeclaredFields()) {
				assertTrue(Modifier.isPrivate(f.getModifiers()), "El campo " + f.getName() + " debería ser private");
			}
		}

		@Test
		@DisplayName("El constructor no imprime nada")
		void testNoImprime() {
			new Maquinista("X", "1", 1, "Y");
			assertTrue(salida().isEmpty());
		}
	}

	// ------------------------------------------------------------------
	// MECANICO
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Mecanico")
	class MecanicoTest {

		@Test
		@DisplayName("El constructor asigna todos los atributos")
		void testConstructor() {
			Mecanico m = new Mecanico("Carlos Ruiz", "600123456", "Frenos");

			assertAll(
				() -> assertEquals("Carlos Ruiz", leerCampo(m, "nombre")),
				() -> assertEquals("600123456", leerCampo(m, "telefono")),
				() -> assertEquals("Frenos", leerCampo(m, "especialidad"))
			);
		}

		@Test
		@DisplayName("El teléfono se guarda como texto (conserva ceros y prefijos)")
		void testTelefonoConPrefijo() {
			Mecanico m = new Mecanico("Marta", "+34 600 000 001", "Motores");
			assertEquals("+34 600 000 001", leerCampo(m, "telefono"));
		}

		@Test
		@DisplayName("Dos mecánicos mantienen datos independientes")
		void testIndependencia() {
			Mecanico a = new Mecanico("A", "1", "Frenos");
			Mecanico b = new Mecanico("B", "2", "Electricidad");

			assertAll(
				() -> assertNotEquals(leerCampo(a, "nombre"), leerCampo(b, "nombre")),
				() -> assertNotEquals(leerCampo(a, "especialidad"), leerCampo(b, "especialidad"))
			);
		}

		@Test
		@DisplayName("Sin validación: acepta cadenas vacías y nulos")
		void testVaciosYNulos() {
			Mecanico vacio = new Mecanico("", "", "");
			Mecanico nulo = new Mecanico(null, null, null);

			assertAll(
				() -> assertEquals("", leerCampo(vacio, "nombre")),
				() -> assertNull(leerCampo(nulo, "telefono"))
			);
		}

		@Test
		@DisplayName("Todos los atributos son privados")
		void testAtributosPrivados() {
			for (Field f : Mecanico.class.getDeclaredFields()) {
				assertTrue(Modifier.isPrivate(f.getModifiers()), "El campo " + f.getName() + " debería ser private");
			}
		}
	}

	// ------------------------------------------------------------------
	// LOCOMOTORA
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Locomotora")
	class LocomotoraTest {

		private Mecanico mecanico;

		@BeforeEach
		void setUp() {
			mecanico = new Mecanico("Carlos Ruiz", "600123456", "Frenos");
		}

		@Test
		@DisplayName("El constructor asigna todos los atributos")
		void testConstructor() {
			Locomotora l = new Locomotora("LOC-001", 4500, 1998, mecanico);

			assertAll(
				() -> assertEquals("LOC-001", leerCampo(l, "matricula")),
				() -> assertEquals(4500, leerCampo(l, "potencia")),
				() -> assertEquals(1998, leerCampo(l, "anioFabricación")),
				() -> assertSame(mecanico, leerCampo(l, "mec"))
			);
		}

		@Test
		@DisplayName("Guarda la referencia al mecánico, no una copia")
		void testReferenciaMecanico() {
			Locomotora l = new Locomotora("LOC-002", 3000, 2005, mecanico);
			assertSame(mecanico, leerCampo(l, "mec"));
		}

		@Test
		@DisplayName("Dos locomotoras pueden compartir el mismo mecánico")
		void testMecanicoCompartido() {
			Locomotora a = new Locomotora("A", 1000, 2000, mecanico);
			Locomotora b = new Locomotora("B", 2000, 2010, mecanico);

			assertSame(leerCampo(a, "mec"), leerCampo(b, "mec"));
			assertNotEquals(leerCampo(a, "matricula"), leerCampo(b, "matricula"));
		}

		@Test
		@DisplayName("Sin validación: acepta mecánico nulo")
		void testMecanicoNulo() {
			Locomotora l = new Locomotora("LOC-003", 1000, 2000, null);
			assertNull(leerCampo(l, "mec"));
		}

		@ParameterizedTest(name = "Potencia {0} y año {1}")
		@CsvSource({ "0, 1900", "1, 1950", "5000, 2024", "99999, 2100" })
		@DisplayName("Acepta distintos valores numéricos")
		void testValoresNumericos(int potencia, int anio) {
			Locomotora l = new Locomotora("X", potencia, anio, mecanico);
			assertAll(
				() -> assertEquals(potencia, leerCampo(l, "potencia")),
				() -> assertEquals(anio, leerCampo(l, "anioFabricación"))
			);
		}

		@Test
		@DisplayName("Todos los atributos son privados")
		void testAtributosPrivados() {
			for (Field f : Locomotora.class.getDeclaredFields()) {
				assertTrue(Modifier.isPrivate(f.getModifiers()), "El campo " + f.getName() + " debería ser private");
			}
		}
	}

	// ------------------------------------------------------------------
	// VAGON
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Vagon")
	class VagonTest {

		@Test
		@DisplayName("El constructor asigna todos los atributos")
		void testConstructor() {
			Vagon v = new Vagon(7, 1000, 250, "Carbón");

			assertAll(
				() -> assertEquals(7, leerCampo(v, "numIdentificativo")),
				() -> assertEquals(1000, leerCampo(v, "cargaMax")),
				() -> assertEquals(250, leerCampo(v, "cargaActual")),
				() -> assertEquals("Carbón", leerCampo(v, "mercancia"))
			);
		}

		@Test
		@DisplayName("Vagón vacío (carga actual 0)")
		void testVagonVacio() {
			Vagon v = new Vagon(1, 500, 0, "Ninguna");
			assertEquals(0, leerCampo(v, "cargaActual"));
		}

		@Test
		@DisplayName("Vagón lleno (carga actual = carga máxima)")
		void testVagonLleno() {
			Vagon v = new Vagon(2, 500, 500, "Grano");
			assertEquals(leerCampo(v, "cargaMax"), leerCampo(v, "cargaActual"));
		}

		@Test
		@DisplayName("Sin validación: permite carga actual mayor que la máxima")
		void testSobrecarga() {
			Vagon v = new Vagon(3, 100, 500, "Acero");
			assertTrue((int) leerCampo(v, "cargaActual") > (int) leerCampo(v, "cargaMax"));
		}

		@Test
		@DisplayName("Sin validación: permite valores negativos")
		void testValoresNegativos() {
			Vagon v = new Vagon(-1, -10, -5, "Raro");
			assertAll(
				() -> assertEquals(-1, leerCampo(v, "numIdentificativo")),
				() -> assertEquals(-10, leerCampo(v, "cargaMax")),
				() -> assertEquals(-5, leerCampo(v, "cargaActual"))
			);
		}

		@Test
		@DisplayName("Dos vagones mantienen datos independientes")
		void testIndependencia() {
			Vagon a = new Vagon(1, 100, 10, "Trigo");
			Vagon b = new Vagon(2, 200, 20, "Maíz");

			assertAll(
				() -> assertNotEquals(leerCampo(a, "numIdentificativo"), leerCampo(b, "numIdentificativo")),
				() -> assertNotEquals(leerCampo(a, "mercancia"), leerCampo(b, "mercancia"))
			);
		}

		@Test
		@DisplayName("Todos los atributos son privados")
		void testAtributosPrivados() {
			for (Field f : Vagon.class.getDeclaredFields()) {
				assertTrue(Modifier.isPrivate(f.getModifiers()), "El campo " + f.getName() + " debería ser private");
			}
		}
	}

	// ------------------------------------------------------------------
	// JEFE DE ESTACIÓN
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("JefeEstacion")
	class JefeEstacionTest {

		@Test
		@DisplayName("El constructor asigna todos los atributos")
		void testConstructor() {
			JefeEstacion j = new JefeEstacion("Elena Gómez", "87654321B", "15/03/2020");

			assertAll(
				() -> assertEquals("Elena Gómez", leerCampo(j, "nombre")),
				() -> assertEquals("87654321B", leerCampo(j, "dni")),
				() -> assertEquals("15/03/2020", leerCampo(j, "fechaNombramiento"))
			);
		}

		@Test
		@DisplayName("La fecha se guarda tal cual, sin validar su formato")
		void testFechaSinValidar() {
			JefeEstacion j = new JefeEstacion("X", "1", "ayer por la tarde");
			assertEquals("ayer por la tarde", leerCampo(j, "fechaNombramiento"));
		}

		@Test
		@DisplayName("Dos jefes mantienen datos independientes")
		void testIndependencia() {
			JefeEstacion a = new JefeEstacion("A", "1", "01/01/2000");
			JefeEstacion b = new JefeEstacion("B", "2", "02/02/2010");

			assertAll(
				() -> assertNotEquals(leerCampo(a, "dni"), leerCampo(b, "dni")),
				() -> assertNotEquals(leerCampo(a, "fechaNombramiento"), leerCampo(b, "fechaNombramiento"))
			);
		}

		@Test
		@DisplayName("Todos los atributos son privados")
		void testAtributosPrivados() {
			for (Field f : JefeEstacion.class.getDeclaredFields()) {
				assertTrue(Modifier.isPrivate(f.getModifiers()), "El campo " + f.getName() + " debería ser private");
			}
		}
	}

	// ------------------------------------------------------------------
	// TREN
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Tren")
	class TrenTest {

		private Locomotora locomotora;
		private Maquinista maquinista;
		private Tren tren;

		private final String MSG_COMPLETO = "El tren está completo, no se pueden enganchar más vagones.";

		@BeforeEach
		void setUp() {
			Mecanico mecanico = new Mecanico("Carlos", "600000000", "Motores");
			locomotora = new Locomotora("LOC-100", 4000, 2010, mecanico);
			maquinista = new Maquinista("Luis", "12345678A", 2000, "Senior");
			tren = new Tren(locomotora, maquinista);
		}

		private Vagon nuevoVagon(int id) {
			return new Vagon(id, 1000, 100, "Mercancía " + id);
		}

		// ---------- Constructor ----------

		@Nested
		@DisplayName("Constructor")
		class Constructor {

			@Test
			@DisplayName("Guarda locomotora y maquinista")
			void testAsignaciones() {
				assertAll(
					() -> assertSame(locomotora, leerCampo(tren, "locomotora")),
					() -> assertSame(maquinista, leerCampo(tren, "maquinista"))
				);
			}

			@Test
			@DisplayName("Un tren nuevo tiene 0 vagones")
			void testSinVagones() {
				assertEquals(0, leerCampo(tren, "numVagones"));
			}

			@Test
			@DisplayName("Un tren nuevo no tiene ningún vagón enganchado")
			void testHuecosVacios() {
				assertAll(
					() -> assertNull(leerCampo(tren, "vagon1")),
					() -> assertNull(leerCampo(tren, "vagon2")),
					() -> assertNull(leerCampo(tren, "vagon3")),
					() -> assertNull(leerCampo(tren, "vagon4")),
					() -> assertNull(leerCampo(tren, "vagon5"))
				);
			}

			@Test
			@DisplayName("El constructor no imprime nada")
			void testNoImprime() {
				assertTrue(salida().isEmpty());
			}

			@Test
			@DisplayName("Sin validación: acepta locomotora y maquinista nulos")
			void testNulos() {
				Tren t = new Tren(null, null);
				assertAll(
					() -> assertNull(leerCampo(t, "locomotora")),
					() -> assertNull(leerCampo(t, "maquinista")),
					() -> assertEquals(0, leerCampo(t, "numVagones"))
				);
			}
		}

		// ---------- enganchaVagon ----------

		@Nested
		@DisplayName("enganchaVagon()")
		class EnganchaVagon {

			@Test
			@DisplayName("El primer vagón se guarda en vagon1")
			void testPrimerVagon() {
				Vagon v = nuevoVagon(1);
				tren.enganchaVagon(v);

				assertAll(
					() -> assertSame(v, leerCampo(tren, "vagon1")),
					() -> assertEquals(1, leerCampo(tren, "numVagones"))
				);
			}

			@Test
			@DisplayName("Los vagones se enganchan en orden de vagon1 a vagon5")
			void testOrdenDeEnganche() {
				Vagon v1 = nuevoVagon(1), v2 = nuevoVagon(2), v3 = nuevoVagon(3), v4 = nuevoVagon(4),
						v5 = nuevoVagon(5);

				tren.enganchaVagon(v1);
				tren.enganchaVagon(v2);
				tren.enganchaVagon(v3);
				tren.enganchaVagon(v4);
				tren.enganchaVagon(v5);

				assertAll(
					() -> assertSame(v1, leerCampo(tren, "vagon1")),
					() -> assertSame(v2, leerCampo(tren, "vagon2")),
					() -> assertSame(v3, leerCampo(tren, "vagon3")),
					() -> assertSame(v4, leerCampo(tren, "vagon4")),
					() -> assertSame(v5, leerCampo(tren, "vagon5")),
					() -> assertEquals(5, leerCampo(tren, "numVagones"))
				);
			}

			@Test
			@DisplayName("Enganchar un vagón no ocupa los huecos siguientes")
			void testNoOcupaSiguientes() {
				tren.enganchaVagon(nuevoVagon(1));
				tren.enganchaVagon(nuevoVagon(2));

				assertAll(
					() -> assertNull(leerCampo(tren, "vagon3")),
					() -> assertNull(leerCampo(tren, "vagon4")),
					() -> assertNull(leerCampo(tren, "vagon5"))
				);
			}

			@Test
			@DisplayName("Cada enganche incrementa numVagones en 1")
			void testIncrementoContador() {
				for (int i = 1; i <= 5; i++) {
					tren.enganchaVagon(nuevoVagon(i));
					assertEquals(i, leerCampo(tren, "numVagones"));
				}
			}

			@ParameterizedTest(name = "Tras enganchar {0} vagón(es) quedan {1} libres")
			@CsvSource({ "1, 4", "2, 3", "3, 2", "4, 1", "5, 0" })
			@DisplayName("El mensaje indica los espacios libres correctos")
			void testMensajeEspaciosLibres(int cantidad, int libres) {
				for (int i = 1; i <= cantidad; i++) {
					tren.enganchaVagon(nuevoVagon(i));
				}
				assertTrue(salida().contains("El vagón se enganchó, quedan " + libres + " espacios libres"));
			}

			@Test
			@DisplayName("Se imprime un mensaje por cada enganche correcto")
			void testNumeroDeMensajes() {
				for (int i = 1; i <= 5; i++) {
					tren.enganchaVagon(nuevoVagon(i));
				}
				String[] lineas = salida().trim().split("\\R");
				assertEquals(5, lineas.length);
			}

			@Test
			@DisplayName("Un enganche correcto no imprime el mensaje de tren completo")
			void testNoMensajeCompletoSiHayHueco() {
				tren.enganchaVagon(nuevoVagon(1));
				assertFalse(salida().contains(MSG_COMPLETO));
			}

			@Test
			@DisplayName("El sexto vagón no se engancha y muestra el mensaje de tren completo")
			void testSextoVagonRechazado() {
				for (int i = 1; i <= 5; i++) {
					tren.enganchaVagon(nuevoVagon(i));
				}
				salidaCapturada.reset();

				tren.enganchaVagon(nuevoVagon(6));

				assertTrue(salida().contains(MSG_COMPLETO));
			}

			@Test
			@DisplayName("El sexto vagón no cambia el contador ni sustituye ningún vagón")
			void testSextoVagonNoAlteraEstado() {
				Vagon v5 = nuevoVagon(5);
				for (int i = 1; i <= 4; i++) {
					tren.enganchaVagon(nuevoVagon(i));
				}
				tren.enganchaVagon(v5);

				tren.enganchaVagon(nuevoVagon(6));

				assertAll(
					() -> assertEquals(5, leerCampo(tren, "numVagones")),
					() -> assertSame(v5, leerCampo(tren, "vagon5"))
				);
			}

			@Test
			@DisplayName("Varios intentos con el tren completo siguen siendo rechazados")
			void testVariosIntentosConTrenCompleto() {
				for (int i = 1; i <= 5; i++) {
					tren.enganchaVagon(nuevoVagon(i));
				}
				salidaCapturada.reset();

				tren.enganchaVagon(nuevoVagon(6));
				tren.enganchaVagon(nuevoVagon(7));
				tren.enganchaVagon(nuevoVagon(8));

				String[] lineas = salida().trim().split("\\R");
				assertAll(
					() -> assertEquals(3, lineas.length),
					() -> assertEquals(5, leerCampo(tren, "numVagones"))
				);
			}

			@Test
			@DisplayName("Sin validación: se puede enganchar el mismo vagón dos veces")
			void testMismoVagonDosVeces() {
				Vagon v = nuevoVagon(1);
				tren.enganchaVagon(v);
				tren.enganchaVagon(v);

				assertAll(
					() -> assertSame(v, leerCampo(tren, "vagon1")),
					() -> assertSame(v, leerCampo(tren, "vagon2")),
					() -> assertEquals(2, leerCampo(tren, "numVagones"))
				);
			}

			@Test
			@DisplayName("Sin validación: un vagón nulo ocupa un hueco y cuenta como enganchado")
			void testVagonNulo() {
				tren.enganchaVagon(null);

				assertAll(
					() -> assertNull(leerCampo(tren, "vagon1")),
					() -> assertEquals(1, leerCampo(tren, "numVagones")),
					() -> assertTrue(salida().contains("quedan 4 espacios libres"))
				);
			}

			@Test
			@DisplayName("Dos trenes mantienen sus vagones de forma independiente")
			void testTrenesIndependientes() {
				Tren otro = new Tren(locomotora, maquinista);
				Vagon v = nuevoVagon(1);

				tren.enganchaVagon(v);

				assertAll(
					() -> assertEquals(1, leerCampo(tren, "numVagones")),
					() -> assertEquals(0, leerCampo(otro, "numVagones")),
					() -> assertNull(leerCampo(otro, "vagon1"))
				);
			}

			@Test
			@DisplayName("Enganchar vagones no modifica locomotora ni maquinista")
			void testNoAlteraLocomotoraNiMaquinista() {
				tren.enganchaVagon(nuevoVagon(1));
				tren.enganchaVagon(nuevoVagon(2));

				assertAll(
					() -> assertSame(locomotora, leerCampo(tren, "locomotora")),
					() -> assertSame(maquinista, leerCampo(tren, "maquinista"))
				);
			}
		}

		// ---------- Escenario completo ----------

		@Test
		@DisplayName("Escenario completo: llenar el tren y rechazar el exceso")
		void testEscenarioCompleto() {
			Vagon[] vagones = new Vagon[6];
			for (int i = 0; i < 6; i++) {
				vagones[i] = nuevoVagon(i + 1);
			}

			for (int i = 0; i < 5; i++) {
				tren.enganchaVagon(vagones[i]);
			}
			assertEquals(5, leerCampo(tren, "numVagones"));

			tren.enganchaVagon(vagones[5]);

			String salida = salida();
			assertAll(
				() -> assertTrue(salida.contains("quedan 4 espacios libres")),
				() -> assertTrue(salida.contains("quedan 0 espacios libres")),
				() -> assertTrue(salida.contains(MSG_COMPLETO)),
				() -> assertEquals(5, leerCampo(tren, "numVagones")),
				() -> assertSame(vagones[0], leerCampo(tren, "vagon1")),
				() -> assertSame(vagones[4], leerCampo(tren, "vagon5"))
			);
		}
	}
}
