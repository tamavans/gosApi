package es.gossan.gosbilling.gosresources.facturas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Paint;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.GregorianCalendar;

import org.jCharts.axisChart.AxisChart;
import org.jCharts.chartData.AxisChartDataSet;
import org.jCharts.chartData.DataSeries;
import org.jCharts.chartData.PieChartDataSet;
import org.jCharts.encoders.PNGEncoder;
import org.jCharts.nonAxisChart.PieChart2D;
import org.jCharts.properties.AxisProperties;
import org.jCharts.properties.AxisTypeProperties;
import org.jCharts.properties.BarChartProperties;
import org.jCharts.properties.ChartProperties;
import org.jCharts.properties.LegendAreaProperties;
import org.jCharts.properties.LegendProperties;
import org.jCharts.properties.PieChart2DProperties;
import org.jCharts.properties.util.ChartFont;
import org.jCharts.properties.util.ChartStroke;
import org.jCharts.types.ChartType;

public class jchartsgos {
    String sPathFichero = "c:/tmp/feofeo.png";

    public jchartsgos() {
    }

    public String HistorialFacturacion(double[][] Valor, java.util.Date dFecha, boolean bMensual) {
        return HistorialFacturacion(Valor, dFecha, bMensual, false);
    }

    public String HistorialFacturacion(double[][] Valor, java.util.Date dFecha, boolean bMensual, String sPathFic) {
        sPathFichero = sPathFic;
        return HistorialFacturacion(Valor, dFecha, bMensual, false);
    }

    public String HistorialFacturacion(double[][] Valor, java.util.Date dFecha, boolean bMensual, boolean fNegro, String sPathFic) {
        sPathFichero = sPathFic;
        return HistorialFacturacion(Valor, dFecha, bMensual, fNegro);
    }

    public String HistorialFacturacion(double[][] Valor, java.util.Date dFecha, boolean bMensual, boolean fNegro) {
        try {

            // column keys...
            String[] Typess = new String[12];
            String[] TypessFin = new String[12];
            double[][] ValorFin = new double[1][12];

            for (int ii = 0; ii < 12; ii++) {
                ValorFin[0][ii] = 0.0;
                TypessFin[ii] = " ";
            }
            System.out.println("DDFFF");
            if (bMensual) {
                Typess[0] = "Ene";
                Typess[1] = "Feb";
                Typess[2] = "Mar";
                Typess[3] = "Abr";
                Typess[4] = "May";
                Typess[5] = "Jun";
                Typess[6] = "Jul";
                Typess[7] = "Ago";
                Typess[8] = "Sep";
                Typess[9] = "Oct";
                Typess[10] = "Nov";
                Typess[11] = "Dic";

                Calendar fCalen = new GregorianCalendar();
                fCalen.setTime(dFecha);

                int iMes = fCalen.get(Calendar.MONTH);
                System.out.println("iMes " + iMes);
                int iMes_aux = iMes;
                int j = 0;
                for (; iMes_aux < 12; iMes_aux++) {
                    TypessFin[j] = Typess[iMes_aux];
                    ValorFin[0][j] = Valor[0][iMes_aux];
                    j++;
                }

                for (iMes_aux = 0; iMes_aux < iMes; iMes_aux++) {
                    TypessFin[j] = Typess[iMes_aux];
                    ValorFin[0][j] = Valor[0][iMes_aux];
                    j++;
                }
            } else {
                for (int k = 11; k >= 0; k--) {
                    ValorFin[0][k] = Valor[0][k];
                }
            }
            DataSeries dataSeries = new DataSeries(TypessFin, null, null, null);

            Paint[] paints;
            if (fNegro) {
                paints = new Paint[] { Color.black.darker() };
            } else {
                paints = new Paint[] { Color.blue.darker() };
            }

            BarChartProperties barChartProperties = new BarChartProperties();
            barChartProperties.setWidthPercentage(0.5f);
            barChartProperties.setShowOutlinesFlag(false);
            String[] legendLabels = { "a" };

            AxisChartDataSet axisChartDataSet = new AxisChartDataSet(ValorFin, legendLabels, paints, ChartType.BAR, barChartProperties);

            ChartProperties chartProperties = new ChartProperties();

            // ---to make this plot horizontally, pass true to the AxisProperties Constructor
            // AxisProperties axisProperties= new AxisProperties( true );
            AxisProperties axisProperties = new AxisProperties();

            ChartStroke xAxisGridLines = new ChartStroke(new BasicStroke(1.0f), Color.BLACK);
            axisProperties.getXAxisProperties().setGridLineChartStroke(xAxisGridLines);
            axisProperties.getYAxisProperties().setShowGridLines(AxisTypeProperties.GRID_LINES_ONLY_WITH_LABELS);
            axisProperties.getXAxisProperties().setShowGridLines(AxisTypeProperties.GRID_LINES_NONE);

            ChartFont xScaleChartFont = new ChartFont(new Font("Georgia Negreta cursiva", Font.BOLD, 32), Color.BLACK);
            axisProperties.getXAxisProperties().setScaleChartFont(xScaleChartFont);
            axisProperties.getYAxisProperties().setScaleChartFont(xScaleChartFont);

            AxisChart axisChart;
            dataSeries.addIAxisPlotDataSet(axisChartDataSet);
            if (bMensual) {
                axisChart = new AxisChart(dataSeries, chartProperties, axisProperties, null, 1005, 390);
            } else {
                axisChart = new AxisChart(dataSeries, chartProperties, axisProperties, null, 1005, 390);
            }

            FileOutputStream fileOutputStream = new FileOutputStream(sPathFichero);
            PNGEncoder.encode(axisChart, fileOutputStream);

            return sPathFichero;
        } catch (Exception aa) {
            aa.printStackTrace();
            return null;
        }
    }

    public String PiePorLineas(double[] Valor, java.util.Date dFecha) {
        try {
            Paint[] paints = new Paint[Valor.length];
            // { Color.lightGray, Color.green, Color.blue, Color.red };

            Paint[] colores = { Color.black, Color.blue, Color.cyan, Color.darkGray, Color.gray, Color.green, Color.lightGray, Color.magenta,
                    Color.orange, Color.pink, Color.red, Color.white, Color.yellow };

            int ki = 0;
            for (int i = 0; i < Valor.length; i++) {
                paints[i] = colores[ki];
                ki++;
                if (ki == colores.length)
                    ki = 0;
            }

            PieChart2DProperties pieChart2DProperties = new PieChart2DProperties();
            String[] labels = new String[Valor.length];
            for (int i = 0; i < Valor.length; i++)
                labels[i] = "" + i;

            PieChartDataSet pieChartDataSet = new PieChartDataSet(null, Valor, labels, paints, pieChart2DProperties);

            LegendProperties legendProperties = new LegendProperties();
            legendProperties.setPlacement(LegendAreaProperties.RIGHT);
            legendProperties.setNumColumns(1);
            legendProperties.setChartPadding(50);

            PieChart2D pieChart2D = new PieChart2D(pieChartDataSet, legendProperties, new ChartProperties(), 300, 300);
            FileOutputStream fileOutputStream = new FileOutputStream("/tmp/piefeo.png");
            PNGEncoder.encode(pieChart2D, fileOutputStream);

            return "/tmp/piefeo.png";
        } catch (Exception aa) {
            aa.printStackTrace();
            return null;
        }
    }

}
