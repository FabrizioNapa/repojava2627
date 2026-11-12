package ut3FundaPOO;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LibroTest {

	private Libro libro;

	// Para capturar lo que se imprime por consola
	private final ByteArrayOutputStream salidaCapturada = new ByteArrayOutputStream();
	private final PrintStream salidaOriginal = System.out;

	@BeforeEach
	void setUp() {
		libro = new Libro("El Quijote", "Miguel de Cervantes", 100);
		System.setOut(new PrintStream(salidaCapturada));
	}

	@AfterEach
	void tearDown() {
		System.setOut(salidaOriginal);
	}

	// ------------------------------------------------------------------
	// CONSTRUCTOR Y GETTERS
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Constructor y getters")
	class ConstructorYGetters {

		@Test
		@DisplayName("El constructor asigna correctamente el título")
		void testGetTitulo() {
			assertEquals("El Quijote", libro.getTitulo());
		}

		@Test
		@DisplayName("El constructor asigna correctamente el autor")
		void testGetAutor() {
			assertEquals("Miguel de Cervantes", libro.getAutor());
		}

		@Test
		@DisplayName("El constructor asigna correctamente las páginas totales")
		void testGetPaginasTotales() {
			assertEquals(100, libro.getPaginasTotales());
		}

		@Test
		@DisplayName("Un libro nuevo tiene 0 páginas leídas")
		void testPaginasLeidasInicialesCero() {
			assertEquals(0, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Dos libros distintos mantienen estados independientes")
		void testLibrosIndependientes() {
			Libro otro = new Libro("1984", "George Orwell", 300);
			libro.leer(50);

			assertEquals(50, libro.getPaginasLeidas());
			assertEquals(0, otro.getPaginasLeidas());
			assertEquals("1984", otro.getTitulo());
			assertEquals("George Orwell", otro.getAutor());
			assertEquals(300, otro.getPaginasTotales());
		}
	}

	// ------------------------------------------------------------------
	// MÉTODO leer()
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Método leer()")
	class Leer {

		@Test
		@DisplayName("Leer unas pocas páginas las suma a las leídas")
		void testLeerPaginasValidas() {
			libro.leer(30);
			assertEquals(30, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer una sola página incrementa en 1")
		void testLeerUnaPagina() {
			libro.leer(1);
			assertEquals(1, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Varias lecturas consecutivas se acumulan")
		void testLecturasAcumulativas() {
			libro.leer(10);
			libro.leer(20);
			libro.leer(5);
			assertEquals(35, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer exactamente todas las páginas completa el libro")
		void testLeerExactamenteTotales() {
			libro.leer(100);
			assertEquals(100, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer más páginas de las que quedan se limita al total")
		void testLeerMasDeLasQueQuedan() {
			libro.leer(80);
			libro.leer(50); // solo quedaban 20
			assertEquals(100, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer muchas más páginas que el total se limita al total")
		void testLeerMuchoMasQueElTotal() {
			libro.leer(1000);
			assertEquals(100, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer justo las páginas que quedan completa el libro")
		void testLeerJustoLasQueQuedan() {
			libro.leer(60);
			libro.leer(40);
			assertEquals(100, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer una página más cuando falta solo una")
		void testLeerCuandoFaltaUna() {
			libro.leer(99);
			libro.leer(1);
			assertEquals(100, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Seguir leyendo con el libro terminado no cambia las páginas leídas")
		void testLeerConLibroTerminado() {
			libro.leer(100);
			libro.leer(10);
			assertEquals(100, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Leer 0 páginas no modifica el estado y muestra error")
		void testLeerCeroPaginas() {
			libro.leer(0);
			assertEquals(0, libro.getPaginasLeidas());
			assertTrue(salidaCapturada.toString().contains("Error"));
		}

		@Test
		@DisplayName("Leer un número negativo no modifica el estado y muestra error")
		void testLeerNegativo() {
			libro.leer(-5);
			assertEquals(0, libro.getPaginasLeidas());
			assertTrue(salidaCapturada.toString().contains("Error, introduzca un numero mayor que 0"));
		}

		@Test
		@DisplayName("Un error no afecta a las páginas ya leídas")
		void testErrorNoAfectaProgresoPrevio() {
			libro.leer(40);
			libro.leer(-10);
			assertEquals(40, libro.getPaginasLeidas());
		}

		@Test
		@DisplayName("Una lectura válida no imprime ningún mensaje de error")
		void testLeerValidoNoImprimeError() {
			libro.leer(10);
			assertTrue(salidaCapturada.toString().isEmpty());
		}

		@ParameterizedTest(name = "Leer {0} páginas deja {0} leídas")
		@ValueSource(ints = { 1, 2, 10, 50, 99, 100 })
		@DisplayName("Lecturas válidas dentro del rango")
		void testLeerParametrizado(int paginas) {
			libro.leer(paginas);
			assertEquals(paginas, libro.getPaginasLeidas());
		}

		@ParameterizedTest(name = "Leer {0} páginas es inválido")
		@ValueSource(ints = { 0, -1, -10, -100, Integer.MIN_VALUE })
		@DisplayName("Valores no válidos no modifican el estado")
		void testLeerInvalidoParametrizado(int paginas) {
			libro.leer(paginas);
			assertEquals(0, libro.getPaginasLeidas());
			assertFalse(salidaCapturada.toString().isEmpty());
		}
	}

	// ------------------------------------------------------------------
	// MÉTODO estaTerminado()
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Método estaTerminado()")
	class EstaTerminado {

		@Test
		@DisplayName("Un libro recién creado no está terminado")
		void testNoTerminadoAlInicio() {
			assertFalse(libro.estaTerminado());
		}

		@Test
		@DisplayName("Un libro a medias no está terminado")
		void testNoTerminadoAMedias() {
			libro.leer(50);
			assertFalse(libro.estaTerminado());
		}

		@Test
		@DisplayName("Un libro con una página por leer no está terminado")
		void testNoTerminadoFaltaUna() {
			libro.leer(99);
			assertFalse(libro.estaTerminado());
		}

		@Test
		@DisplayName("Un libro con todas las páginas leídas está terminado")
		void testTerminado() {
			libro.leer(100);
			assertTrue(libro.estaTerminado());
		}

		@Test
		@DisplayName("Un libro terminado tras sobrepasar el total sigue estando terminado")
		void testTerminadoTrasSobrepasar() {
			libro.leer(500);
			assertTrue(libro.estaTerminado());
		}

		@Test
		@DisplayName("Un libro terminado en varias lecturas está terminado")
		void testTerminadoEnVariasLecturas() {
			libro.leer(25);
			libro.leer(25);
			libro.leer(25);
			libro.leer(25);
			assertTrue(libro.estaTerminado());
		}

		@Test
		@DisplayName("Un libro de 0 páginas está terminado desde el principio")
		void testLibroSinPaginas() {
			Libro vacio = new Libro("Vacío", "Nadie", 0);
			assertTrue(vacio.estaTerminado());
		}

		@Test
		@DisplayName("Un libro de 1 página se termina leyendo 1")
		void testLibroDeUnaPagina() {
			Libro corto = new Libro("Haiku", "Anónimo", 1);
			assertFalse(corto.estaTerminado());
			corto.leer(1);
			assertTrue(corto.estaTerminado());
		}
	}

	// ------------------------------------------------------------------
	// MÉTODO mostrarInformacion()
	// ------------------------------------------------------------------
	@Nested
	@DisplayName("Método mostrarInformacion()")
	class MostrarInformacion {

		@Test
		@DisplayName("Información de un libro recién creado")
		void testInformacionInicial() {
			String esperado = "El libro El Quijote del autor autor Miguel de Cervantes tiene 100"
					+ " páginas y has leido 0 páginas";
			assertEquals(esperado, libro.mostrarInformacion());
		}

		@Test
		@DisplayName("Información tras leer algunas páginas")
		void testInformacionTrasLeer() {
			libro.leer(42);
			String esperado = "El libro El Quijote del autor autor Miguel de Cervantes tiene 100"
					+ " páginas y has leido 42 páginas";
			assertEquals(esperado, libro.mostrarInformacion());
		}

		@Test
		@DisplayName("Información con el libro terminado")
		void testInformacionTerminado() {
			libro.leer(100);
			assertTrue(libro.mostrarInformacion().endsWith("has leido 100 páginas"));
		}

		@Test
		@DisplayName("La información contiene título, autor y páginas")
		void testInformacionContieneDatos() {
			String info = libro.mostrarInformacion();
			assertAll(
				() -> assertTrue(info.contains("El Quijote")),
				() -> assertTrue(info.contains("Miguel de Cervantes")),
				() -> assertTrue(info.contains("100")),
				() -> assertTrue(info.contains("0"))
			);
		}

		@Test
		@DisplayName("La información refleja los cambios en las páginas leídas")
		void testInformacionActualizada() {
			String antes = libro.mostrarInformacion();
			libro.leer(10);
			String despues = libro.mostrarInformacion();
			assertNotEquals(antes, despues);
		}
	}

	// ------------------------------------------------------------------
	// ESCENARIO COMPLETO
	// ------------------------------------------------------------------
	@Test
	@DisplayName("Escenario completo: ciclo de lectura de un libro")
	void testEscenarioCompleto() {
		Libro l = new Libro("Dune", "Frank Herbert", 200);

		assertFalse(l.estaTerminado());
		assertEquals(0, l.getPaginasLeidas());

		l.leer(50);
		assertEquals(50, l.getPaginasLeidas());
		assertFalse(l.estaTerminado());

		l.leer(-3); // error, no cambia nada
		assertEquals(50, l.getPaginasLeidas());

		l.leer(100);
		assertEquals(150, l.getPaginasLeidas());

		l.leer(999); // se limita al total
		assertEquals(200, l.getPaginasLeidas());
		assertTrue(l.estaTerminado());
	}
}