package ut3FundaPOO;

public class Contador {
	
	


	static int contadorLocalStatic =0; //variable estatica comun a todos los objetos, solo se guarda 1 a la vez y es para todos los obj
	
	
	public Contador() {
		//quiero que cada vez que cree un objeto de tipo Contador se incremente la variable
		contadorLocalStatic++;
		System.out.println("En el constructor de contador y vale "+contadorLocalStatic);
	}
	@Override
	public String toString() {
		return "contadorLocalStatic = "+contadorLocalStatic;
	}
	
	
	
	
}
