import java.util.Scanner;

public class Qc8 LastDigitDivBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        System.out.println((lastDigit % 3 == 0) ? "Divisible by 3" : "Not divisible by 3");
    }
}
