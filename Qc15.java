import java.util.Scanner;

public class Qc15 DivBy3Or7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println((num % 3 == 0 || num % 7 == 0) ? "Divisible by 3 or 7" : "Not divisible by 3 or 7");
    }
}
