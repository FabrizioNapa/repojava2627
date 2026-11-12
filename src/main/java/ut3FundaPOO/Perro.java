package ut3FundaPOO;

public class Perro {
	

	private String nombre;
	private int edad;
	private String raza;

	public Perro(String nombre, int edad, String raza) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.raza = raza;
	}
	
	@Override
	public String toString() {
		return "El nombre del perro es: " + nombre + " con una edad de " + edad + " y su raza es " + raza;
	}
	
	public void hacerRuido(){
		System.out.println("Bark");
	}

}
