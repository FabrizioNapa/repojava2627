package ut4POO.costesFlota;

public class MotoRepartoGasolina extends Vehiculo{
	
	private double litrosPor100Km;
	
	
	public MotoRepartoGasolina(String matricula, double autonomiaKm, boolean enRuta, double litrosPor100Km) {
		super(matricula, autonomiaKm, enRuta);
		this.litrosPor100Km = litrosPor100Km;
		// TODO Auto-generated constructor stub
	}


	@Override
	public double calcularCosteRuta(double km, double precioUnidad) {
		if (km<1) {
			throw new IllegalArgumentException("La ruta no puede tener 0km");
		}else if (precioUnidad <0) {
			throw new IllegalArgumentException("El precio de la gasolina no puede ser menor que 0");
		}else {
			return (km/100)*precioUnidad*litrosPor100Km;
		}
	}


	@Override
	public String toString() {
		return "MotoRepartoGasolina [litrosPor100Km=" + litrosPor100Km + ", getMatricula()=" + getMatricula()
				+ ", getAutonomiaKm()=" + getAutonomiaKm() + ", isEnRuta()=" + isEnRuta() + "]";
	}
	
	
	
}