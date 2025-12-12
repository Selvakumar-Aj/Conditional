import java.util.Scanner;

public class Qc18 DigitCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n = Math.abs(n); // handle negative values

        if (n <= 9)
            System.out.println("Single-digit number");
        else if (n <= 99)
            System.out.println("Two-digit number");
        else if (n <= 999)
            System.out.println("Three-digit number");
        else
            System.out.println("Number has more than three digits");
    }
}

}
