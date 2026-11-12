package ut3FundaPOO;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class TiendaPOOTest {

	// ---------------------------------------------------------------
	// PERRO
	// ---------------------------------------------------------------
	@Nested
	class PerroTest {

		private Perro perro;

		@BeforeEach
		void setUp() {
			perro = new Perro("Rex", 5, "Pastor Alemán");
		}

		@Test
		void toStringContieneTodosLosDatos() {
			assertEquals(
					"El nombre del perro es: Rex con una edad de 5 y su raza es Pastor Alemán",
					perro.toString());
		}

		@Test
		void toStringConEdadCero() {
			Perro cachorro = new Perro("Bebé", 0, "Beagle");
			assertTrue(cachorro.toString().contains("una edad de 0"));
		}

		@Test
		void hacerRuidoImprimeBark() {
			PrintStream original = System.out;
			ByteArrayOutputStream salida = new ByteArrayOutputStream();
			System.setOut(new PrintStream(salida));
			try {
				perro.hacerRuido();
			} finally {
				System.setOut(original);
			}
			assertEquals("Bark", salida.toString().trim());
		}
	}

	// ---------------------------------------------------------------
	// CLIENTE
	// ---------------------------------------------------------------
	@Nested
	class ClienteTest {

		private Cliente cliente;
		private Perro perro;

		@BeforeEach
		void setUp() {
			cliente = new Cliente("Ana", "Calle Mayor 1");
			perro = new Perro("Rex", 5, "Pastor Alemán");
		}

		@Test
		void toStringSinPerroMuestraNull() {
			assertEquals(
					"El cliente Ana tiene a null con la siguiente direccion: Calle Mayor 1",
					cliente.toString());
		}

		@Test
		void comprarPerroAsignaElPerro() {
			cliente.comprarPerro(perro);
			assertEquals(
					"El cliente Ana tiene a " + perro + " con la siguiente direccion: Calle Mayor 1",
					cliente.toString());
		}

		@Test
		void comprarOtroPerroSustituyeAlAnterior() {
			Perro otro = new Perro("Luna", 2, "Labrador");
			cliente.comprarPerro(perro);
			cliente.comprarPerro(otro);

			String texto = cliente.toString();
			assertTrue(texto.contains("Luna"));
			assertFalse(texto.contains("Rex"));
		}
	}

	// ---------------------------------------------------------------
	// TIENDA
	// ---------------------------------------------------------------
	@Nested
	class TiendaTest {

		private Tienda tienda;
		private Cliente cliente;

		@BeforeEach
		void setUp() {
			tienda = new Tienda("PetShop", "Avenida Sol 10");
			cliente = new Cliente("Ana", "Calle Mayor 1");
		}

		@Test
		void toStringSinClienteMuestraNull() {
			assertEquals(
					"La tienda PetShop con dirección Avenida Sol 10 tiene los siguientes clientes: null",
					tienda.toString());
		}

		@Test
		void agregarClienteLoIncluyeEnToString() {
			tienda.agregarCliente(cliente);
			assertEquals(
					"La tienda PetShop con dirección Avenida Sol 10 tiene los siguientes clientes: " + cliente,
					tienda.toString());
		}

		@Test
		void agregarOtroClienteSustituyeAlAnterior() {
			Cliente otro = new Cliente("Luis", "Plaza Luna 3");
			tienda.agregarCliente(cliente);
			tienda.agregarCliente(otro);

			String texto = tienda.toString();
			assertTrue(texto.contains("Luis"));
			assertFalse(texto.contains("Ana"));
		}
	}

	// ---------------------------------------------------------------
	// INTEGRACIÓN: Tienda -> Cliente -> Perro
	// ---------------------------------------------------------------
	@Test
	void flujoCompletoTiendaClientePerro() {
		Tienda tienda = new Tienda("PetShop", "Avenida Sol 10");
		Cliente cliente = new Cliente("Ana", "Calle Mayor 1");
		Perro perro = new Perro("Rex", 5, "Pastor Alemán");

		cliente.comprarPerro(perro);
		tienda.agregarCliente(cliente);

		String texto = tienda.toString();
		assertTrue(texto.contains("PetShop"));
		assertTrue(texto.contains("Ana"));
		assertTrue(texto.contains("Calle Mayor 1"));
		assertTrue(texto.contains("Rex"));
		assertTrue(texto.contains("Pastor Alemán"));
	}
}