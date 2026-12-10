package ut4POO.exaut4;

public class IntegranteSeleccionNapaPerez {
	
	//datos de los integrantes
	
	public int id;
	public String nombre;
	public String apellidos;
	public int edad;
	
	//constructor
	
	public IntegranteSeleccionNapaPerez(int id, String nombre, String apellidos, int edad) {
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
	}
	public void concentrarse() {
		System.out.println(this.nombre+": "+ "Me estoy concentrando");
	}
	public void viajar() {
		System.out.println(this.nombre+": "+ "Estoy viajando");
	}
	
	public void getNombreCompleto() {
		System.out.println(this.nombre + " " + this.apellidos);
	}
	
}
