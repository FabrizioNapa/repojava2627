package ut3FundaPOO.cine;

public class Cine {

	private String nombre;
	private String ciudad;
	private Sala sala;
	
	public Cine(String nombre, String ciudad) {
		this.nombre = nombre;
		this.ciudad = ciudad;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCiudad() {
		return ciudad;
	}

	public Sala getSala() {
		return sala;
	}

	@Override
	public String toString() {
		return "Cine [nombre=" + nombre + ", ciudad=" + ciudad + ", sala=" + sala + "]";
	}

	//metodos
	
	public void registrarSala(Sala sala) {
		this.sala = sala;
	}
	
	public boolean puedeEntrar(int edad) {
	    return this.sala != null 
	        && this.sala.getPelicula() != null 
	        && this.sala.getPelicula().esApta(edad);
	}
	
	
}
