package com.example.demo.controller;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.File;

@Controller
public class GraficoController {

    @GetMapping("/generargrafico")
    public String generarGrafico() {

        try {

            DefaultPieDataset<String> dataset =
                    new DefaultPieDataset<>();

            dataset.setValue("A", 20);
            dataset.setValue("B", 30);
            dataset.setValue("C", 50);

            JFreeChart chart =
                    ChartFactory.createPieChart(
                            "A + B + C = 100",
                            dataset,
                            true,
                            true,
                            false
                    );

            File carpeta = new File(
                    "src/main/resources/static/graficos"
            );

            carpeta.mkdirs();

            ChartUtils.saveChartAsPNG(
                    new File(
                            "src/main/resources/static/graficos/grafico.png"
                    ),
                    chart,
                    700,
                    500
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/reporte1";
    }
}