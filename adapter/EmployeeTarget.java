package com.payroll.adapter;

import com.payroll.model.Employee;

// Esta interfaz define como queremos que trabajen los datos en nuestra App
public interface EmployeeTarget {
    Employee getEmployee();
}