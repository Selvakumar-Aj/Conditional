import java.util.Scanner;

public class  Q45 EmployeeSalary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter basic salary: ");
        double basic = input.nextDouble();

        System.out.print("Enter HRA: ");
        double hra = input.nextDouble();

        System.out.print("Enter DA: ");
        double da = input.nextDouble();

        double salary = basic + hra + da;
        System.out.println("Total Salary = " + salary);
    }
}
