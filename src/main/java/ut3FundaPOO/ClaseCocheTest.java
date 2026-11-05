package ut3FundaPOO;

public class ClaseCocheTest {

	public static void main(String[] args) {
		//voy a crear mi coche
		ClassCoche fabrizio = new ClassCoche("Azul",150,10.3);
		
		System.out.println("De que color es el coche? " +fabrizio.getsColor());
		//ver todos los atributos del coche
		System.out.println("Todos los datos del coche de una" + fabrizio.toString());
		fabrizio.acelerar();
		System.out.println("El coche acelera a "+fabrizio.getiVelocidad());
		fabrizio.tunear();
		System.out.println("El coche ha cambiado de color a "+fabrizio.getsColor());
		fabrizio.tunear();
		System.out.println("El coche ahora mide: "+fabrizio.getdTamanyo());
	}
	

}
