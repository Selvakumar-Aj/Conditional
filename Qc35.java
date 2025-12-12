import java.util.Scanner;

public class Qc35 YearDigitsEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        
        int firstTwo = year / 100;
        int lastTwo = year % 100;
        
        if (firstTwo == lastTwo) {
            System.out.println("The first two digits and the last two digits of the year are equal.");
        } else {
            System.out.println("The first two digits and the last two digits of the year are not equal.");
        }
    }
}
