package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc=new Scanner(System.in);

        int option;
        String name="";
        String ID;
        System.out.print("Welcome to the employee management system\n");
        System.out.print("************************************************\n");
        System.out.print("""
                (1)Full Time Employee
                (2)Part Time Employee
                """);
        System.out.print("Please select a number: ");
        option= sc.nextInt();
        while (option==1||option==2||option==3) {
            if (option == 1) {
                System.out.println("Please enter your name: ");
                name = sc.next();
                System.out.println("Please enter your ID:");
                ID = sc.next();
                Employee FE = new FullTimeEmployee(name, ID);
                FE.employeeCredentials();
                FE.calculatePay();
                FE.displayReport();
                System.out.print("************************************************\n");
                System.out.print("""
                (1)Full Time Employee
                (2)Part Time Employee
                """);
                System.out.print("Please select a number: ");
                option= sc.nextInt();

            } else if (option == 2) {
                System.out.println("Please enter your name: ");
                name = sc.next();
                System.out.println("Please enter your ID:");
                ID = sc.next();
                Employee PE = new PartTimeEmployee(name, ID);
                PE.employeeCredentials();
                PE.calculatePay();
                PE.displayReport();
                System.out.print("************************************************\n");
                System.out.print("""
                (1)Full Time Employee
                (2)Part Time Employee
                """);
                System.out.print("Please select a number: ");
                option= sc.nextInt();
            } else {
                System.out.println("Goodbye"+name+"have a good day further");
                return;
            }
        }

        sc.close();



    }
}