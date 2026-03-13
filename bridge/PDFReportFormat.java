package com.payroll.bridge;

public class PDFReportFormat implements ReportFormat {
    @Override
    public void generate(String title, String content) {
        System.out.println("Exportando reporte a formato PDF...");
        System.out.println("ARCHIVO: " + title + ".pdf");
        System.out.println("CONTENIDO: " + content);
    }
}