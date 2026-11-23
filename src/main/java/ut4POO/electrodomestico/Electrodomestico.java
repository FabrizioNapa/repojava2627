package ut4POO.electrodomestico;

public class Electrodomestico {

    // Valores por defecto
    protected static final String MARCA_BASE = "Bosch";
    protected static final String MODELO_BASE = "7200";
    protected static final double PRECIO_ELECTRO_BASE = 400.0;  
    protected static final String COLOR_BASE = "Gris";
    protected static final double POTENCIA_BASE = 2300.0;        
    protected static final int HORAS_BASE = 1;                  
    protected static final int DIAS_BASE = 156;                 
    protected static final double PRECIO_ENERGIA_BASE = 0.40397;

    private String sMarca;
    private String sModel;
    private double dPrecioElectrodom;
    private String sColor;

    protected double dPotencia;    
    protected int iHoras;            
    protected int iDias;             
    protected double dPrecioEnergia;

    // Constructor por defecto
    public Electrodomestico() {
        this(MARCA_BASE, MODELO_BASE, PRECIO_ELECTRO_BASE, COLOR_BASE,
             POTENCIA_BASE, HORAS_BASE, DIAS_BASE, PRECIO_ENERGIA_BASE);
    }

    // Constructor con marca, modelo y precio; el resto por defecto
    public Electrodomestico(String sMarca, String sModel, double dPrecioElectrodom) {
        this(sMarca, sModel, dPrecioElectrodom, COLOR_BASE,
             POTENCIA_BASE, HORAS_BASE, DIAS_BASE, PRECIO_ENERGIA_BASE);
    }

    // Constructor con todos los atributos
    public Electrodomestico(String sMarca, String sModel, double dPrecioElectrodom,
                            String sColor, double dPotencia, int iHoras,
                            int iDias, double dPrecioEnergia) {
        this.sMarca = sMarca;
        this.sModel = sModel;
        this.dPrecioElectrodom = dPrecioElectrodom;
        this.sColor = sColor;
        this.dPotencia = dPotencia;
        this.iHoras = iHoras;
        this.iDias = iDias;
        this.dPrecioEnergia = dPrecioEnergia;
    }

    /**
     * Coste anual de energía en euros:
     * kWh/año = (potencia W / 1000) * horas/día * días/año
     * coste   = kWh/año * precio €/kWh
     */
    public double consumoAnual() {
        double kWhAnuales = (dPotencia / 1000.0) * iHoras * iDias;
        return kWhAnuales * dPrecioEnergia;
    }

    @Override
    public String toString() {
        return "Marca: " + sMarca
                + ", Modelo: " + sModel
                + ", Precio: " + dPrecioElectrodom + " €"
                + ", Color: " + sColor
                + ", Potencia: " + dPotencia + " W"
                + ", Horas/día: " + iHoras
                + ", Días/año: " + iDias
                + ", Precio energía: " + dPrecioEnergia + " €/kWh"
                + ", Consumo anual: " + String.format("%.2f", consumoAnual()) + " €";
    }

    // Getters y setters
    public String getsMarca() { return sMarca; }
    public void setsMarca(String sMarca) { this.sMarca = sMarca; }

    public String getsModel() { return sModel; }
    public void setsModel(String sModel) { this.sModel = sModel; }

    public double getdPrecioElectrodom() { return dPrecioElectrodom; }
    public void setdPrecioElectrodom(double dPrecioElectrodom) { this.dPrecioElectrodom = dPrecioElectrodom; }

    public String getsColor() { return sColor; }
    public void setsColor(String sColor) { this.sColor = sColor; }

    public double getdPotencia() { return dPotencia; }
    public void setdPotencia(double dPotencia) { this.dPotencia = dPotencia; }

    public int getiHoras() { return iHoras; }
    public void setiHoras(int iHoras) { this.iHoras = iHoras; }

    public int getiDias() { return iDias; }
    public void setiDias(int iDias) { this.iDias = iDias; }

    public double getdPrecioEnergia() { return dPrecioEnergia; }
    public void setdPrecioEnergia(double dPrecioEnergia) { this.dPrecioEnergia = dPrecioEnergia; }
}