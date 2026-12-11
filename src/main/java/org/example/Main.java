package org.example;

import org.example.enums.Plan;

public class Main {
    public static void main(String[] args) {
        runApplication();
    }

    public static void runApplication() {
        Healthplan healthplan = new Healthplan(1, "A Sigorta", Plan.BASIC);
        Employee employee = new Employee(1, "John Doe", "jd@example.com", "demo", new String[2]);
        employee.addHealthPlan(0, healthplan.getName());
        Company company = new Company(1, "Workintech", 1000, new String[2]);
        company.addEmployee(0, employee.getFullName());

        System.out.println(healthplan.toString());
        System.out.println(employee.toString());
        System.out.println(company.toString());
    }
}
