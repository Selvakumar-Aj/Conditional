import java.util.Scanner;

public class Qc12 LastDigitOddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        System.out.println((lastDigit % 2 == 0) ? "Even" : "Odd");
    }
}
