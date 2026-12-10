package ut4POO.exaut4;

public class EntrenadorNapaPerez extends IntegranteSeleccionNapaPerez {

	private String idFederacion;

	public EntrenadorNapaPerez(int id, String nombre, String apellidos, int edad, String idFederacion) {
		super(id, nombre, apellidos, edad);
		this.idFederacion = idFederacion;
		// TODO Auto-generated constructor stub
	}
	public void dirigirPartido() {
		System.out.println(this.nombre+": "+ "Estoy dirigiendo el partido");
	}
	public void dirigirEntrenamiento() {
		System.out.println(this.nombre+": "+ "Estoy dirigiendo el entrenamiento");
	}
	
}
