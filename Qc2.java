import java.util.Scanner;

public class Qc2 SmallestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int smallest = (a < b) ? a : b;
        System.out.println("Smallest number: " + smallest);
    }
}
