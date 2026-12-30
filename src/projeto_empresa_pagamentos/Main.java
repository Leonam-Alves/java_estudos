package projeto_empresa_pagamentos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args0) {
        Scanner sc = new Scanner(System.in);

        List<Employee> employeeList = new ArrayList<>();

        System.out.print("Enter the number of employees: ");
        Integer numberEmployees = sc.nextInt();

        for (int i = 1; i <= numberEmployees; i++) {
            System.out.println("Employee #" + i + " data:");
            System.out.print("Outsourced (y/n)? ");
            char outsourced = sc.next().charAt(0);
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Hours: ");
            int hours = sc.nextInt();
            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();


            if (outsourced == 'n') {
                Employee employee = new Employee(name, hours, valuePerHour);
                employeeList.add(employee);
            }
            if (outsourced == 'y') {
                System.out.print("Additional charge: ");
                Double additionalCharge = sc.nextDouble();

                Employee employee = new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge);
                employeeList.add(employee);
            }
        }

        System.out.println();
        System.out.println("PAYMENTS:");
        employeeList.forEach(employee -> System.out.println(employee.getName() + " - $ " + employee.payment()));
    }
}