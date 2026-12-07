package ut4POO.climatizacion;

public class CalefactorGas extends Climatizador{
	
	private double m3PorHora;

	public CalefactorGas(String codigo, double potenciaKw, boolean enFuncionamiento,double m3PorHora) {
		super(codigo, potenciaKw, enFuncionamiento);
		if (m3PorHora <=0)
			throw new IllegalArgumentException("m3PorHora debe ser mayor que 0");
		else {
			this.m3PorHora = m3PorHora;
		}
		
	}

	@Override
	public double calcularCosteUso(double horas, double precioUnidad) {
		if(horas <=0)
			throw new IllegalArgumentException("Las horas deben ser mayor que 0");
		else if(precioUnidad <=0)
			throw new IllegalArgumentException("El precio de la unidades debe ser mayor que 0");
		else {
		return (horas * m3PorHora * precioUnidad);}
	}
	
	

	@Override
	public String toString() {
		return "CalefactorGas [codigo=" + getCodigo() + ", potenciaKw=" + getPotenciaKw() + ", enFuncionamiento="
				+ isEnFuncionamiento() + ", m3PorHora=" + m3PorHora + "]";
	}
}
