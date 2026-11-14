package ut3FundaPOO.Liga;

public class Portero {

	private String nombre;
	private int edad;
	int golesRecibidos;
	
	public Portero(String nombre, int edad, int golesRecibidos) {
		this.nombre = nombre;
		this.edad = edad;
		this.golesRecibidos = golesRecibidos;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getGolesRecibidos() {
		return golesRecibidos;
	}

	public void setGolesRecibidos(int golesRecibidos) {
		this.golesRecibidos = golesRecibidos;
	}

	@Override
	public String toString() {
		return "Portero [nombre=" + nombre + ", edad=" + edad + ", golesRecibidos=" + golesRecibidos + "]";
	}
	
	
	
}
