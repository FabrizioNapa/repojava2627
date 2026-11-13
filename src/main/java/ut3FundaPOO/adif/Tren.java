package ut3FundaPOO.adif;

public class Tren {

	private Locomotora locomotora;
	private Maquinista maquinista;
	private  int numVagones = 0;
	private Vagon vagon1;
	private Vagon vagon2;
	private Vagon vagon3;
	private Vagon vagon4;
	private Vagon vagon5;
	
	public Tren(Locomotora locomotora, Maquinista maquinista) {
		super();
		this.locomotora = locomotora;
		this.maquinista = maquinista;
	}
	
	public void enganchaVagon(Vagon enganchaVagon) {
		switch (numVagones) {
		case 0 -> vagon1 = enganchaVagon;
		case 1 -> vagon2 = enganchaVagon;
		case 2 -> vagon3 = enganchaVagon;
		case 3 -> vagon4 = enganchaVagon;
		case 4 -> vagon5 = enganchaVagon;
		default -> {
			System.out.println("El tren está completo, no se pueden enganchar más vagones.");
			return;
		}
		}
		numVagones++;
		System.out.println("El vagón se enganchó, quedan " + (5 - numVagones) + " espacios libres");
	}
}
	
	
	
	
	

