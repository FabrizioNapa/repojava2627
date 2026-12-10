package ut4POO.exaut4;

public class MasajistaNapaPerez extends IntegranteSeleccionNapaPerez {

	private String titulacion;
	private int aniosExperiencia;
	
	//constructor
	public MasajistaNapaPerez(int id, String nombre, String apellidos, int edad,String titulacion,int aniosExperiencia) {
		super(id, nombre, apellidos, edad);
		this.titulacion = titulacion;
		this.aniosExperiencia = aniosExperiencia;
		// TODO Auto-generated constructor stub
	}
	
	//metodos
	public void darMasaje() {
		System.out.println(this.nombre + ": " + "Doy un masaje");
	}
	
	
}
