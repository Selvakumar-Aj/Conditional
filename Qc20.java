import java.util.Scanner;

public class Qc20 AsciiEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if ((int) ch % 2 == 0)
            System.out.println("ASCII value is Even.");
        else
            System.out.println("ASCII value is Odd.");
    }
}
