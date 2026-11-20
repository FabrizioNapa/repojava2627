package ut3FundaPOO.exaut3;

public class Alumno {

	private String nombre;
	private String email;
	private Curso curso;
	
	//constructor
	
	public Alumno(String nombre, String email) {
		super();
		this.nombre = nombre;
		this.email = email;
	}
	
	//getters

	public String getNombre() {
		return nombre;
	}

	public String getEmail() {
		return email;
	}

	public Curso getCurso() {
		return curso;
	}
	
	//to string

	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", email=" + email + ", curso=" + curso + "]";
	}
	
	//metodos
	
	public void matricularCurso(Curso curso) {
		this.curso = curso;
	}
	
	
}
