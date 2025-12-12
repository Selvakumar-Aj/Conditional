import java.util.Scanner;

public class  Qc4 DifferenceEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int diff = Math.abs(a - b);
        System.out.println("Difference is " + ((diff % 2 == 0) ? "Even" : "Odd"));
    }
}
