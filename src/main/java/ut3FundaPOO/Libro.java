package ut3FundaPOO;

public class Libro {

	private String titulo;
	private String autor;
	private int paginasTotales;
	private int paginasLeidas = 0;
	
	//Constructor
	
	public Libro(String titulo, String autor, int paginasTotales) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.paginasTotales = paginasTotales;
	}
	
	//getters
	
	public String getAutor() {
		return autor;
	}

	public int getPaginasTotales() {
		return paginasTotales;
	}

	public int getPaginasLeidas() {
		return paginasLeidas;
	}
	
	public String getTitulo() {
		return this.titulo;
	}
	
	//metodos

	public void leer(int paginas) {
		if (paginas > 0) {
			if (paginas > (paginasTotales - paginasLeidas)){
				paginasLeidas = paginasTotales;
			}else{
				paginasLeidas += paginas;
			}
		}else{
			System.out.println("Error, introduzca un numero mayor que 0");
		}
		
	}
	public boolean estaTerminado(){
		return paginasTotales == paginasLeidas;
	}
	
	public String mostrarInformacion() {
		return "El libro " + titulo + " del autor autor " + autor + " tiene " + paginasTotales
				+ " páginas y has leido " + paginasLeidas + " páginas";
	}
	
	
	
}
