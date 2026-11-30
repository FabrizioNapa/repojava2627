package ut4POO.costesFlota;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ComparativaCostesMain {

    public static final double COSTE_KWH = 0.18;
    public static final double COSTE_GASOLINA_LITRO = 1.58;

    public static void main(String[] args) throws IOException {
        List<Vehiculo> vehiculos = List.of(
            new FurgonetaElectrica("1234KLM", 220.0, false, 24.5),
            new FurgonetaElectrica("5678MNB", 180.0, true, 28.0),
            new MotoRepartoGasolina("9012JKL", 190.0, false, 3.4),
            new MotoRepartoGasolina("3456FGH", 240.0, true, 2.9)
        );

        for (Vehiculo v : vehiculos) {
            System.out.println(v);
        }

        double[] distanciasKm = {10, 25, 50, 75, 100, 150};
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Vehiculo v : vehiculos) {
            double precioUnidad = (v instanceof FurgonetaElectrica)
                ? COSTE_KWH
                : COSTE_GASOLINA_LITRO;

            for (double km : distanciasKm) {
                double coste = v.calcularCosteRuta(km, precioUnidad);
                dataset.addValue(coste, v.getMatricula(), String.valueOf((int) km));
            }
        }

        JFreeChart grafico = ChartFactory.createLineChart(
            "Comparativa de coste por distancia de ruta",
            "Distancia (km)",
            "Coste (€)",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );

        File salida = new File("comparativa_costes.png");
        ChartUtils.saveChartAsPNG(salida, grafico, 900, 550);
        System.out.println("Gráfico generado en: " + salida.getAbsolutePath());
    }
}
