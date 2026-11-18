package ut3FundaPOO.cine;

public class Pelicula {

	private String titulo;
	private int duracion;
	private String clasificacion;
	private static int totalPeliculas = 0;

	//constructor
	public Pelicula(String titulo, int duración, String clasificacion) {
		totalPeliculas++;
		this.titulo = titulo;
		this.duracion = duración;
		this.clasificacion = clasificacion;
	}

	public String getTitulo() {
		return titulo;
	}

	public int getDuracion() {
		return duracion;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public static int getTotalPeliculas() {
		return totalPeliculas;
	}

	@Override
	public String toString() {
		return "Pelicula [titulo=" + titulo + ", duracion=" + duracion + ", clasificacion=" + clasificacion + "]";
	}
	
	//metodos
	
	public boolean esApta(int edad) {
		
		return switch(this.clasificacion) {
		case "TP" -> true;
		case "+7" -> edad >= 7;
		case "+12" -> edad >=12;
 		case "+16" -> edad >=16;
 		case "+18" -> edad >=18;
		default -> false;
		
		};
	}
	
}
