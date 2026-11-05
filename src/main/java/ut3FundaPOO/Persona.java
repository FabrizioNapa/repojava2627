package ut3FundaPOO;

public class Persona {

	//atributos privados
	private String nombre;
	private int edad;
	private double estatura;
	


//genera el constructor
public Persona(String paramNombre, int paramEdad, double paramEstatura){
	this.nombre = paramNombre;
	this.edad = paramEdad;
	this.estatura = paramEstatura;
}

//genera getter y setter

public String getNombre() {
	return nombre;
}



public void setNombre(String nombre) {
	this.nombre = nombre;
}



public int getEdad() {
	return edad;
}



public void setEdad(int edad) {
	this.edad = edad;
}



public double getEstatura() {
	return estatura;
}



public void setEstatura(double estatura) {
	this.estatura = estatura;
}


//genera el troString()


public String toString() {
	return "Persona [nombre=" + nombre + ", edad=" + edad + ", estatura=" + estatura + "]";
}

//Metodo que dice gola mi nombre encantado de saludarte

public void saludar(){
	System.out.println("Mi nombre es "+ nombre + " encantado de saludarte");
}

//Metodo que añade un año a la persona

public void cumpleaños() {
	edad += 1;
	System.out.println("La edad de " + nombre + " es de " +edad+ " ahora");
}


//Metodo crecer


public void crecer() {
	estatura += 0.10;
	System.out.println("La estatura de " + nombre + " es de " +estatura+ " cm ahora");
}








}





