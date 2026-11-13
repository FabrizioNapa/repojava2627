package ut3FundaPOO.adif;

public class AtochaTest {
	public static void main(String[] args) {
		//Creamos maquinista
		Maquinista Fabrizio = new Maquinista("Fabrizio","dni",1000000,"Jefe de maquinista");
		//creamos mecanico
		Mecanico Adrian = new Mecanico("Adrian","Telefono","Cambio de aceite");
		//Creamos jefe estación
		JefeEstacion JuanAntonio = new JefeEstacion("Juan Antonio","dni","un dia random");
		//Creamos locomotora
		Locomotora locomotora1 = new Locomotora("AKK2774H",650,1997,Adrian);
		//tren
		Tren tren1 = new Tren(locomotora1,Fabrizio);
		//Creamos un vagon
		Vagon vagon1 = new Vagon(1,1000,300,"Patatas");
		//Engancho el vagon
		tren1.enganchaVagon(vagon1);
		
		
		
		
	}
}
