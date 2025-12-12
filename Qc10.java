import java.util.Scanner;

public class Qc10 SumEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println((sum % 2 == 0) ? "Even" : "Odd");
    }
}
