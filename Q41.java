import java.util.Scanner;

public class Q41 BytesToBits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter bytes: ");
        int bytes = input.nextInt();

        int bits = bytes * 8;
        System.out.println(bytes + " bytes = " + bits + " bits");
    }
}
