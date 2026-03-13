package com.payroll.bridge;

// Esta es la base para los formatos de reporte (Implementor)
public interface ReportFormat {
    void generate(String title, String content);
}