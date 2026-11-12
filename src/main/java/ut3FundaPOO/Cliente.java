package ut3FundaPOO;

public class Cliente {
	
	private String Nombre;
	private String direccion;
	private Perro perro;
	
	public Cliente(String nombre, String direccion) {
		super();
		Nombre = nombre;
		this.direccion = direccion;
	}
	public void comprarPerro(Perro perro){
		this.perro = perro;
	}
	
	@Override
	public String toString() {
		return "El cliente " + Nombre + " tiene a " + perro + " con la siguiente direccion: " + direccion;
	}
	
	
}
