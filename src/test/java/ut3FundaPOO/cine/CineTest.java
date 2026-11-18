package ut3FundaPOO.cine;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Evaluación:
 * Prueba 1 -> 2 puntos
 * Prueba 2 -> 2 puntos
 * Prueba 3 -> 2 puntos
 * Prueba 4 -> 2 puntos
 * Prueba 5 -> 2 puntos
 *
 * Total: 10 puntos
 */
class CineTest {

	private static final double DELTA = 0.001;

	@Test
	@DisplayName("Prueba 1 (2 puntos): Pelicula - constructor, esApta (switch) y contador estático")
	void testPelicula() {

		int totalInicial = Pelicula.getTotalPeliculas();

		Pelicula infantil = new Pelicula("Toy Story", 81, "TP");
		Pelicula juvenil = new Pelicula("Spider-Man", 121, "+12");
		Pelicula adulta = new Pelicula("Oppenheimer", 180, "+18");
		Pelicula rara = new Pelicula("Desconocida", 90, "+99");

		// Constructor
		assertEquals("Toy Story", infantil.getTitulo());
		assertEquals(81, infantil.getDuracion());
		assertEquals("TP", infantil.getClasificacion());

		// esApta
		assertTrue(infantil.esApta(3));
		assertFalse(juvenil.esApta(11));
		assertTrue(juvenil.esApta(12));
		assertTrue(juvenil.esApta(30));
		assertFalse(adulta.esApta(17));
		assertTrue(adulta.esApta(18));
		assertFalse(rara.esApta(50));

		// Contador estático
		assertEquals(totalInicial + 4, Pelicula.getTotalPeliculas());
	}

	@Test
	@DisplayName("Prueba 2 (2 puntos): Sala - calcularPrecio (switch)")
	void testCalcularPrecio() {

		Pelicula pelicula = new Pelicula("Dune", 155, "+12");
		Sala sala = new Sala(1, 10, 8.0, pelicula);

		assertEquals(8.0, sala.calcularPrecio("NORMAL"), DELTA);
		assertEquals(6.0, sala.calcularPrecio("ESTUDIANTE"), DELTA);
		assertEquals(4.0, sala.calcularPrecio("JUBILADO"), DELTA);
		assertEquals(12.0, sala.calcularPrecio("VIP"), DELTA);
		assertEquals(-1.0, sala.calcularPrecio("GRATIS"), DELTA);
	}

	@Test
	@DisplayName("Prueba 3 (2 puntos): Sala - venderEntradas (condicionales)")
	void testVenderEntradas() {

		Pelicula pelicula = new Pelicula("Dune", 155, "+12");
		Sala sala = new Sala(1, 10, 8.0, pelicula);

		// Estado inicial
		assertEquals(0, sala.getEntradasVendidas());
		assertEquals(0.0, sala.getRecaudacion(), DELTA);
		assertEquals(10, sala.plazasLibres());

		// Venta válida
		assertTrue(sala.venderEntradas(3, "NORMAL"));
		assertEquals(3, sala.getEntradasVendidas());
		assertEquals(24.0, sala.getRecaudacion(), DELTA);
		assertEquals(7, sala.plazasLibres());

		// Ventas inválidas: no deben modificar nada
		assertFalse(sala.venderEntradas(8, "NORMAL"));   // no caben
		assertFalse(sala.venderEntradas(0, "NORMAL"));   // cantidad 0
		assertFalse(sala.venderEntradas(-2, "NORMAL"));  // cantidad negativa
		assertFalse(sala.venderEntradas(2, "GRATIS"));   // tipo no válido
		assertEquals(3, sala.getEntradasVendidas());
		assertEquals(24.0, sala.getRecaudacion(), DELTA);

		// Venta que completa la sala
		assertTrue(sala.venderEntradas(7, "ESTUDIANTE"));
		assertEquals(10, sala.getEntradasVendidas());
		assertEquals(66.0, sala.getRecaudacion(), DELTA);
		assertEquals(0, sala.plazasLibres());

		// Sala llena
		assertFalse(sala.venderEntradas(1, "NORMAL"));
	}

	@Test
	@DisplayName("Prueba 4 (2 puntos): Sala - venderHastaCompletar (while) y dibujarOcupacion (for)")
	void testBucles() {

		Pelicula pelicula = new Pelicula("Dune", 155, "+12");

		// dibujarOcupacion con la sala vacía
		Sala sala = new Sala(1, 5, 8.0, pelicula);
		assertEquals("OOOOO", sala.dibujarOcupacion());

		// dibujarOcupacion con entradas vendidas
		sala.venderEntradas(2, "NORMAL");
		assertEquals("XXOOO", sala.dibujarOcupacion());

		// Se piden más de las que caben: solo se venden las libres
		assertEquals(3, sala.venderHastaCompletar(10, "NORMAL"));
		assertEquals("XXXXX", sala.dibujarOcupacion());
		assertEquals(0, sala.plazasLibres());
		assertEquals(40.0, sala.getRecaudacion(), DELTA);

		// Sala llena: no se vende nada
		assertEquals(0, sala.venderHastaCompletar(1, "NORMAL"));

		// Se piden menos de las que caben: se venden todas las pedidas
		Sala otra = new Sala(2, 4, 8.0, pelicula);
		assertEquals(2, otra.venderHastaCompletar(2, "VIP"));
		assertEquals(2, otra.getEntradasVendidas());
		assertEquals(24.0, otra.getRecaudacion(), DELTA);
		assertEquals("XXOO", otra.dibujarOcupacion());

		// Tipo no válido: no se vende nada
		assertEquals(0, otra.venderHastaCompletar(3, "GRATIS"));
		assertEquals(2, otra.getEntradasVendidas());
	}

	@Test
	@DisplayName("Prueba 5 (2 puntos): Relación completa Cine -> Sala -> Pelicula y puedeEntrar()")
	void testRelacionCompleta() {

		Cine cine = new Cine("Cinesa", "Madrid");

		assertEquals("Cinesa", cine.getNombre());
		assertEquals("Madrid", cine.getCiudad());
		assertNull(cine.getSala());

		// Sin sala registrada nadie puede entrar (y no debe lanzar excepción)
		assertFalse(cine.puedeEntrar(30));

		// Sala sin película
		cine.registrarSala(new Sala(1, 10, 8.0, null));
		assertFalse(cine.puedeEntrar(30));

		// Sala con película
		Pelicula pelicula = new Pelicula("Joker", 122, "+16");
		Sala sala = new Sala(3, 50, 9.5, pelicula);
		cine.registrarSala(sala);

		assertNotNull(cine.getSala());
		assertEquals(3, cine.getSala().getNumero());
		assertEquals(50, cine.getSala().getAforo());
		assertEquals(9.5, cine.getSala().getPrecioBase(), DELTA);
		assertEquals("Joker", cine.getSala().getPelicula().getTitulo());

		assertFalse(cine.puedeEntrar(15));
		assertTrue(cine.puedeEntrar(16));
		assertTrue(cine.puedeEntrar(40));
	}
}