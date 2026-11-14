package ut3FundaPOO.Liga;

public class Delantero {

	private String nombre;
	int edad;
	int golesAnotados;
	
	public Delantero(String nombre, int edad, int golesAnotados) {
		this.nombre = nombre;
		this.edad = edad;
		this.golesAnotados = golesAnotados;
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

	public int getGolesAnotados() {
		return golesAnotados;
	}

	public void setGolesAnotados(int golesAnotados) {
		this.golesAnotados = golesAnotados;
	}

	@Override
	public String toString() {
		return "Delantero [nombre=" + nombre + ", edad=" + edad + ", golesAnotados=" + golesAnotados + "]";
	}
	
	
	
}
