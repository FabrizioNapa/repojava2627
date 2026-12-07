package ut4POO.vehiculos;

//Este ejercicio es para practicar para el examen

public abstract class Vehiculo {
	
	public enum Categorias{
		ECONOMICO,COMPACTO,FAMILIAR,LUJO,DEPORTIVO
	}
	
	private String matricula;
	private String marca;
	private String modelo;
	private int anioFabricacion;
	private float precioAlquiler;
	protected Categorias categorias;
	
	//constructor de la clase Vehiculo
	
	public Vehiculo(String matricula, String marca, String modelo, int anioFabricacion, Categorias categorias) {
		super();
		this.matricula = matricula;
		this.marca = marca;
		this.modelo = modelo;
		this.anioFabricacion = anioFabricacion;
		this.categorias = categorias;
	}

	public float getPrecioAlquiler() {
		return precioAlquiler;
	}

	public void setPrecioAlquiler(float precioAlquiler) {
		this.precioAlquiler = precioAlquiler;
	}
	
	@Override
    public boolean equals(Object objeto) {
        if (this == objeto)
            return true;
        if (!(objeto instanceof Vehiculo))
            return false;
        Vehiculo vehiculo2 = (Vehiculo) objeto;
        return this.getPrecioAlquiler() == vehiculo2.getPrecioAlquiler();
    }

	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo + ", anioFabricacion="
				+ anioFabricacion + ", precioAlquiler=" + precioAlquiler + ", categorias=" + categorias + "]";
	}
	
	//Metodo abstracto obligatorio para las clases hijas
	
	public abstract void importeAlquiler(float tarifaDiaria, int dias);
	
	
}
