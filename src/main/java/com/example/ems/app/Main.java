package com.example.ems.app;

import java.util.Scanner;

import com.example.ems.exception.DuplicateEmployeeException;
import com.example.ems.exception.EmployeeNotFoundException;
import com.example.ems.exception.InvalidEmployeeException;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.EmployeeService;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService(new EmployeeRepository());
        try (Scanner in = new Scanner(System.in)) {
            while (true) {
                System.out.println("1.Add 2.Find 3.Update salary 4.Remove 5.List 0.Exit");
                if (!in.hasNextLine()) break;
                String choice = in.nextLine().trim();
                if (choice.equals("0")) break;
                try {
                    switch (choice) {
                        case "1" -> {
                            int id = Integer.parseInt(ask(in, "Id"));
                            String name = ask(in, "Name");
                            String dept = ask(in, "Department");
                            double salary = Double.parseDouble(ask(in, "Salary"));
                            System.out.println("Added: " + service.add(id, name, dept, salary));
                        }
                        case "2" -> System.out.println(service.find(Integer.parseInt(ask(in, "Id"))));
                        case "3" -> {
                            int id = Integer.parseInt(ask(in, "Id"));
                            service.updateSalary(id, Double.parseDouble(ask(in, "Salary")));
                            System.out.println("Updated");
                        }
                        case "4" -> {
                            service.remove(Integer.parseInt(ask(in, "Id")));
                            System.out.println("Removed");
                        }
                        case "5" -> service.list().forEach(System.out::println);
                        default -> System.out.println("Unknown option");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number");
                } catch (EmployeeNotFoundException | DuplicateEmployeeException
                         | InvalidEmployeeException e) {
                    System.out.println("Error: " + e.getMessage());
                } finally {
                    System.out.println("---");
                }
            }
        }
    }

    private static String ask(Scanner in, String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }
}
