package com.payroll.model;

public class Employee {
    // Atributos de la clase empleado
    private String name;
    private double grossSalary;

    // Constructor para inicializar el objeto
    public Employee(String name, double grossSalary) {
        this.name = name;
        this.grossSalary = grossSalary;
    }

    // Metodos para obtener los valores
    public String getName() {
        return name;
    }

    public double getGrossSalary() {
        return grossSalary;
    }
}