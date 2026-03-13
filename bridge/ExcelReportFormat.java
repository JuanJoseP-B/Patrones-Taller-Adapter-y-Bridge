package com.payroll.bridge;

public class ExcelReportFormat implements ReportFormat {
    @Override
    public void generate(String title, String content) {
        System.out.println("Exportando reporte a formato Excel...");
        System.out.println("HOJA: " + title);
        // Simulamos el formato de celdas separando por barras
        System.out.println("CELDAS: " + content.replace("\n", " | "));
    }
}