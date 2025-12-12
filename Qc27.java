import java.util.Scanner;

public class Qc27 RightAngledTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the first side of the triangle: ");
        int a = sc.nextInt();
        System.out.print("Enter the second side of the triangle: ");
        int b = sc.nextInt();
        System.out.print("Enter the hypotenuse of the triangle: ");
        int c = sc.nextInt();
        
        if (a * a + b * b == c * c) {
            System.out.println("The triangle is right-angled.");
        } else {
            System.out.println("The triangle is not right-angled.");
        }
    }
}
