package ut3FundaPOO.Liga;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Tests JUnit 5 para Liga, EquipoFutbol y las clases de jugadores.
 * Se usan los nombres de metodos tal y como estan ahora en tu codigo
 * (por ejemplo getnumAsistencias y getEntidad).
 */
class LigaTest {

	private final PrintStream salidaOriginal = System.out;
	private ByteArrayOutputStream salida;

	@BeforeEach
	void capturarSalida() {
		salida = new ByteArrayOutputStream();
		System.setOut(new PrintStream(salida));
	}

	@AfterEach
	void restaurarSalida() {
		System.setOut(salidaOriginal);
	}

	// ---------- Metodos auxiliares para crear datos de prueba ----------

	/** Crea un equipo cuyos tres delanteros suman golesIzq + golesDcha + golesCentro. */
	private EquipoFutbol crearEquipo(String nombre, int golesIzq, int golesDcha, int golesCentro, int puntos) {
		return new EquipoFutbol(nombre, "Ciudad " + nombre, "Campo " + nombre, LocalDate.of(1900, 1, 1),
				new Entrenador("Entrenador " + nombre, 50, 20, 3),
				new Portero("Portero " + nombre, 30, 10),
				new Defensa("Central1", 25, 1), new Defensa("Central2", 26, 2),
				new Defensa("InteriorIzq", 27, 3), new Defensa("InteriorDcha", 28, 4),
				new Centrocampista("Medio1", 24, 5), new Centrocampista("Medio2", 25, 6),
				new Centrocampista("Medio3", 26, 7),
				new Delantero("ExtremoIzq", 22, golesIzq), new Delantero("ExtremoDcha", 23, golesDcha),
				new Delantero("DelanteroCentro", 24, golesCentro), puntos);
	}

	private Liga crearLigaPorDefecto() {
		return new Liga(crearEquipo("A", 5, 5, 5, 0), // 15 goles
				crearEquipo("B", 3, 3, 3, 0), // 9 goles
				crearEquipo("C", 4, 4, 4, 0), // 12 goles
				crearEquipo("D", 4, 4, 4, 0)); // 12 goles
	}

	// =====================================================================
	// DELANTERO
	// =====================================================================
	@Nested
	class DelanteroTest {

		@Test
		void constructorYGetters() {
			Delantero d = new Delantero("Raul", 30, 12);
			assertEquals("Raul", d.getNombre());
			assertEquals(30, d.getEdad());
			assertEquals(12, d.getGolesAnotados());
		}

		@Test
		void setters() {
			Delantero d = new Delantero("Raul", 30, 12);
			d.setNombre("Luis");
			d.setEdad(31);
			d.setGolesAnotados(20);
			assertEquals("Luis", d.getNombre());
			assertEquals(31, d.getEdad());
			assertEquals(20, d.getGolesAnotados());
		}

		@Test
		void toStringContieneLosDatos() {
			String s = new Delantero("Raul", 30, 12).toString();
			assertTrue(s.contains("nombre=Raul"));
			assertTrue(s.contains("edad=30"));
			assertTrue(s.contains("golesAnotados=12"));
		}

		@Test
		void toStringIndicaLaClaseCorrecta() {
			assertTrue(new Delantero("Raul", 30, 12).toString().startsWith("Delantero ["));
		}
	}

	// =====================================================================
	// DEFENSA
	// =====================================================================
	@Nested
	class DefensaTest {

		@Test
		void constructorYGetters() {
			Defensa d = new Defensa("Sergio", 33, 4);
			assertEquals("Sergio", d.getNombre());
			assertEquals(33, d.getEdad());
			assertEquals(4, d.getPenaltisCometidos());
		}

		@Test
		void setters() {
			Defensa d = new Defensa("Sergio", 33, 4);
			d.setNombre("Pique");
			d.setEdad(35);
			d.setPenaltisCometidos(9);
			assertEquals("Pique", d.getNombre());
			assertEquals(35, d.getEdad());
			assertEquals(9, d.getPenaltisCometidos());
		}

		@Test
		void toStringCorrecto() {
			assertEquals("Defensa [nombre=Sergio, edad=33, penaltisCometidos=4]",
					new Defensa("Sergio", 33, 4).toString());
		}
	}

	// =====================================================================
	// CENTROCAMPISTA
	// =====================================================================
	@Nested
	class CentrocampistaTest {

		@Test
		void constructorYGetters() {
			Centrocampista c = new Centrocampista("Xavi", 28, 15);
			assertEquals("Xavi", c.getNombre());
			assertEquals(28, c.getEdad());
			assertEquals(15, c.getnumAsistencias());
		}

		@Test
		void setters() {
			Centrocampista c = new Centrocampista("Xavi", 28, 15);
			c.setNombre("Iniesta");
			c.setEdad(29);
			c.setnumAsistencias(20);
			assertEquals("Iniesta", c.getNombre());
			assertEquals(29, c.getEdad());
			assertEquals(20, c.getnumAsistencias());
		}

		@Test
		void toStringContieneLosDatos() {
			String s = new Centrocampista("Xavi", 28, 15).toString();
			assertTrue(s.contains("nombre=Xavi"));
			assertTrue(s.contains("edad=28"));
			assertTrue(s.contains("numAsistencias=15"));
		}

		@Test
		void toStringIndicaLaClaseCorrecta() {
			
			assertTrue(new Centrocampista("Xavi", 28, 15).toString().startsWith("Centrocampista ["));
		}
	}

	// =====================================================================
	// PORTERO
	// =====================================================================
	@Nested
	class PorteroTest {

		@Test
		void constructorYGetters() {
			Portero p = new Portero("Iker", 35, 7);
			assertEquals("Iker", p.getNombre());
			assertEquals(35, p.getEdad());
			assertEquals(7, p.getGolesRecibidos());
		}

		@Test
		void setters() {
			Portero p = new Portero("Iker", 35, 7);
			p.setNombre("Casillas");
			p.setEdad(36);
			p.setGolesRecibidos(0);
			assertEquals("Casillas", p.getNombre());
			assertEquals(36, p.getEdad());
			assertEquals(0, p.getGolesRecibidos());
		}

		@Test
		void toStringCorrecto() {
			assertEquals("Portero [nombre=Iker, edad=35, golesRecibidos=7]",
					new Portero("Iker", 35, 7).toString());
		}
	}

	// =====================================================================
	// ENTRENADOR
	// =====================================================================
	@Nested
	class EntrenadorTest {

		@Test
		void constructorYGetters() {
			Entrenador e = new Entrenador("Pep", 52, 20, 30);
			assertEquals("Pep", e.getEntidad());
			assertEquals(52, e.getEdad());
			assertEquals(20, e.getAñosExperiencia());
			assertEquals(30, e.getTitulos());
		}

		@Test
		void setters() {
			Entrenador e = new Entrenador("Pep", 52, 20, 30);
			e.setEntidad("Xavi");
			e.setEdad(44);
			e.setAñosExperiencia(3);
			e.setTitulos(2);
			assertEquals("Xavi", e.getEntidad());
			assertEquals(44, e.getEdad());
			assertEquals(3, e.getAñosExperiencia());
			assertEquals(2, e.getTitulos());
		}

		@Test
		void toStringCorrecto() {
			assertEquals("Entrenador [entidad=Pep, edad=52, añosExperiencia=20, titulos=30]",
					new Entrenador("Pep", 52, 20, 30).toString());
		}
	}

	// =====================================================================
	// EQUIPO FUTBOL
	// =====================================================================
	@Nested
	class EquipoFutbolTest {

		@Test
		void constructorGuardaTodosLosDatos() {
			LocalDate fecha = LocalDate.of(1902, 3, 6);
			Entrenador entrenador = new Entrenador("Pep", 52, 20, 30);
			Portero portero = new Portero("Iker", 35, 7);
			Defensa c1 = new Defensa("C1", 20, 1), c2 = new Defensa("C2", 21, 2);
			Defensa ii = new Defensa("II", 22, 3), id = new Defensa("ID", 23, 4);
			Centrocampista m1 = new Centrocampista("M1", 24, 5), m2 = new Centrocampista("M2", 25, 6),
					m3 = new Centrocampista("M3", 26, 7);
			Delantero ei = new Delantero("EI", 27, 8), ed = new Delantero("ED", 28, 9),
					dc = new Delantero("DC", 29, 10);

			EquipoFutbol e = new EquipoFutbol("Madrid", "Madrid", "Bernabeu", fecha, entrenador, portero, c1, c2, ii, id,
					m1, m2, m3, ei, ed, dc, 6);

			assertEquals("Madrid", e.getNombreEquipo());
			assertEquals("Madrid", e.getCiudad());
			assertEquals("Bernabeu", e.getNombreCampo());
			assertEquals(fecha, e.getFechaFundacion());
			assertSame(entrenador, e.getEntrenador());
			assertSame(portero, e.getPorteroTitular());
			assertSame(c1, e.getCentral1());
			assertSame(c2, e.getCentral2());
			assertSame(ii, e.getInteriorIzq());
			assertSame(id, e.getInteriorDcha());
			assertSame(m1, e.getCentrocampista1());
			assertSame(m2, e.getCentrocampista2());
			assertSame(m3, e.getCentrocampista3());
			assertSame(ei, e.getExtremoIzq());
			assertSame(ed, e.getExtremoDcha());
			assertSame(dc, e.getDelanteroCentro());
			assertEquals(6, e.getPuntos());
		}

		@Test
		void settersDeDatosBasicos() {
			EquipoFutbol e = crearEquipo("A", 1, 1, 1, 0);
			e.setNombreEquipo("Nuevo");
			e.setCiudad("Toledo");
			e.setNombreCampo("Salto del Caballo");
			e.setFechaFundacion(LocalDate.of(2000, 5, 17));
			e.setPuntos(42);
			assertEquals("Nuevo", e.getNombreEquipo());
			assertEquals("Toledo", e.getCiudad());
			assertEquals("Salto del Caballo", e.getNombreCampo());
			assertEquals(LocalDate.of(2000, 5, 17), e.getFechaFundacion());
			assertEquals(42, e.getPuntos());
		}

		@Test
		void settersDeJugadoresYEntrenador() {
			EquipoFutbol e = crearEquipo("A", 1, 1, 1, 0);
			Entrenador entrenador = new Entrenador("Nuevo", 40, 5, 1);
			Portero portero = new Portero("PNuevo", 20, 0);
			Defensa d = new Defensa("DNuevo", 20, 0);
			Centrocampista m = new Centrocampista("MNuevo", 20, 0);
			Delantero f = new Delantero("FNuevo", 20, 99);

			e.setEntrenador(entrenador);
			e.setPorteroTitular(portero);
			e.setCentral1(d);
			e.setCentral2(d);
			e.setInteriorIzq(d);
			e.setInteriorDcha(d);
			e.setCentrocampista1(m);
			e.setCentrocampista2(m);
			e.setCentrocampista3(m);
			e.setExtremoIzq(f);
			e.setExtremoDcha(f);
			e.setDelanteroCentro(f);

			assertSame(entrenador, e.getEntrenador());
			assertSame(portero, e.getPorteroTitular());
			assertSame(d, e.getCentral1());
			assertSame(d, e.getCentral2());
			assertSame(d, e.getInteriorIzq());
			assertSame(d, e.getInteriorDcha());
			assertSame(m, e.getCentrocampista1());
			assertSame(m, e.getCentrocampista2());
			assertSame(m, e.getCentrocampista3());
			assertSame(f, e.getExtremoIzq());
			assertSame(f, e.getExtremoDcha());
			assertSame(f, e.getDelanteroCentro());
		}

		@Test
		void toStringIncluyeNombrePuntosYJugadores() {
			String s = crearEquipo("Madrid", 1, 2, 3, 7).toString();
			assertTrue(s.startsWith("EquipoFutbol ["));
			assertTrue(s.contains("nombreEquipo=Madrid"));
			assertTrue(s.contains("puntos=7"));
			assertTrue(s.contains("delanteroCentro="));
			assertTrue(s.contains("golesAnotados=3"));
		}

		@Test
		void puntosIniciales() {
			assertEquals(0, crearEquipo("A", 1, 1, 1, 0).getPuntos());
			assertEquals(10, crearEquipo("A", 1, 1, 1, 10).getPuntos());
		}
	}

	// =====================================================================
	// LIGA: constructor, getters, setters, toString
	// =====================================================================
	@Nested
	class LigaBasicosTest {

		@Test
		void constructorYGetters() {
			EquipoFutbol a = crearEquipo("A", 1, 1, 1, 0);
			EquipoFutbol b = crearEquipo("B", 1, 1, 1, 0);
			EquipoFutbol c = crearEquipo("C", 1, 1, 1, 0);
			EquipoFutbol d = crearEquipo("D", 1, 1, 1, 0);
			Liga liga = new Liga(a, b, c, d);
			assertSame(a, liga.getEquipo1());
			assertSame(b, liga.getEquipo2());
			assertSame(c, liga.getEquipo3());
			assertSame(d, liga.getEquipo4());
		}

		@Test
		void setters() {
			Liga liga = crearLigaPorDefecto();
			EquipoFutbol n1 = crearEquipo("N1", 1, 1, 1, 0);
			EquipoFutbol n2 = crearEquipo("N2", 1, 1, 1, 0);
			EquipoFutbol n3 = crearEquipo("N3", 1, 1, 1, 0);
			EquipoFutbol n4 = crearEquipo("N4", 1, 1, 1, 0);
			liga.setEquipo1(n1);
			liga.setEquipo2(n2);
			liga.setEquipo3(n3);
			liga.setEquipo4(n4);
			assertSame(n1, liga.getEquipo1());
			assertSame(n2, liga.getEquipo2());
			assertSame(n3, liga.getEquipo3());
			assertSame(n4, liga.getEquipo4());
		}

		@Test
		void toStringIncluyeLosCuatroEquipos() {
			String s = crearLigaPorDefecto().toString();
			assertTrue(s.startsWith("Liga ["));
			assertTrue(s.contains("equipo1="));
			assertTrue(s.contains("equipo2="));
			assertTrue(s.contains("equipo3="));
			assertTrue(s.contains("equipo4="));
			assertTrue(s.contains("nombreEquipo=A"));
			assertTrue(s.contains("nombreEquipo=D"));
		}
	}

	// =====================================================================
	// LIGA: simularPartido
	// =====================================================================
	@Nested
	class SimularPartidoTest {

		@Test
		void ganaElEquipoAConMasGoles() {
			Liga liga = crearLigaPorDefecto(); // A=15, B=9
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			assertEquals(3, liga.getEquipo1().getPuntos());
			assertEquals(0, liga.getEquipo2().getPuntos());
			assertTrue(salida.toString().contains("Gana A"));
		}

		@Test
		void ganaElEquipoBConMasGoles() {
			Liga liga = crearLigaPorDefecto(); // B=9, A=15 pero invertimos el orden
			liga.simularPartido(liga.getEquipo2(), liga.getEquipo1());
			assertEquals(0, liga.getEquipo2().getPuntos());
			assertEquals(3, liga.getEquipo1().getPuntos());
			assertTrue(salida.toString().contains("Gana A"));
		}

		@Test
		void empateDaUnPuntoACadaEquipo() {
			Liga liga = crearLigaPorDefecto(); // C=12, D=12
			liga.simularPartido(liga.getEquipo3(), liga.getEquipo4());
			assertEquals(1, liga.getEquipo3().getPuntos());
			assertEquals(1, liga.getEquipo4().getPuntos());
			assertTrue(salida.toString().contains("Empate"));
		}

		@Test
		void empateConDistintaDistribucionDeGoles() {
			EquipoFutbol x = crearEquipo("X", 10, 0, 0, 0); // 10
			EquipoFutbol y = crearEquipo("Y", 2, 3, 5, 0); // 10
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(1, x.getPuntos());
			assertEquals(1, y.getPuntos());
		}

		@Test
		void ganaPorUnSoloGolDeDiferencia() {
			EquipoFutbol x = crearEquipo("X", 3, 3, 4, 0); // 10
			EquipoFutbol y = crearEquipo("Y", 3, 3, 3, 0); // 9
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(3, x.getPuntos());
			assertEquals(0, y.getPuntos());
		}

		@Test
		void sumaLosTresDelanterosNoSoloUno() {
			// X tiene un delantero muy bueno pero Y tiene mas goles en total
			EquipoFutbol x = crearEquipo("X", 10, 0, 0, 0); // 10
			EquipoFutbol y = crearEquipo("Y", 4, 4, 4, 0); // 12
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(0, x.getPuntos());
			assertEquals(3, y.getPuntos());
		}

		@Test
		void tieneEnCuentaCadaPosicionDelantera() {
			// Solo cambia el delantero centro
			EquipoFutbol x = crearEquipo("X", 1, 1, 9, 0); // 11
			EquipoFutbol y = crearEquipo("Y", 1, 1, 1, 0); // 3
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(3, x.getPuntos());

			// Solo cambia el extremo izquierdo
			EquipoFutbol p = crearEquipo("P", 9, 1, 1, 0);
			EquipoFutbol q = crearEquipo("Q", 1, 1, 1, 0);
			liga.simularPartido(p, q);
			assertEquals(3, p.getPuntos());

			// Solo cambia el extremo derecho
			EquipoFutbol r = crearEquipo("R", 1, 9, 1, 0);
			EquipoFutbol s = crearEquipo("S", 1, 1, 1, 0);
			liga.simularPartido(r, s);
			assertEquals(3, r.getPuntos());
		}

		@Test
		void losPuntosSeAcumulanSobreLosYaExistentes() {
			EquipoFutbol x = crearEquipo("X", 5, 5, 5, 10);
			EquipoFutbol y = crearEquipo("Y", 1, 1, 1, 4);
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(13, x.getPuntos());
			assertEquals(4, y.getPuntos());
		}

		@Test
		void empateSumaSobreLosPuntosYaExistentes() {
			EquipoFutbol x = crearEquipo("X", 2, 2, 2, 10);
			EquipoFutbol y = crearEquipo("Y", 2, 2, 2, 4);
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(11, x.getPuntos());
			assertEquals(5, y.getPuntos());
		}

		@Test
		void variosPartidosAcumulanPuntos() {
			Liga liga = crearLigaPorDefecto(); // A=15, B=9, C=12, D=12
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2()); // A gana
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo3()); // A gana
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo4()); // A gana
			liga.simularPartido(liga.getEquipo3(), liga.getEquipo4()); // empate
			liga.simularPartido(liga.getEquipo2(), liga.getEquipo3()); // C gana
			liga.simularPartido(liga.getEquipo2(), liga.getEquipo4()); // D gana

			assertEquals(9, liga.getEquipo1().getPuntos());
			assertEquals(0, liga.getEquipo2().getPuntos());
			assertEquals(4, liga.getEquipo3().getPuntos());
			assertEquals(4, liga.getEquipo4().getPuntos());
		}

		@Test
		void liguillaCompletaTodosContraTodos() {
			Liga liga = crearLigaPorDefecto();
			EquipoFutbol[] equipos = { liga.getEquipo1(), liga.getEquipo2(), liga.getEquipo3(), liga.getEquipo4() };
			int totalPartidos = 0;
			for (int i = 0; i < equipos.length; i++) {
				for (int j = i + 1; j < equipos.length; j++) {
					liga.simularPartido(equipos[i], equipos[j]);
					totalPartidos++;
				}
			}
			assertEquals(6, totalPartidos);
			// A: 3 victorias = 9 | B: 0 | C y D: 1 victoria + 1 empate = 4
			assertEquals(9, equipos[0].getPuntos());
			assertEquals(0, equipos[1].getPuntos());
			assertEquals(4, equipos[2].getPuntos());
			assertEquals(4, equipos[3].getPuntos());
		}

		@Test
		void elTotalDePuntosPorPartidoEsTresOUno() {
			// Victoria: se reparten 3 puntos. Empate: se reparten 2 puntos.
			Liga liga = crearLigaPorDefecto();
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			assertEquals(3, liga.getEquipo1().getPuntos() + liga.getEquipo2().getPuntos());
			liga.simularPartido(liga.getEquipo3(), liga.getEquipo4());
			assertEquals(2, liga.getEquipo3().getPuntos() + liga.getEquipo4().getPuntos());
		}

		@Test
		void elResultadoEsElMismoSiSeRepiteElPartido() {
			Liga liga = crearLigaPorDefecto();
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			assertEquals(6, liga.getEquipo1().getPuntos());
			assertEquals(0, liga.getEquipo2().getPuntos());
		}

		@Test
		void conGolesACero() {
			EquipoFutbol x = crearEquipo("X", 0, 0, 0, 0);
			EquipoFutbol y = crearEquipo("Y", 0, 0, 0, 0);
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(1, x.getPuntos());
			assertEquals(1, y.getPuntos());
			assertTrue(salida.toString().contains("Empate"));
		}

		@Test
		void modificarGolesDeUnDelanteroCambiaElResultado() {
			Liga liga = crearLigaPorDefecto(); // C=12, D=12 -> empate
			liga.getEquipo3().getExtremoIzq().setGolesAnotados(10); // C=18
			liga.simularPartido(liga.getEquipo3(), liga.getEquipo4());
			assertEquals(3, liga.getEquipo3().getPuntos());
			assertEquals(0, liga.getEquipo4().getPuntos());
		}

		@Test
		void siSeCambiaUnDelanteroPorSetterSeUsaElNuevo() {
			Liga liga = crearLigaPorDefecto(); // B=9
			liga.getEquipo2().setDelanteroCentro(new Delantero("Crack", 25, 100));
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			assertEquals(0, liga.getEquipo1().getPuntos());
			assertEquals(3, liga.getEquipo2().getPuntos());
			assertTrue(salida.toString().contains("Gana B"));
		}

		@Test
		void noModificaLosPuntosDeEquiposQueNoJuegan() {
			Liga liga = crearLigaPorDefecto();
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			assertEquals(0, liga.getEquipo3().getPuntos());
			assertEquals(0, liga.getEquipo4().getPuntos());
		}

		@Test
		void elMismoEquipoContraSiMismoEmpataYSumaDosPuntos() {
			// Caso limite: mismo objeto como A y B. Empata y recibe 1 + 1 puntos.
			Liga liga = crearLigaPorDefecto();
			EquipoFutbol a = liga.getEquipo1();
			liga.simularPartido(a, a);
			assertEquals(2, a.getPuntos());
		}

		@Test
		void conEquipoNuloLanzaNullPointerException() {
			// No hay validaciones (aun no las habeis dado), asi que se espera NPE.
			Liga liga = crearLigaPorDefecto();
			assertThrows(NullPointerException.class, () -> liga.simularPartido(null, liga.getEquipo2()));
			assertThrows(NullPointerException.class, () -> liga.simularPartido(liga.getEquipo1(), null));
		}

		@Test
		void conDelanteroNuloLanzaNullPointerException() {
			EquipoFutbol sinDelantero = new EquipoFutbol("Roto", "X", "X", LocalDate.now(), null, null, null, null,
					null, null, null, null, null, null, null, null, 0);
			Liga liga = crearLigaPorDefecto();
			assertThrows(NullPointerException.class, () -> liga.simularPartido(sinDelantero, liga.getEquipo1()));
		}

		@Test
		void golesNegativosSeSumanTalCual() {
			// Sin validaciones, un valor negativo se acepta y afecta al resultado.
			EquipoFutbol x = crearEquipo("X", -5, 0, 0, 0); // -5
			EquipoFutbol y = crearEquipo("Y", 0, 0, 0, 0); // 0
			Liga liga = new Liga(x, y, crearEquipo("Z", 0, 0, 0, 0), crearEquipo("W", 0, 0, 0, 0));
			liga.simularPartido(x, y);
			assertEquals(0, x.getPuntos());
			assertEquals(3, y.getPuntos());
		}
	}

	// =====================================================================
	// LIGA: listarPuntos
	// =====================================================================
	@Nested
	class ListarPuntosTest {

		@Test
		void muestraCabeceraYLosCuatroEquipos() {
			Liga liga = crearLigaPorDefecto();
			liga.listarPuntos();
			String s = salida.toString();
			assertTrue(s.contains("Puntos por equipo:"));
			assertTrue(s.contains("A: 0 puntos"));
			assertTrue(s.contains("B: 0 puntos"));
			assertTrue(s.contains("C: 0 puntos"));
			assertTrue(s.contains("D: 0 puntos"));
		}

		@Test
		void muestraUnaLineaPorEquipoMasLaCabecera() {
			Liga liga = crearLigaPorDefecto();
			liga.listarPuntos();
			String[] lineas = salida.toString().trim().split("\\R");
			assertEquals(5, lineas.length);
		}

		@Test
		void respetaElOrdenEquipo1AEquipo4() {
			Liga liga = crearLigaPorDefecto();
			liga.listarPuntos();
			String s = salida.toString();
			int posA = s.indexOf("A: ");
			int posB = s.indexOf("B: ");
			int posC = s.indexOf("C: ");
			int posD = s.indexOf("D: ");
			assertTrue(posA < posB && posB < posC && posC < posD);
		}

		@Test
		void muestraLosPuntosActualizadosDespuesDeJugar() {
			Liga liga = crearLigaPorDefecto();
			liga.simularPartido(liga.getEquipo1(), liga.getEquipo2());
			liga.simularPartido(liga.getEquipo3(), liga.getEquipo4());
			salida.reset();
			liga.listarPuntos();
			String s = salida.toString();
			assertTrue(s.contains("A: 3 puntos"));
			assertTrue(s.contains("B: 0 puntos"));
			assertTrue(s.contains("C: 1 puntos"));
			assertTrue(s.contains("D: 1 puntos"));
		}

		@Test
		void muestraPuntosAsignadosConSetPuntos() {
			Liga liga = crearLigaPorDefecto();
			liga.getEquipo4().setPuntos(27);
			liga.listarPuntos();
			assertTrue(salida.toString().contains("D: 27 puntos"));
		}

		@Test
		void noOrdenaPorPuntos() {
			Liga liga = crearLigaPorDefecto();
			liga.getEquipo1().setPuntos(1);
			liga.getEquipo4().setPuntos(100);
			liga.listarPuntos();
			String s = salida.toString();
			assertTrue(s.indexOf("A: 1 puntos") < s.indexOf("D: 100 puntos"));
		}
	}
}