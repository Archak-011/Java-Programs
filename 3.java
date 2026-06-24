import java.util.Scanner;

class Employee {
    void calculateSalary() {
        System.out.println("Salary Calculation");
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(double salary) {
        monthlySalary = salary;
    }

    @Override
    void calculateSalary() {
        System.out.println("Full Time Employee Salary = " + monthlySalary);
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double ratePerHour;

    PartTimeEmployee(int hours, double rate) {
        hoursWorked = hours;
        ratePerHour = rate;
    }

    @Override
    void calculateSalary() {
        double salary = hoursWorked * ratePerHour;
        System.out.println("Part Time Employee Salary = " + salary);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Full Time Employee Monthly Salary: ");
        double fullSalary = sc.nextDouble();
        FullTimeEmployee ft = new FullTimeEmployee(fullSalary);

        System.out.print("Enter Part Time Employee Working Hours: ");
        int hours = sc.nextInt();

        System.out.print("Enter Rate Per Hour: ");
        double rate = sc.nextDouble();
        PartTimeEmployee pt = new PartTimeEmployee(hours, rate);

        ft.calculateSalary();
        pt.calculateSalary();

        sc.close();
    }
}
