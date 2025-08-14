package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class FullTimeEmployee extends Employee{
    Scanner sc=new Scanner(System.in);
    int hoursWorked;
    int weeklyRate=40;
    int WeeklyGrossProfit;
    double MonthlyGrossProfit;
    protected String password;




    public FullTimeEmployee(String name, String ID) {
        super(name, ID);
    }
    static ArrayList<Employee> EmployeeList=new ArrayList<>();


    @Override
    public void signIn() {
        System.out.print("Please enter your password");
        password= sc.next();
        if(password.length()<5){
            System.out.print("Incorrect length please re-enter ");
        }
        else{
            System.out.println("Access granted");
        }
    }

    @Override
    public void employeeCredentials() {
        Employee employee=new FullTimeEmployee(name,ID);
        signIn();
        System.out.println("Welcome back: "+ name+"\t"+ID);
        System.out.println("Please enter your hours worked: ");
        hoursWorked= sc.nextInt();
        System.out.println("Enter your performance %");
        performancePercentage= sc.nextInt();
        employee.setPerformancePercentage(performancePercentage);
        employee.setHoursWorked(hoursWorked);
        EmployeeList.add(employee);
    }
    @Override
    public void calculatePay() {
        for(Employee employee:EmployeeList) {
            hoursWorked = hoursWorked * weeklyRate;
            WeeklyGrossProfit = hoursWorked;
            MonthlyGrossProfit = WeeklyGrossProfit * 4.33;
            employee.setMonthlyGrossProfit(MonthlyGrossProfit);

        }
    }
    @Override
    public void displayReport() {
        for(Employee employee:EmployeeList) {
            System.out.println("EMPLOYEE REPORT ");
            System.out.println("********************************");
            System.out.println("Name: " + name);
            System.out.println("ID: " + ID);
            System.out.println("Hours Worked: " + employee.getHoursWorked());
            System.out.println("Monthly gross profit: "+ employee.getMonthlyGrossProfit());
            System.out.println("Performance % :"+employee.getPerformancePercentage()+"%");
            BonusEligible();
        }
    }
}
