package ut3FundaPOO;

public class TestTiendaPerroCliente {

	public static void main(String[] args) {
		//generamos un perro
		Perro Fox = new Perro("Fox",2,"Pastor Aleman");
		Fox.hacerRuido();
		System.out.println(Fox.toString());
		//Generamos un cliente
		Cliente Fabrizio = new Cliente("Fabrizio","Dirección");
		//asignamos un perro
		Fabrizio.comprarPerro(Fox);
		//vemos si se ha guardado la info
		System.out.println(Fabrizio.toString());
		//Creamos tienda
		Tienda tienda1 = new Tienda("Tienda1","Direccion1");
		//le asignamos un cliente
		tienda1.agregarCliente(Fabrizio);
		//Mostramos al info por pantalla
		System.out.println(tienda1.toString());
		
		
		

	}

}
