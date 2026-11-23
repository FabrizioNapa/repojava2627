package ut4POO.animales;

public class Animales {

	private String nombre;
	private int edad;
	
	public Animales(String nombre, int edad) {
		super();
		this.nombre = nombre;
		this.edad = edad;
	}

	@Override
	public String toString() {
		return "Animales [nombre=" + nombre + ", edad=" + edad + "]";
	}
	
	public void saludar() {
		
		if (this instanceof Gato) {
			System.out.println(this.nombre + ": "+"Miau");
		}if (this instanceof Perro) {
			System.out.println(this.nombre + ": "+"Guau");
		}
		
	}
	
}
