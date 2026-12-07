package ut4POO.climatizacion;

public abstract class Climatizador {

	private String codigo;
	private double potenciaKw;
	private boolean enFuncionamiento;
	
	public Climatizador(String codigo, double potenciaKw, boolean enFuncionamiento) {
		super();
		// Llamamos a los setters para reutilizar sus validaciones
		this.setCodigo(codigo);
		this.setPotenciaKw(potenciaKw);
		this.setEnFuncionamiento(enFuncionamiento);
	}

	public String getCodigo() {
		return codigo;
	}

	public double getPotenciaKw() {
		return potenciaKw;
	}

	public boolean isEnFuncionamiento() {
		return enFuncionamiento;
	}

	public void setCodigo(String codigo) {
		// isBlank() comprueba que no sea "" ni solo espacios en blanco ("   ")
		if (codigo == null || codigo.isBlank()) {
			throw new IllegalArgumentException("El codigo no puede ser nulo o estar vacío");
		}
		this.codigo = codigo;
	}
	 
	public void setPotenciaKw(double potenciaKw) {
		if (potenciaKw <= 0) {
			throw new IllegalArgumentException("La potencia debe ser mayor que 0");
		}
		this.potenciaKw = potenciaKw;
	}

	public void setEnFuncionamiento(boolean enFuncionamiento) {
		this.enFuncionamiento = enFuncionamiento;
	}

	
	
	//Metodo
	
	@Override
	public String toString() {
		return "Climatizador [codigo=" + codigo + ", potenciaKw=" + potenciaKw + ", enFuncionamiento="
				+ enFuncionamiento + "]";
	}

	public abstract double calcularCosteUso(double horas, double precioUnidad);
	
}
