import java.util.Scanner;

public class Qc31 SquareOrRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the first side: ");
        int a = sc.nextInt();
        System.out.print("Enter the second side: ");
        int b = sc.nextInt();
        System.out.print("Enter the third side: ");
        int c = sc.nextInt();
        System.out.print("Enter the fourth side: ");
        int d = sc.nextInt();
        
        if (a == b && b == c && c == d) {
            System.out.println("The shape is a Square.");
        } else if (a == c && b == d) {
            System.out.println("The shape is a Rectangle.");
        } else {
            System.out.println("The shape is neither a Square nor a Rectangle.");
        }
    }
}
