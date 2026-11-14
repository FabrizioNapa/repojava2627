package ut3FundaPOO.Liga;

public class Liga {

	private EquipoFutbol equipo1;
	private EquipoFutbol equipo2;
	private EquipoFutbol equipo3;
	private EquipoFutbol equipo4;
	
	public Liga(EquipoFutbol equipo1, EquipoFutbol equipo2, EquipoFutbol equipo3, EquipoFutbol equipo4) {
		this.equipo1 = equipo1;
		this.equipo2 = equipo2;
		this.equipo3 = equipo3;
		this.equipo4 = equipo4;
	}
	

	public EquipoFutbol getEquipo1() {
		return equipo1;
	}



	public void setEquipo1(EquipoFutbol equipo1) {
		this.equipo1 = equipo1;
	}



	public EquipoFutbol getEquipo2() {
		return equipo2;
	}



	public void setEquipo2(EquipoFutbol equipo2) {
		this.equipo2 = equipo2;
	}



	public EquipoFutbol getEquipo3() {
		return equipo3;
	}



	public void setEquipo3(EquipoFutbol equipo3) {
		this.equipo3 = equipo3;
	}



	public EquipoFutbol getEquipo4() {
		return equipo4;
	}



	public void setEquipo4(EquipoFutbol equipo4) {
		this.equipo4 = equipo4;
	}



	@Override
	public String toString() {
		return "Liga [equipo1=" + equipo1 + ", equipo2=" + equipo2 + ", equipo3=" + equipo3 + ", equipo4=" + equipo4
				+ "]";
	}
	
	
	//metodos
	
	public void listarPuntos() {
	    System.out.println("Puntos por equipo:");
	    System.out.println(equipo1.getNombreEquipo() + ": " + equipo1.getPuntos()+ " puntos");
	    System.out.println(equipo2.getNombreEquipo() + ": " + equipo2.getPuntos()+ " puntos");
	    System.out.println(equipo3.getNombreEquipo() + ": " + equipo3.getPuntos()+ " puntos");
	    System.out.println(equipo4.getNombreEquipo() + ": " + equipo4.getPuntos()+ " puntos");
	}
	
	public void simularPartido(EquipoFutbol equipoA, EquipoFutbol equipoB) {
		//Los guardo en variables para hacer el proceso sencillo
	    Delantero izqA = equipoA.getExtremoIzq();
	    Delantero dchaA = equipoA.getExtremoDcha();
	    Delantero centroA = equipoA.getDelanteroCentro();
	    //para sumar los goles del equipo A
	    int golesA = izqA.getGolesAnotados()+dchaA.getGolesAnotados()+centroA.getGolesAnotados();
	    //lo mismo con el equipo b
	    Delantero izqB = equipoB.getExtremoIzq();
	    Delantero dchaB = equipoB.getExtremoDcha();
	    Delantero centroB = equipoB.getDelanteroCentro();

	    int golesB = izqB.getGolesAnotados()+dchaB.getGolesAnotados()+centroB.getGolesAnotados();
		//Vemos quien gana el partido
	    if (golesA > golesB) {
	        equipoA.setPuntos(equipoA.getPuntos() + 3);
	        System.out.println("Gana " + equipoA.getNombreEquipo());
	    } else if (golesB > golesA) {
	        equipoB.setPuntos(equipoB.getPuntos() + 3);
	        System.out.println("Gana " + equipoB.getNombreEquipo());
	    } else {
	        equipoA.setPuntos(equipoA.getPuntos() + 1);
	        equipoB.setPuntos(equipoB.getPuntos() + 1);
	        System.out.println("Empate");
	    }
	}
	
	
}
