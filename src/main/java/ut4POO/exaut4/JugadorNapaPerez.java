package ut4POO.exaut4;

public class JugadorNapaPerez extends IntegranteSeleccionNapaPerez{
	
	
	private int dorsal;
	private String demarcacion;
	
	//metodos
	
	public JugadorNapaPerez(int id, String nombre, String apellidos, int edad,int dorsal,String demarcacion) {
		super(id, nombre, apellidos, edad);
		this.dorsal = dorsal;
		this.demarcacion = demarcacion;
		// TODO Auto-generated constructor stub
	}

	//metodos
	
	public void jugarPartido() {
		System.out.println(this.nombre+": "+ "Estoy jugando un partido");
	}
	public void entrenar() {
		System.out.println(this.nombre+": "+ "Estoy entrenando");
	}
	//no se añade el metodo viajar porque ya está definido en el padre y se puede acceder a el
}
