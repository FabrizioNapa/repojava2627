package ut3FundaPOO;

public class PersonaTest {

	public static void main(String[] args) {
		// creo mi persona
		Persona Fabrizio = new Persona("Fabrizio",21,1.75);
		System.out.println("La persona tiene estos datos "+ Fabrizio.toString());
		Fabrizio.saludar();
		Fabrizio.cumpleaños();
		Fabrizio.crecer();
		
		Persona Adrian = new Persona("Adrian",21,1.81);
		System.out.println("La persona tiene estos datos "+ Adrian.toString());
		Adrian.saludar();
		Adrian.cumpleaños();
		Adrian.crecer();
	}

}
