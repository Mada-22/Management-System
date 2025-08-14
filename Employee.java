package org.example;

import java.util.Scanner;

public  abstract class Employee implements iPayable{

    Scanner sc = new Scanner(System.in);

    String name;
    String ID;
    int hoursWorked;
    int performancePercentage;
    double MonthlyGrossProfit;

    public Employee(String name, String ID) {
        this.name = name;
        this.ID = ID;
    }

    public void BonusEligible() {
        if (performancePercentage >50) {
            System.out.println(name + " You are eligible for a bonus ");
        } else {
            System.out.println(name + " unfortunately you do not meet the requirements");
        }
    }



    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    public double getMonthlyGrossProfit(){
        return MonthlyGrossProfit;
    }

    public void setMonthlyGrossProfit(double monthlyGrossProfit) {
        MonthlyGrossProfit = monthlyGrossProfit;
    }

    public int getPerformancePercentage() {
        return performancePercentage;
    }

    public void setPerformancePercentage(int performancePercentage) {
        this.performancePercentage = performancePercentage;
    }
}
