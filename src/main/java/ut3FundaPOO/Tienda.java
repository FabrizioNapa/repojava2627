package ut3FundaPOO;

public class Tienda {
	
	private String nombre;
	private String dirección;
	private Cliente cliente;
	
	public Tienda(String nombre, String dirección) {
		super();
		this.nombre = nombre;
		this.dirección = dirección;
	}
	
	@Override
	public String toString() {
		return "La tienda " + nombre + " con dirección " + dirección + " tiene los siguientes clientes: " + cliente;
	}
	public void agregarCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
}
