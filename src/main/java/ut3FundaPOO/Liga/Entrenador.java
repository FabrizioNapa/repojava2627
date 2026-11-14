package ut3FundaPOO.Liga;

public class Entrenador {

	private String entidad;
	private int edad;
	private int añosExperiencia;
	private int titulos;
	
	public Entrenador(String entidad, int edad, int añosExperiencia, int titulos) {
		super();
		this.entidad = entidad;
		this.edad = edad;
		this.añosExperiencia = añosExperiencia;
		this.titulos = titulos;
		
	}

	public String getEntidad() {
		return entidad;
	}

	public void setEntidad(String entidad) {
		this.entidad = entidad;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getAñosExperiencia() {
		return añosExperiencia;
	}

	public void setAñosExperiencia(int añosExperiencia) {
		this.añosExperiencia = añosExperiencia;
	}

	public int getTitulos() {
		return titulos;
	}

	public void setTitulos(int titulos) {
		this.titulos = titulos;
	}

	@Override
	public String toString() {
		return "Entrenador [entidad=" + entidad + ", edad=" + edad + ", añosExperiencia=" + añosExperiencia
				+ ", titulos=" + titulos + "]";
	}
	
	
	
}
