package ut4POO.geometria;

public class Triangulo extends Figura {
	private double base;
	private double altura;
	
	public Triangulo(double base, double altura) {
		super();
		this.base = base;
		this.altura = altura;
	}
	
	public void calcularArea(){
		this.total = (this.base * this.altura)/2;
	}
	
}
