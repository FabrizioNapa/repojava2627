package ut3FundaPOO.simula;

public class Cliente {

	private String nombre;
	private String email;
	private Videojuego videojuego;
	
	public Cliente(String nombre, String email) {
		this.nombre = nombre;
		this.email = email;
	}
//getters
	public String getNombre() {
		return nombre;
	}

	public String getEmail() {
		return email;
	}

	public Videojuego getVideojuego() {
		return videojuego;
	}
	
	@Override
	public String toString() {
		return "Cliente [nombre=" + nombre + ", email=" + email + ", videojuego=" + videojuego + "]";
	}
	
	//metodo comprarVideojuego
	
	public void comprarVideojuego(Videojuego videojuego) {
		this.videojuego = videojuego;
	}
	
	
	
	
	
}
