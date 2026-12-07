package ut4POO.vehiculos;

public class VehiculoTurismo extends Vehiculo {
	
	private int numPlazas;
	
	public VehiculoTurismo(String matricula, String marca, String modelo, int anioFabricacion, Categorias categorias,int numPlazas) {
		super(matricula, marca, modelo, anioFabricacion, categorias);
		this.numPlazas = numPlazas;
	}

	@Override
	public void importeAlquiler(float tarifaDiaria, int dias) {
		
		this.setPrecioAlquiler(tarifaDiaria * dias + 5 * numPlazas);
		
	}
	
	
	

}
