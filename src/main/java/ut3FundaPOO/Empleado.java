package ut3FundaPOO;

public class Empleado {

	private int codEmpleado;
	private String NIF;
	private String nombre;
	private String apellido;
	private double salario;
	public Empleado(String nIF, String nombre, String apellido) {
		super();
		NIF = nIF;
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	public Empleado(int codEmpleado, String nIF, String nombre, String apellido, double salario) {
		super();
		this.codEmpleado = codEmpleado;
		NIF = nIF;
		this.nombre = nombre;
		this.apellido = apellido;
		this.salario = salario;
	}

	public Empleado() {
		super();
	}
	
	public void setNombre(String nombre){
		this.nombre = nombre;
	}

	public String toString() {
		return "Empleado [codEmpleado=" + codEmpleado + ", NIF=" + NIF + ", nombre=" + nombre + ", apellido=" + apellido
				+ ", salario=" + salario + "]";
	}
	
	
}


