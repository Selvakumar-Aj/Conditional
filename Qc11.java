import java.util.Scanner;

public class Qc11 FirstDigitOddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();
        int firstDigit = num / 100;
        System.out.println((firstDigit % 2 == 0) ? "Even" : "Odd");
    }
}
