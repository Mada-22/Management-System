package org.example;

import java.util.ArrayList;

public class PartTimeEmployee extends Employee{
    public PartTimeEmployee(String name, String ID) {
        super(name, ID);
    }
    protected String password;
    int hoursWorked;
    int hourlyRate =20;
    int WeeklyGrossProfit;
    double MonthlyGrossProfit;

    ArrayList<Employee> EmployeeList=new ArrayList<>();




    @Override
    public void signIn() {
        System.out.print("Please enter your password");
        password= sc.next();
        if(password.length()<5){
            System.out.print("Incorrect length please re-enter :");
            password= sc.next();
        }
        else{
            System.out.println("Access granted");
        }
    }

    @Override
    public void employeeCredentials() {
        Employee partimeEmployee=new PartTimeEmployee(name,ID);
        signIn();
        System.out.println("Welcome back: "+ name+"\t"+ID);
        System.out.println("Please enter your hours worked: ");
        hoursWorked= sc.nextInt();
        System.out.println("Enter your performance %");
        performancePercentage= sc.nextInt();
        partimeEmployee.setPerformancePercentage(performancePercentage);
        partimeEmployee.setHoursWorked(hoursWorked);
        EmployeeList.add(partimeEmployee);

    }
    @Override
    public void calculatePay() {
        for(Employee partimeEmployee:EmployeeList) {
            hoursWorked = hoursWorked * hourlyRate;
            WeeklyGrossProfit = hoursWorked;
            MonthlyGrossProfit = WeeklyGrossProfit * 4.33;
            partimeEmployee.setMonthlyGrossProfit(MonthlyGrossProfit);

        }
    }

    @Override
    public void displayReport() {
        for (Employee partimeEmployee : EmployeeList) {
            System.out.println("EMPLOYEE REPORT ");
            System.out.println("********************************");
            System.out.println("Name: " + name);
            System.out.println("ID: " + ID);
            System.out.println("Hours Worked: " + partimeEmployee.getHoursWorked());
            System.out.println("Monthly gross profit: " + partimeEmployee.getMonthlyGrossProfit());
            System.out.println("Performance % :" + partimeEmployee.getPerformancePercentage()+"%");
            BonusEligible();
        }
    }
}
