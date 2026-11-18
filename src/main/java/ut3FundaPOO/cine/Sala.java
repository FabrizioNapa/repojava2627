package ut3FundaPOO.cine;

public class Sala {

	private int numero;
	private int aforo;
	private int entradasVendidas = 0;
	private double precioBase;
	private double recaudacion = 0;
	
	private Pelicula pelicula;

	public Sala(int numero, int aforo, double precioBase, Pelicula pelicula) {
		
		this.numero = numero;
		this.aforo = aforo;
		this.precioBase = precioBase;
		this.pelicula = pelicula;
	}

	public int getNumero() {
		return numero;
	}

	public int getAforo() {
		return aforo;
	}

	public int getEntradasVendidas() {
		return entradasVendidas;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public double getRecaudacion() {
		return recaudacion;
	}

	public Pelicula getPelicula() {
		return pelicula;
	}

	@Override
	public String toString() {
		return "Sala [numero=" + numero + ", aforo=" + aforo + ", entradasVendidas=" + entradasVendidas
				+ ", precioBase=" + precioBase + ", recaudacion=" + recaudacion + ", pelicula=" + pelicula + "]";
	}
	
	//metodos
	
	public double calcularPrecio(String tipoEntrada) {
		
		return switch(tipoEntrada) {
		case "NORMAL" -> this.precioBase;
		case "ESTUDIANTE" -> this.precioBase * 0.75;
		case "JUBILADO" -> this.precioBase/2;
		case "VIP" -> this.precioBase*1.5;
		default -> -1;
		};	
	}
	
	public int plazasLibres() {
		return (this.aforo-this.entradasVendidas);
	}
	
	public boolean venderEntradas(int cantidad, String tipoEntrada) {
		if (cantidad > 0 && (calcularPrecio(tipoEntrada) != -1)){
			if (cantidad <= plazasLibres()){
			this.recaudacion += cantidad * calcularPrecio(tipoEntrada);
			this.entradasVendidas += cantidad;
			
			return true;
		}else {
			return false;
		}
			
		}else {
			return false;
		}
	}
	
	//vender hasta completar
	public int venderHastaCompletar(int solicitadas, String tipoEntrada) {
	    double precio = calcularPrecio(tipoEntrada);
	    int vendidas = 0;

	    if (solicitadas > 0 && precio != -1) {
	        while (vendidas < solicitadas && plazasLibres() > 0) {
	            this.entradasVendidas++;
	            this.recaudacion += precio;
	            vendidas++;
	        }
	    }

	    return vendidas;
	}
	
	public String dibujarOcupacion() {
		String ocupacion = "";
		for(int i = 0;i<this.entradasVendidas;i++){
			ocupacion += "X";
		}
		for(int i = 0;i<plazasLibres();i++){
			ocupacion += "O";
		}
		return ocupacion;
	}
	
}
