package com.smarttravel.chart;

import com.smarttravel.model.City;
import com.smarttravel.observer.WeatherObserver;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TemperatureBarChart implements WeatherObserver {

    private DefaultCategoryDataset dataset;
    private ChartPanel chartPanel;

    public TemperatureBarChart() {
        dataset = new DefaultCategoryDataset();

        JFreeChart chart = ChartFactory.createBarChart(
                "City Temperatures",   // Başlık
                "City",                // X ekseni
                "Temperature (°C)",    // Y ekseni
                dataset,
                PlotOrientation.VERTICAL,
                false,
                true,
                false
        );

        // Renk ayarları
        CategoryPlot plot = chart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, new Color(70, 130, 180)); // Mavi barlar

        chart.setBackgroundPaint(Color.WHITE);
        plot.setBackgroundPaint(new Color(240, 240, 240));

        chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 250));
    }

    // Observer Pattern: WeatherProvider güncelleyince bu method çağrılır
    @Override
    public void onWeatherUpdated(List<City> updatedCities) {
        // Swing thread'inde güncelle
        SwingUtilities.invokeLater(() -> {
            dataset.clear();
            for (City city : updatedCities) {
                dataset.addValue(
                        city.getCurrentTemperature(),
                        "Temperature",
                        city.getName()
                );
            }
        });
    }

    // GUI'ye eklemek için panel döndür
    public ChartPanel getChartPanel() {
        return chartPanel;
    }

    // İlk yüklemede verileri göster
    public void loadInitialData(List<City> cities) {
        onWeatherUpdated(cities);
    }
}