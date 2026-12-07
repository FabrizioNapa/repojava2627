package ut4POO.climatizacion;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ComparativaClimatizacionMain {

    public static final double COSTE_KWH = 0.17;
    public static final double COSTE_GAS_M3 = 1.12;

    public static void main(String[] args) throws IOException {
        // codigo, potenciaKw, enFuncionamiento, consumo, (cop)
        List<Climatizador> equipos = List.of(
            new BombaCalor("BC-001", 3.5, true, 2.4, 3.0),
            new BombaCalor("BC-002", 5.0, false, 3.2, 3.8),
            new CalefactorGas("CG-001", 9.0, true, 0.35),
            new CalefactorGas("CG-002", 12.0, false, 0.48)
        );

        for (Climatizador c : equipos) {
            System.out.println(c);
        }

        double[] horasUso = {1, 2, 4, 6, 8, 12};
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Climatizador c : equipos) {
            double precioUnidad = (c instanceof BombaCalor)
                ? COSTE_KWH
                : COSTE_GAS_M3;

            for (double h : horasUso) {
                double coste = c.calcularCosteUso(h, precioUnidad);
                dataset.addValue(coste, c.getCodigo(), (int) h + " h");
            }
        }

        JFreeChart grafico = ChartFactory.createBarChart(
            "Comparativa de coste por horas de uso",
            "Horas de uso",
            "Coste (€)",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );

        File salida = new File("comparativa_climatizacion.png");
        ChartUtils.saveChartAsPNG(salida, grafico, 900, 550);

        System.out.println("Gráfico generado en: " + salida.getAbsolutePath());
    }
}