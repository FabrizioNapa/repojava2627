package ut4POO.animalabstract;

abstract class Animal {
	//Método abstracto
	
	public abstract void hacerSonido();
	
	//metodo concreto
	public void moverse() {
		System.out.println("El animal se está moviendo");
	}
	
	
	
}//fin de la clase Animal creo la clase perro

class Perro extends Animal{

	@Override
	public void hacerSonido() {
		System.out.println("Guau");
		
	}
	
}

class Vaca extends Animal{

	@Override
	public void hacerSonido() {
		System.out.println("Muuuuuuu");
		
	}
	
}


