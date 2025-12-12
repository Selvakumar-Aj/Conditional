import java.util.Scanner;

public class Qc14 DivBy3And5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println((num % 3 == 0 && num % 5 == 0) ? "Divisible by both 3 and 5" : "Not divisible by both 3 and 5");
    }
}
