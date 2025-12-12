import java.util.Scanner;

public class Qc36 SameLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the first year: ");
        int year1 = sc.nextInt();
        System.out.print("Enter the second year: ");
        int year2 = sc.nextInt();
        
        if (year1 % 10 == year2 % 10) {
            System.out.println("The two years have the same last digit.");
        } else {
            System.out.println("The two years do not have the same last digit.");
        }
    }
}
