package com.payroll.adapter;

import com.payroll.model.Employee;

public class EmployeeAdapter implements EmployeeTarget {
    private ExternalEmployeeSystem externalSystem;

    public EmployeeAdapter(ExternalEmployeeSystem system) {
        this.externalSystem = system;
    }

    @Override
    public Employee getEmployee() {
        // Aqui tomamos el String del sistema viejo y lo convertimos a un objeto Employee
        String data = externalSystem.getRawData();
        String[] parts = data.split(",");

        String name = parts[0];
        double salary = Double.parseDouble(parts[1]);

        return new Employee(name, salary);
    }
}