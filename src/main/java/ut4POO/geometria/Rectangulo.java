package ut4POO.geometria;

public class Rectangulo extends Figura {

	private double base;
	private double altura;
	
	public Rectangulo(double base, double altura) {
		super();
		this.base = base;
		this.altura = altura;
	}
	
	
	public void calcularArea(){
		this.total = this.base * this.altura;
	}
	
	
}
