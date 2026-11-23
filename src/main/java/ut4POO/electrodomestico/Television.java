package ut4POO.electrodomestico;

public class Television extends Electrodomestico {

    protected static final int RESOLUCION_BASE = 43;     
    protected static final int LIMITE_PULGADAS = 50;
    protected static final double TASA_ADICIONAL = 30.0;  

    private int iResolucion; 

    // Constructor por defecto
    public Television() {
        super();
        this.iResolucion = RESOLUCION_BASE;
    }

    // Constructor con la resolución; resto de atributos heredados por defecto
    public Television(int iResolucion) {
        super();
        this.iResolucion = iResolucion;
    }

    // Constructor con todos los atributos
    public Television(String sMarca, String sModel, double dPrecioElectrodom,
                      String sColor, double dPotencia, int iHoras,
                      int iDias, double dPrecioEnergia, int iResolucion) {
        super(sMarca, sModel, dPrecioElectrodom, sColor, dPotencia, iHoras, iDias, dPrecioEnergia);
        this.iResolucion = iResolucion;
    }

    @Override
    public double consumoAnual() {
        double consumo = super.consumoAnual();
        if (iResolucion > LIMITE_PULGADAS) {
            consumo += TASA_ADICIONAL;
        }
        return consumo;
    }

    @Override
    public String toString() {
        return super.toString() + ", Resolución: " + iResolucion + " pulgadas";
    }

    public int getiResolucion() { return iResolucion; }
    public void setiResolucion(int iResolucion) { this.iResolucion = iResolucion; }
}
