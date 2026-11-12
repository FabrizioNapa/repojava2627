package ut3FundaPOO;

public class CuentaBancariaTest {

	public static void main(String[] args) {
		CuentaBancaria Fabrizio = new CuentaBancaria("Fabrizio",1000);
		Fabrizio.ingresar(500);
		Fabrizio.consultarSaldo();
		Fabrizio.retirar(200);
		Fabrizio.consultarSaldo();
		Fabrizio.getTitular();
		System.out.println(Fabrizio.toString());
		Fabrizio.getNumeroCuentas();
		
	}
}
