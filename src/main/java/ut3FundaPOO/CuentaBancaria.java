package ut3FundaPOO;

public class CuentaBancaria {
	
	private static int contador = 0;
	private String nombre;
	private double saldo;
	
	public CuentaBancaria(String nombre, double saldo) {
		contador++;
		this.nombre = nombre;
		this.saldo = saldo;
	}
	
	public String getTitular() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public void getNumeroCuentas() {
		System.out.println("El numero de cuentas creadas es de: "+contador);
	}
	@Override
	public String toString() {
		return "El saldo actual de " + nombre + " es de: " + saldo + "€";
	
	}
	//metodos
	public void ingresar(double numero){
		saldo += numero;
		System.out.println("Ha ingresado "+ numero+"€");
	}
	public void retirar(double numero){
		saldo -= numero;
		System.out.println("Ha retirado "+ numero+"€");
	}
	public void consultarSaldo(){
		System.out.println("El saldo actual es de: "+saldo+"€");
	}
	
}





