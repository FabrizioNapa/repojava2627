package ut3FundaPOO.cine;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test de CORRECCIÓN del ejercicio "Cine".
 *
 * Reparto de la nota (10 puntos):
 *
 *   A. Estructura de las clases ........ 1.00
 *   B. Pelicula ........................ 2.00
 *   C. Sala ............................ 4.50
 *   D. Cine ............................ 1.75
 *   E. toString() ...................... 0.75
 *                                        -----
 *                                        10.00
 *
 * Cada prueba indica su puntuación en el @DisplayName.
 *
 * NOTA PARA EL PROFESOR: JUnit no puede comprobar QUÉ estructura de control
 * usa el alumno. Que calcularPrecio() y esApta() usen switch, que
 * venderHastaCompletar() use while y que dibujarOcupacion() use for debe
 * revisarse leyendo el código.
 */
class CineCorreccionTest {

	private static final double DELTA = 0.001;

	private static final Class<?>[] CLASES = { Pelicula.class, Sala.class, Cine.class };

	// ------------------------------------------------------------------
	// UTILIDADES
	// ------------------------------------------------------------------

	private Pelicula pelicula() {
		return new Pelicula("Dune", 155, "+12");
	}

	private Sala sala(int aforo, double precioBase) {
		return new Sala(1, aforo, precioBase, pelicula());
	}

	private void comprobarCampo(Class<?> clase, String nombre, Class<?> tipo) {
		try {
			Field campo = clase.getDeclaredField(nombre);
			assertEquals(tipo, campo.getType(),
					"El atributo " + clase.getSimpleName() + "." + nombre + " debe ser de tipo " + tipo.getSimpleName());
		} catch (NoSuchFieldException e) {
			fail("Falta el atributo " + clase.getSimpleName() + "." + nombre);
		}
	}

	private boolean puedeEntrarSinExcepcion(Cine cine, int edad) {
		try {
			return cine.puedeEntrar(edad);
		} catch (RuntimeException e) {
			fail("puedeEntrar() lanzó " + e.getClass().getSimpleName()
					+ ": no debe lanzar excepciones si falta la sala o la película");
			return false;
		}
	}

	// ==================================================================
	// A. ESTRUCTURA (1.00)
	// ==================================================================

	@Test
	@DisplayName("A1 (0.25 puntos): Todos los atributos son private")
	void testAtributosPrivados() {
		for (Class<?> clase : CLASES) {
			for (Field campo : clase.getDeclaredFields()) {
				if (campo.isSynthetic()) {
					continue;
				}
				assertTrue(Modifier.isPrivate(campo.getModifiers()),
						clase.getSimpleName() + "." + campo.getName() + " debe ser private");
			}
		}
	}

	@Test
	@DisplayName("A2 (0.25 puntos): Nombres y tipos de los atributos")
	void testNombresYTiposDeAtributos() {
		comprobarCampo(Pelicula.class, "titulo", String.class);
		comprobarCampo(Pelicula.class, "duracion", int.class);
		comprobarCampo(Pelicula.class, "clasificacion", String.class);

		comprobarCampo(Sala.class, "numero", int.class);
		comprobarCampo(Sala.class, "aforo", int.class);
		comprobarCampo(Sala.class, "entradasVendidas", int.class);
		comprobarCampo(Sala.class, "precioBase", double.class);
		comprobarCampo(Sala.class, "recaudacion", double.class);
		comprobarCampo(Sala.class, "pelicula", Pelicula.class);

		comprobarCampo(Cine.class, "nombre", String.class);
		comprobarCampo(Cine.class, "ciudad", String.class);
		comprobarCampo(Cine.class, "sala", Sala.class);
	}

	@Test
	@DisplayName("A3 (0.25 puntos): totalPeliculas es private static int y getTotalPeliculas() es public static")
	void testElementosEstaticos() throws NoSuchMethodException {
		try {
			Field campo = Pelicula.class.getDeclaredField("totalPeliculas");
			assertEquals(int.class, campo.getType(), "totalPeliculas debe ser int");
			assertTrue(Modifier.isStatic(campo.getModifiers()), "totalPeliculas debe ser static");
			assertTrue(Modifier.isPrivate(campo.getModifiers()), "totalPeliculas debe ser private");
		} catch (NoSuchFieldException e) {
			fail("Falta el atributo Pelicula.totalPeliculas");
		}

		Method metodo = Pelicula.class.getMethod("getTotalPeliculas");
		assertTrue(Modifier.isStatic(metodo.getModifiers()), "getTotalPeliculas() debe ser static");
		assertEquals(int.class, metodo.getReturnType(), "getTotalPeliculas() debe devolver int");
	}

	@Test
	@DisplayName("A4 (0.25 puntos): No se usan arrays ni colecciones")
	void testSinArraysNiColecciones() {
		for (Class<?> clase : CLASES) {
			for (Field campo : clase.getDeclaredFields()) {
				if (campo.isSynthetic()) {
					continue;
				}
				Class<?> tipo = campo.getType();
				assertFalse(tipo.isArray(), clase.getSimpleName() + "." + campo.getName() + " no puede ser un array");
				assertFalse(Collection.class.isAssignableFrom(tipo) || Map.class.isAssignableFrom(tipo),
						clase.getSimpleName() + "." + campo.getName() + " no puede ser una colección");
			}
		}
	}

	// ==================================================================
	// B. PELICULA (2.00)
	// ==================================================================

	@Test
	@DisplayName("B1 (0.25 puntos): Pelicula - constructor y getters")
	void testPeliculaConstructor() {
		Pelicula p = new Pelicula("Toy Story", 81, "TP");

		assertEquals("Toy Story", p.getTitulo());
		assertEquals(81, p.getDuracion());
		assertEquals("TP", p.getClasificacion());

		Pelicula otra = new Pelicula("Joker", 122, "+16");
		assertEquals("Joker", otra.getTitulo());
		assertEquals(122, otra.getDuracion());
		assertEquals("+16", otra.getClasificacion());
		// La primera no debe verse afectada
		assertEquals("Toy Story", p.getTitulo());
	}

	@Test
	@DisplayName("B2 (0.25 puntos): Pelicula - contador estático totalPeliculas")
	void testContadorEstatico() {
		int inicial = Pelicula.getTotalPeliculas();

		new Pelicula("A", 90, "TP");
		assertEquals(inicial + 1, Pelicula.getTotalPeliculas());

		new Pelicula("B", 100, "+7");
		new Pelicula("C", 110, "+12");
		assertEquals(inicial + 3, Pelicula.getTotalPeliculas());

		// Crear una sala no debe contar como película
		new Sala(1, 10, 8.0, null);
		assertEquals(inicial + 3, Pelicula.getTotalPeliculas());
	}

	@Test
	@DisplayName("B3 (0.25 puntos): esApta() con clasificación TP")
	void testEsAptaTP() {
		Pelicula p = new Pelicula("Peli", 90, "TP");

		assertTrue(p.esApta(0));
		assertTrue(p.esApta(5));
		assertTrue(p.esApta(18));
		assertTrue(p.esApta(90));
	}

	@Test
	@DisplayName("B4 (0.25 puntos): esApta() con clasificación +7")
	void testEsApta7() {
		Pelicula p = new Pelicula("Peli", 90, "+7");

		assertFalse(p.esApta(0));
		assertFalse(p.esApta(6), "Con 6 años no puede ver una +7");
		assertTrue(p.esApta(7), "Con 7 años sí puede ver una +7");
		assertTrue(p.esApta(8));
		assertTrue(p.esApta(60));
	}

	@Test
	@DisplayName("B5 (0.25 puntos): esApta() con clasificación +12")
	void testEsApta12() {
		Pelicula p = new Pelicula("Peli", 90, "+12");

		assertFalse(p.esApta(7));
		assertFalse(p.esApta(11), "Con 11 años no puede ver una +12");
		assertTrue(p.esApta(12), "Con 12 años sí puede ver una +12");
		assertTrue(p.esApta(13));
		assertTrue(p.esApta(40));
	}

	@Test
	@DisplayName("B6 (0.25 puntos): esApta() con clasificación +16")
	void testEsApta16() {
		Pelicula p = new Pelicula("Peli", 90, "+16");

		assertFalse(p.esApta(12));
		assertFalse(p.esApta(15), "Con 15 años no puede ver una +16");
		assertTrue(p.esApta(16), "Con 16 años sí puede ver una +16");
		assertTrue(p.esApta(17));
		assertTrue(p.esApta(50));
	}

	@Test
	@DisplayName("B7 (0.25 puntos): esApta() con clasificación +18")
	void testEsApta18() {
		Pelicula p = new Pelicula("Peli", 90, "+18");

		assertFalse(p.esApta(0));
		assertFalse(p.esApta(16));
		assertFalse(p.esApta(17), "Con 17 años no puede ver una +18");
		assertTrue(p.esApta(18), "Con 18 años sí puede ver una +18");
		assertTrue(p.esApta(19));
		assertTrue(p.esApta(80));
	}

	@Test
	@DisplayName("B8 (0.25 puntos): esApta() con clasificación desconocida")
	void testEsAptaDesconocida() {
		assertFalse(new Pelicula("Peli", 90, "+99").esApta(100));
		assertFalse(new Pelicula("Peli", 90, "XX").esApta(30));
		assertFalse(new Pelicula("Peli", 90, "").esApta(30));
		assertFalse(new Pelicula("Peli", 90, "tp").esApta(30), "Las clasificaciones distinguen mayúsculas");
	}

	// ==================================================================
	// C. SALA (4.50)
	// ==================================================================

	@Test
	@DisplayName("C1 (0.25 puntos): Sala - constructor, getters y estado inicial")
	void testSalaConstructor() {
		Pelicula p = pelicula();
		Sala s = new Sala(4, 120, 9.5, p);

		assertEquals(4, s.getNumero());
		assertEquals(120, s.getAforo());
		assertEquals(9.5, s.getPrecioBase(), DELTA);
		assertSame(p, s.getPelicula());
		assertEquals(0, s.getEntradasVendidas(), "Una sala nueva no tiene entradas vendidas");
		assertEquals(0.0, s.getRecaudacion(), DELTA, "Una sala nueva no tiene recaudación");
	}

	@Test
	@DisplayName("C2 (0.5 puntos): calcularPrecio() con los tipos válidos (precioBase 8.0)")
	void testCalcularPrecioValidos() {
		Sala s = sala(10, 8.0);

		assertEquals(8.0, s.calcularPrecio("NORMAL"), DELTA);
		assertEquals(6.0, s.calcularPrecio("ESTUDIANTE"), DELTA);
		assertEquals(4.0, s.calcularPrecio("JUBILADO"), DELTA);
		assertEquals(12.0, s.calcularPrecio("VIP"), DELTA);
	}

	@Test
	@DisplayName("C3 (0.25 puntos): calcularPrecio() devuelve -1 con tipos no válidos")
	void testCalcularPrecioInvalidos() {
		Sala s = sala(10, 8.0);

		assertEquals(-1.0, s.calcularPrecio("GRATIS"), DELTA);
		assertEquals(-1.0, s.calcularPrecio("normal"), DELTA);
		assertEquals(-1.0, s.calcularPrecio("Vip"), DELTA);
		assertEquals(-1.0, s.calcularPrecio(" VIP"), DELTA);
		assertEquals(-1.0, s.calcularPrecio(""), DELTA);
	}

	@Test
	@DisplayName("C4 (0.25 puntos): calcularPrecio() depende del precioBase de la sala")
	void testCalcularPrecioOtroPrecioBase() {
		Sala diez = sala(10, 10.0);
		assertEquals(10.0, diez.calcularPrecio("NORMAL"), DELTA);
		assertEquals(7.5, diez.calcularPrecio("ESTUDIANTE"), DELTA);
		assertEquals(5.0, diez.calcularPrecio("JUBILADO"), DELTA);
		assertEquals(15.0, diez.calcularPrecio("VIP"), DELTA);

		Sala veinte = sala(10, 20.0);
		assertEquals(20.0, veinte.calcularPrecio("NORMAL"), DELTA);
		assertEquals(15.0, veinte.calcularPrecio("ESTUDIANTE"), DELTA);
		assertEquals(10.0, veinte.calcularPrecio("JUBILADO"), DELTA);
		assertEquals(30.0, veinte.calcularPrecio("VIP"), DELTA);
		assertEquals(-1.0, veinte.calcularPrecio("OTRO"), DELTA);
	}

	@Test
	@DisplayName("C5 (0.25 puntos): plazasLibres()")
	void testPlazasLibres() {
		Sala s = sala(10, 8.0);
		assertEquals(10, s.plazasLibres());

		s.venderEntradas(4, "NORMAL");
		assertEquals(6, s.plazasLibres());

		s.venderEntradas(6, "NORMAL");
		assertEquals(0, s.plazasLibres());
	}

	@Test
	@DisplayName("C6 (0.5 puntos): venderEntradas() válida actualiza entradas y recaudación")
	void testVenderEntradasValida() {
		Sala s = sala(10, 8.0);

		assertTrue(s.venderEntradas(3, "NORMAL"));
		assertEquals(3, s.getEntradasVendidas());
		assertEquals(24.0, s.getRecaudacion(), DELTA);

		assertTrue(s.venderEntradas(2, "VIP"));
		assertEquals(5, s.getEntradasVendidas());
		assertEquals(48.0, s.getRecaudacion(), DELTA);

		assertTrue(s.venderEntradas(1, "JUBILADO"));
		assertEquals(6, s.getEntradasVendidas());
		assertEquals(52.0, s.getRecaudacion(), DELTA);

		assertTrue(s.venderEntradas(1, "ESTUDIANTE"));
		assertEquals(7, s.getEntradasVendidas());
		assertEquals(58.0, s.getRecaudacion(), DELTA);

		assertEquals(3, s.plazasLibres());
	}

	@Test
	@DisplayName("C7 (0.25 puntos): venderEntradas() rechaza cantidades no válidas sin modificar nada")
	void testVenderEntradasCantidadInvalida() {
		Sala s = sala(10, 8.0);

		assertFalse(s.venderEntradas(0, "NORMAL"));
		assertFalse(s.venderEntradas(-1, "NORMAL"));
		assertFalse(s.venderEntradas(-100, "VIP"));
		assertEquals(0, s.getEntradasVendidas());
		assertEquals(0.0, s.getRecaudacion(), DELTA);

		// También con ventas previas
		s.venderEntradas(2, "NORMAL");
		assertFalse(s.venderEntradas(-5, "NORMAL"));
		assertEquals(2, s.getEntradasVendidas());
		assertEquals(16.0, s.getRecaudacion(), DELTA);
	}

	@Test
	@DisplayName("C8 (0.25 puntos): venderEntradas() rechaza tipos no válidos sin modificar nada")
	void testVenderEntradasTipoInvalido() {
		Sala s = sala(10, 8.0);

		assertFalse(s.venderEntradas(2, "GRATIS"));
		assertFalse(s.venderEntradas(2, "normal"));
		assertFalse(s.venderEntradas(2, ""));
		assertEquals(0, s.getEntradasVendidas());
		assertEquals(0.0, s.getRecaudacion(), DELTA);

		s.venderEntradas(3, "NORMAL");
		assertFalse(s.venderEntradas(1, "GRATIS"));
		assertEquals(3, s.getEntradasVendidas());
		assertEquals(24.0, s.getRecaudacion(), DELTA);
	}

	@Test
	@DisplayName("C9 (0.25 puntos): venderEntradas() rechaza si no caben (todo o nada)")
	void testVenderEntradasExcedeAforo() {
		Sala s = sala(10, 8.0);

		assertFalse(s.venderEntradas(11, "NORMAL"));
		assertEquals(0, s.getEntradasVendidas());
		assertEquals(0.0, s.getRecaudacion(), DELTA);

		assertTrue(s.venderEntradas(4, "NORMAL"));
		assertFalse(s.venderEntradas(7, "NORMAL"), "Solo quedan 6 plazas");
		assertEquals(4, s.getEntradasVendidas(), "No se debe vender ninguna si no caben todas");
		assertEquals(32.0, s.getRecaudacion(), DELTA);
		assertEquals(6, s.plazasLibres());
	}

	@Test
	@DisplayName("C10 (0.25 puntos): venderEntradas() permite llenar la sala justo y luego rechaza")
	void testVenderEntradasSalaLlena() {
		Sala s = sala(10, 8.0);

		assertTrue(s.venderEntradas(10, "NORMAL"), "Si caben exactamente, se debe poder vender");
		assertEquals(10, s.getEntradasVendidas());
		assertEquals(0, s.plazasLibres());
		assertEquals(80.0, s.getRecaudacion(), DELTA);

		assertFalse(s.venderEntradas(1, "NORMAL"));
		assertFalse(s.venderEntradas(1, "VIP"));
		assertEquals(10, s.getEntradasVendidas());
		assertEquals(80.0, s.getRecaudacion(), DELTA);
	}

	@Test
	@DisplayName("C11 (0.5 puntos): venderHastaCompletar() vende las pedidas o las que quepan")
	void testVenderHastaCompletar() {
		Sala s = sala(10, 8.0);
		s.venderEntradas(4, "NORMAL");

		// Caben todas las pedidas
		assertEquals(3, s.venderHastaCompletar(3, "NORMAL"));
		assertEquals(7, s.getEntradasVendidas());
		assertEquals(3, s.plazasLibres());

		// Se piden más de las que caben: vende solo las que quedan
		assertEquals(3, s.venderHastaCompletar(100, "NORMAL"),
				"Debe devolver las entradas realmente vendidas, no las solicitadas");
		assertEquals(10, s.getEntradasVendidas());
		assertEquals(0, s.plazasLibres());
	}

	@Test
	@DisplayName("C12 (0.25 puntos): venderHastaCompletar() casos límite")
	void testVenderHastaCompletarLimites() {
		// Sala llena
		Sala llena = sala(5, 8.0);
		llena.venderEntradas(5, "NORMAL");
		assertEquals(0, llena.venderHastaCompletar(3, "NORMAL"));
		assertEquals(5, llena.getEntradasVendidas());

		// Solicitadas 0 o negativas
		Sala s = sala(5, 8.0);
		assertEquals(0, s.venderHastaCompletar(0, "NORMAL"));
		assertEquals(0, s.venderHastaCompletar(-4, "NORMAL"));
		assertEquals(0, s.getEntradasVendidas());

		// Tipo no válido
		assertEquals(0, s.venderHastaCompletar(3, "GRATIS"));
		assertEquals(0, s.getEntradasVendidas());
		assertEquals(0.0, s.getRecaudacion(), DELTA);

		// Solicitadas == plazas libres exactas
		assertEquals(5, s.venderHastaCompletar(5, "NORMAL"));
		assertEquals(5, s.getEntradasVendidas());
	}

	@Test
	@DisplayName("C13 (0.25 puntos): venderHastaCompletar() actualiza la recaudación")
	void testVenderHastaCompletarRecaudacion() {
		Sala s = sala(6, 8.0);

		assertEquals(2, s.venderHastaCompletar(2, "VIP"));
		assertEquals(24.0, s.getRecaudacion(), DELTA);

		assertEquals(4, s.venderHastaCompletar(10, "JUBILADO"));
		assertEquals(40.0, s.getRecaudacion(), DELTA);
		assertEquals(6, s.getEntradasVendidas());
	}

	@Test
	@DisplayName("C14 (0.5 puntos): dibujarOcupacion()")
	void testDibujarOcupacion() {
		// Vacía
		Sala s = sala(5, 8.0);
		assertEquals("OOOOO", s.dibujarOcupacion());

		// Parcialmente ocupada
		s.venderEntradas(2, "NORMAL");
		assertEquals("XXOOO", s.dibujarOcupacion());

		s.venderEntradas(2, "NORMAL");
		assertEquals("XXXXO", s.dibujarOcupacion());

		// Llena
		s.venderEntradas(1, "NORMAL");
		assertEquals("XXXXX", s.dibujarOcupacion());

		// Aforo de una sola plaza
		Sala una = sala(1, 8.0);
		assertEquals("O", una.dibujarOcupacion());
		una.venderEntradas(1, "NORMAL");
		assertEquals("X", una.dibujarOcupacion());

		// La longitud siempre coincide con el aforo
		Sala grande = sala(12, 8.0);
		grande.venderEntradas(7, "NORMAL");
		assertEquals(12, grande.dibujarOcupacion().length());
		assertEquals("XXXXXXXOOOOO", grande.dibujarOcupacion());

		// Aforo 0: cadena vacía
		assertEquals("", sala(0, 8.0).dibujarOcupacion());
	}

	// ==================================================================
	// D. CINE (1.75)
	// ==================================================================

	@Test
	@DisplayName("D1 (0.25 puntos): Cine - constructor, getters y sala inicial nula")
	void testCineConstructor() {
		Cine cine = new Cine("Cinesa", "Madrid");

		assertEquals("Cinesa", cine.getNombre());
		assertEquals("Madrid", cine.getCiudad());
		assertNull(cine.getSala(), "Un cine nuevo no tiene sala");

		Cine otro = new Cine("Yelmo", "Valencia");
		assertEquals("Yelmo", otro.getNombre());
		assertEquals("Valencia", otro.getCiudad());
		assertEquals("Cinesa", cine.getNombre());
	}

	@Test
	@DisplayName("D2 (0.25 puntos): registrarSala() guarda la referencia")
	void testRegistrarSala() {
		Cine cine = new Cine("Cinesa", "Madrid");
		Sala s = sala(50, 9.5);

		cine.registrarSala(s);

		assertNotNull(cine.getSala());
		assertSame(s, cine.getSala());
		assertEquals(50, cine.getSala().getAforo());
	}

	@Test
	@DisplayName("D3 (0.25 puntos): puedeEntrar() sin sala devuelve false y no lanza excepción")
	void testPuedeEntrarSinSala() {
		Cine cine = new Cine("Cinesa", "Madrid");

		assertFalse(puedeEntrarSinExcepcion(cine, 0));
		assertFalse(puedeEntrarSinExcepcion(cine, 30));
		assertFalse(puedeEntrarSinExcepcion(cine, 99));
	}

	@Test
	@DisplayName("D4 (0.25 puntos): puedeEntrar() con sala sin película devuelve false y no lanza excepción")
	void testPuedeEntrarSinPelicula() {
		Cine cine = new Cine("Cinesa", "Madrid");
		cine.registrarSala(new Sala(1, 10, 8.0, null));

		assertFalse(puedeEntrarSinExcepcion(cine, 0));
		assertFalse(puedeEntrarSinExcepcion(cine, 30));
	}

	@Test
	@DisplayName("D5 (0.5 puntos): puedeEntrar() según la clasificación de la película")
	void testPuedeEntrarConPelicula() {
		Cine cine = new Cine("Cinesa", "Madrid");

		cine.registrarSala(new Sala(1, 10, 8.0, new Pelicula("Joker", 122, "+16")));
		assertFalse(cine.puedeEntrar(15));
		assertTrue(cine.puedeEntrar(16));
		assertTrue(cine.puedeEntrar(40));

		cine.registrarSala(new Sala(2, 10, 8.0, new Pelicula("Toy Story", 81, "TP")));
		assertTrue(cine.puedeEntrar(0));
		assertTrue(cine.puedeEntrar(70));

		cine.registrarSala(new Sala(3, 10, 8.0, new Pelicula("Saw", 103, "+18")));
		assertFalse(cine.puedeEntrar(17));
		assertTrue(cine.puedeEntrar(18));

		cine.registrarSala(new Sala(4, 10, 8.0, new Pelicula("Rara", 90, "+99")));
		assertFalse(cine.puedeEntrar(60));
	}

	@Test
	@DisplayName("D6 (0.25 puntos): Relación completa Cine -> Sala -> Pelicula")
	void testRelacionCompleta() {
		Cine cine = new Cine("Cinesa", "Madrid");
		Pelicula saw = new Pelicula("Saw", 103, "+18");
		cine.registrarSala(new Sala(1, 20, 8.0, saw));

		assertEquals("Saw", cine.getSala().getPelicula().getTitulo());
		assertEquals(103, cine.getSala().getPelicula().getDuracion());
		assertFalse(cine.puedeEntrar(10));

		// Las ventas hechas a través del cine afectan a la misma sala
		assertTrue(cine.getSala().venderEntradas(2, "VIP"));
		assertEquals(2, cine.getSala().getEntradasVendidas());
		assertEquals(24.0, cine.getSala().getRecaudacion(), DELTA);
		assertEquals("XXOOOOOOOOOOOOOOOOOO", cine.getSala().dibujarOcupacion());

		// Registrar otra sala sustituye a la anterior
		cine.registrarSala(new Sala(2, 30, 7.0, new Pelicula("Coco", 105, "TP")));
		assertEquals(2, cine.getSala().getNumero());
		assertEquals("Coco", cine.getSala().getPelicula().getTitulo());
		assertEquals(0, cine.getSala().getEntradasVendidas());
		assertTrue(cine.puedeEntrar(5));
	}

	// ==================================================================
	// E. toString() (0.75)
	// ==================================================================

	@Test
	@DisplayName("E1 (0.25 puntos): Pelicula.toString()")
	void testToStringPelicula() {
		assertEquals("Pelicula [titulo=Dune, duracion=155, clasificacion=+12]", pelicula().toString());
	}

	@Test
	@DisplayName("E2 (0.25 puntos): Sala.toString()")
	void testToStringSala() {
		Sala s = sala(10, 8.0);
		assertEquals("Sala [numero=1, aforo=10, entradasVendidas=0, precioBase=8.0, recaudacion=0.0, "
				+ "pelicula=Pelicula [titulo=Dune, duracion=155, clasificacion=+12]]", s.toString());

		s.venderEntradas(3, "NORMAL");
		assertEquals("Sala [numero=1, aforo=10, entradasVendidas=3, precioBase=8.0, recaudacion=24.0, "
				+ "pelicula=Pelicula [titulo=Dune, duracion=155, clasificacion=+12]]", s.toString());
	}

	@Test
	@DisplayName("E3 (0.25 puntos): Cine.toString()")
	void testToStringCine() {
		Cine cine = new Cine("Cinesa", "Madrid");
		assertEquals("Cine [nombre=Cinesa, ciudad=Madrid, sala=null]", cine.toString());

		cine.registrarSala(sala(10, 8.0));
		assertEquals("Cine [nombre=Cinesa, ciudad=Madrid, sala=Sala [numero=1, aforo=10, entradasVendidas=0, "
				+ "precioBase=8.0, recaudacion=0.0, pelicula=Pelicula [titulo=Dune, duracion=155, "
				+ "clasificacion=+12]]]", cine.toString());
	}
}