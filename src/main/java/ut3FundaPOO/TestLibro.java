package ut3FundaPOO;

public class TestLibro {

	public static void main(String[] args) {
		Libro libro1 = new Libro("Profe no puedo mas", "Mi cordura", 20);
		//Verificamos que los getters funcionen
		System.out.println("Autor: " + libro1.getAutor());
		System.out.println("Título: " + libro1.getTitulo());
		System.out.println("Páginas totales: " + libro1.getPaginasTotales());
		System.out.println("Páginas leídas al inicio: " + libro1.getPaginasLeidas());
		//Ahora que nos muestre todo de una
		System.out.println(libro1.mostrarInformacion());
		//Que lea 10 páginas y me diga si lo he terminado
		libro1.leer(10); 
		System.out.println("Páginas leídas tras leer: " + libro1.getPaginasLeidas());
		System.out.println("¿Está terminado?: " + libro1.estaTerminado());
		//Que me lea 20 páginas y me diga si lo he terminado 2
		libro1.leer(20); 
		System.out.println("Páginas leídas tras leer: " + libro1.getPaginasLeidas());
		System.out.println("¿Está terminado ahora?: " + libro1.estaTerminado());
	}
}