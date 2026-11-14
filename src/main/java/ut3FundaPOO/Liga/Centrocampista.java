package ut3FundaPOO.Liga;

public class Centrocampista {

	private String nombre;
	int edad;
	int numAsistencias;
	
	public Centrocampista(String nombre, int edad, int numAsistencias) {
		this.nombre = nombre;
		this.edad = edad;
		this.numAsistencias = numAsistencias;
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

	public int getnumAsistencias() {
		return numAsistencias;
	}

	public void setnumAsistencias(int numAsistencias) {
		this.numAsistencias = numAsistencias;
	}

	@Override
	public String toString() {
		return "Centrocampista [nombre=" + nombre + ", edad=" + edad + ", numAsistencias=" + numAsistencias + "]";
	}
	
	
	
}
