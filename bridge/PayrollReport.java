package com.payroll.bridge;

// Clase abstracta que une el reporte con un formato especifico (Bridge)
public abstract class PayrollReport {
    protected ReportFormat format;

    protected PayrollReport(ReportFormat format) {
        this.format = format;
    }

    public abstract void createReport(String employeeName, double salary);
}