package ut3FundaPOO;

public class ClassCoche {

	
	private String sColor;
	private int iVelocidad;
	private double dTamanyo;
	
	//constructor para poder construit los objetos: publico
	
	public ClassCoche(String paramColorCoche, int paramVelCoche, double paramTamanyo){
		this.sColor = paramColorCoche;
		this.iVelocidad = paramVelCoche;
		this.dTamanyo = paramTamanyo;
	}
	

public String getsColor() {
	return sColor;
}





public void setsColor(String sColor) {
	this.sColor = sColor;
}





public int getiVelocidad() {
	return iVelocidad;
}





public void setiVelocidad(int iVelocidad) {
	this.iVelocidad = iVelocidad;
}





public double getdTamanyo() {
	return dTamanyo;
}





public void setdTamanyo(double dTamanyo) {
	this.dTamanyo = dTamanyo;
}



//Alt + Shift + S


@Override
public String toString() {
	return "ClassCoche [sColor=" + sColor + ", iVelocidad=" + iVelocidad + ", dTamanyo=" + dTamanyo + "]";
}

//metodos propios
public void acelerar(){
	iVelocidad +=20;
}
public void pintar(){
	sColor = "Verde";
}
public void tunear(){
	dTamanyo = 14.8;
}
}
	
	
	

