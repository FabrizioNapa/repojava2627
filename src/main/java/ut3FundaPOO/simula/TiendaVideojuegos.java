package ut3FundaPOO.simula;

public class TiendaVideojuegos {

	private String nombre;
	private String direccion;
	private Cliente cliente;
	
	public TiendaVideojuegos(String nombre, String direccion) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
	}
	//getters
	public Cliente getCliente() {
		return cliente;
	}

	public String getNombre() {
		return nombre;
	}
	

	public String getDireccion() {
		return direccion;
	}
	
	
	
	public void registrarCliente(Cliente cliente) {
		this.cliente = cliente;
	}
}
