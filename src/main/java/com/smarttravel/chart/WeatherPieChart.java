package com.smarttravel.chart;

import com.smarttravel.model.City;
import com.smarttravel.model.WeatherState;
import com.smarttravel.observer.WeatherObserver;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class WeatherPieChart implements WeatherObserver {

    private DefaultPieDataset dataset;
    private ChartPanel chartPanel;

    public WeatherPieChart() {
        dataset = new DefaultPieDataset();

        JFreeChart chart = ChartFactory.createPieChart(
                "Weather Distribution", // Başlık
                dataset,
                true,   // Legend göster
                true,
                false
        );

        // Renk ayarları
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setSectionPaint("SUNNY", new Color(255, 215, 0));   // Sarı
        plot.setSectionPaint("CLOUDY", new Color(169, 169, 169)); // Gri
        plot.setSectionPaint("RAINY", new Color(70, 130, 180));   // Mavi
        plot.setSectionPaint("SNOWY", new Color(200, 230, 255));  // Açık mavi

        plot.setBackgroundPaint(Color.WHITE);
        chart.setBackgroundPaint(Color.WHITE);

        chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(400, 250));
    }

    // Observer Pattern: WeatherProvider güncelleyince bu method çağrılır
    @Override
    public void onWeatherUpdated(List<City> updatedCities) {
        SwingUtilities.invokeLater(() -> {
            // Her hava durumu için sayaç
            int sunny = 0, cloudy = 0, rainy = 0, snowy = 0;

            for (City city : updatedCities) {
                switch (city.getCurrentWeatherState()) {
                    case SUNNY  -> sunny++;
                    case CLOUDY -> cloudy++;
                    case RAINY  -> rainy++;
                    case SNOWY  -> snowy++;
                }
            }

            // Dataset güncelle
            dataset.clear();
            if (sunny > 0)  dataset.setValue("SUNNY",  sunny);
            if (cloudy > 0) dataset.setValue("CLOUDY", cloudy);
            if (rainy > 0)  dataset.setValue("RAINY",  rainy);
            if (snowy > 0)  dataset.setValue("SNOWY",  snowy);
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