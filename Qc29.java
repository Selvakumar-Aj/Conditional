import java.util.Scanner;

public class Qc29 ValidTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the first angle of the triangle: ");
        int angle1 = sc.nextInt();
        System.out.print("Enter the second angle of the triangle: ");
        int angle2 = sc.nextInt();
        System.out.print("Enter the third angle of the triangle: ");
        int angle3 = sc.nextInt();
        
        if (angle1 + angle2 + angle3 == 180) {
            System.out.println("The angles form a valid triangle.");
        } else {
            System.out.println("The angles do not form a valid triangle.");
        }
    }
}
