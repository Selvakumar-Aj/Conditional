import java.util.Scanner;

public class Qc30 ValidTriangleSides {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the first side of the triangle: ");
        int a = sc.nextInt();
        System.out.print("Enter the second side of the triangle: ");
        int b = sc.nextInt();
        System.out.print("Enter the third side of the triangle: ");
        int c = sc.nextInt();
        
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("The sides form a valid triangle.");
        } else {
            System.out.println("The sides do not form a valid triangle.");
        }
    }
}
