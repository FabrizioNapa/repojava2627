package ut4POO.Encriptador;

public class PwServiceFANPTest {

	public static void main(String[] args) {
		// mi clase para encriptar contraseñas
		
		PwServiceFANP servicioEncriptador = new PwServiceFANP();
		
		String passwordDeMario = "osopanda32";
		String passwordEncriptada = servicioEncriptador.encriptarContrasena(passwordDeMario);
		System.out.println(passwordEncriptada);
		System.out.println(servicioEncriptador.verificarContrasena(passwordDeMario, passwordEncriptada));
	}
	
	

}
