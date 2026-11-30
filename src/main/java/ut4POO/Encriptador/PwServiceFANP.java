package ut4POO.Encriptador;

import org.jasypt.util.password.BasicPasswordEncryptor;

public class PwServiceFANP {
	
	private BasicPasswordEncryptor passwordEncryptor;

	public PwServiceFANP () {
		this.passwordEncryptor = new BasicPasswordEncryptor();
	}
	
	
	/**
	 * Metodo que recibe una contraseña y la encripta
	 * @param contrasena
	 * @return contraseña encriptada
	 */
	
	public String encriptarContrasena(String contrasena) {
		
		return passwordEncryptor.encryptPassword(contrasena);
		}
	
	public boolean verificarContrasena(String contrasena,String contrasenaEncriptada) {
		return passwordEncryptor.checkPassword(contrasena, contrasenaEncriptada);
	}
}
