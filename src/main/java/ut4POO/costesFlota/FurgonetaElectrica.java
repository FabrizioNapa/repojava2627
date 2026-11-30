package ut4POO.costesFlota;

public class FurgonetaElectrica extends Vehiculo{
	
	private double kwhPor100Km;
	
	
	public FurgonetaElectrica(String matricula, double autonomiaKm, boolean enRuta,double kwhPor100Km) {
		super(matricula, autonomiaKm, enRuta);
		this.kwhPor100Km = kwhPor100Km;
		// TODO Auto-generated constructor stub
	}


	@Override
	public double calcularCosteRuta(double km, double precioUnidad) {
		if (km<1) {
			throw new IllegalArgumentException("La ruta no puede tener 0km");
		}else if (precioUnidad <0) {
			throw new IllegalArgumentException("El precio del kw/h no puede ser menor que 0");
		}else {
			return (km/100)*precioUnidad*kwhPor100Km;
		}
	}


	@Override
	public String toString() {
		return "FurgonetaElectrica [kwhPor100Km=" + kwhPor100Km + ", getMatricula()=" + getMatricula()
				+ ", getAutonomiaKm()=" + getAutonomiaKm() + ", isEnRuta()=" + isEnRuta() + "]";
	}

	
	
	
	
	
}