package com.payroll.ui;

import com.payroll.adapter.*;
import com.payroll.bridge.*;
import com.payroll.model.Employee;
import java.util.Scanner;

public class MainInterface {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Primero usamos el ADAPTER para cargar los datos
        ExternalEmployeeSystem oldSystem = new ExternalEmployeeSystem();
        EmployeeTarget adapter = new EmployeeAdapter(oldSystem);
        Employee employee = adapter.getEmployee();

        System.out.println("SISTEMA DE NOMINA UNIVERSITARIO");
        System.out.println("--------------------------------");
        System.out.println("Se encontro la informacion de: " + employee.getName());
        System.out.println("¿En que formato desea generar el reporte?");
        System.out.println("1. Archivo PDF");
        System.out.println("2. Archivo Excel");
        System.out.print("Opcion: ");

        int choice = input.nextInt();
        ReportFormat userFormat;

        // Elegimos el formato (esto es parte del BRIDGE)
        if (choice == 1) {
            userFormat = new PDFReportFormat();
        } else {
            userFormat = new ExcelReportFormat();
        }

        // Generamos el reporte usando el puente entre la logica y el formato
        PayrollReport finalReport = new DetailedPayrollReport(userFormat);
        finalReport.createReport(employee.getName(), employee.getGrossSalary());

        System.out.println("--------------------------------");
        System.out.println("Reporte generado exitosamente.");
    }
}