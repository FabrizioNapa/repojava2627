package ut4POO.costesFlota;

public abstract class Vehiculo {

	private String matricula;
	private double autonomiaKm;
	private boolean enRuta;
	
	public Vehiculo(String matricula, double autonomiaKm, boolean enRuta) {
		super();
		//matricula no nula ni vacía
		if (matricula == null || matricula.isBlank()) {
			throw  new IllegalArgumentException("La matricula no puede ser nula o estar vacia");
		}else if (autonomiaKm <1) {
				throw new IllegalArgumentException("Los kilometros de autonomía no pueden ser menores que cero");
			}else {
				this.matricula = matricula;
				this.autonomiaKm = autonomiaKm;
				this.enRuta = enRuta;

			}
			}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public double getAutonomiaKm() {
		return autonomiaKm;
	}

	public void setAutonomiaKm(double autonomiaKm) {
		this.autonomiaKm = autonomiaKm;
	}

	public boolean isEnRuta() {
		return enRuta;
	}

	public void setEnRuta(boolean enRuta) {
		this.enRuta = enRuta;
	}
	
	//metodo abstacto
	public abstract double calcularCosteRuta(double km, double precioUnidad);

}
