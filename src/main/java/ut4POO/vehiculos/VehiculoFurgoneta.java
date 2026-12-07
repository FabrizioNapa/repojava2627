package ut4POO.vehiculos;

public class VehiculoFurgoneta extends Vehiculo{
	
	private float cargaMaximaKg;
	
	public VehiculoFurgoneta(String matricula, String marca, String modelo, int anioFabricacion, Categorias categorias, float cargaMaximaKg) {
		super(matricula, marca, modelo, anioFabricacion, categorias);
		this.cargaMaximaKg=cargaMaximaKg;
	}

	@Override
	public void importeAlquiler(float tarifaDiaria, int dias) {
		this.setPrecioAlquiler((float) (tarifaDiaria*dias+0.02*cargaMaximaKg));
		
	}
	
	

	
}
