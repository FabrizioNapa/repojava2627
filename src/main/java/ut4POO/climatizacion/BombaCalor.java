package ut4POO.climatizacion;

public class BombaCalor extends Climatizador{
	
	private double kwhPorHora;
	private double cop;
	
	public BombaCalor(String codigo, double potenciaKw, boolean enFuncionamiento,double kwhPorHora,double cop) {
		super(codigo, potenciaKw, enFuncionamiento);
		if (kwhPorHora <=0)
			throw new IllegalArgumentException("El consumo debe ser mayor que 0");
		else if (cop<=1)
			throw new IllegalArgumentException("El coeficiente de rendimiento debe ser mayor que 1");
		
		else{
			this.cop = cop;
			this.kwhPorHora = kwhPorHora;
		}
	}

	@Override
	public double calcularCosteUso(double horas, double precioUnidad) {
		if(horas <=0)
			throw new IllegalArgumentException("Las horas deben ser mayor que 0");
		else if(precioUnidad <=0)
			throw new IllegalArgumentException("El precio de la unidades debe ser mayor que 0");
		else {
		return horas * (kwhPorHora/cop) * precioUnidad;}
	}

	@Override
	public String toString() {
		return "BombaCalor [codigo=" + getCodigo() + ", potenciaKw=" + getPotenciaKw() + ", enFuncionamiento="
				+ isEnFuncionamiento() + ", kwhPorHora=" + kwhPorHora + ", cop=" + cop + "]";
	}
	
	

}
