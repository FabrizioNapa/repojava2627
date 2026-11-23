package ut4POO.tiendaelecv1;

public class TelevisionTest {

    public static void main(String[] args) {
        // a. Solo con la resolución (el resto, valores por defecto)
        Television tv1 = new Television(55);

        // b. Con todos los parámetros
        Television tv2 = new Television(Marca.Samsung, "QE43", 650.0,
                "Negro", 120.0, 4, 365, 0.15, 43);
        
        Television tv3 = new Television(55);

        // 6. Mostrar la información de los dos por pantalla
        System.out.println("Televisión 1:");
        System.out.println(tv1);
        System.out.println("Televisión 2:");
        System.out.println(tv1.equals(tv2));
        System.out.println(tv1.equals(tv3));
    }
}