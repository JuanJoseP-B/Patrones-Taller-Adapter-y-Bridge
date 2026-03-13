package com.payroll.bridge;

public class DetailedPayrollReport extends PayrollReport {
    public DetailedPayrollReport(ReportFormat format) {
        super(format);
    }

    @Override
    public void createReport(String employeeName, double salary) {
        // Calculamos los descuentos de ley (8% en total)
        double tax = salary * 0.08;
        double netSalary = salary - tax;

        String content = "Detalle del Empleado: " + employeeName +
                "\nSalario Base: " + salary +
                "\nRetenciones: " + tax +
                "\nTotal a Recibir: " + netSalary;

        format.generate("Nomina_Mensual", content);
    }
}