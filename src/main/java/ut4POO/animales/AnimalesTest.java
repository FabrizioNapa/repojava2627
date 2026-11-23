package ut4POO.animales;

public class AnimalesTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Perro miperro = new Perro("Miperro",1);
		Gato migato = new Gato("Migato",2);
		System.out.println(migato.toString());
		miperro.saludar();
		migato.saludar();
	}

}
