import java.util.Scanner;

public class Qc28 PointQuadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the x-coordinate: ");
        int x = sc.nextInt();
        System.out.print("Enter the y-coordinate: ");
        int y = sc.nextInt();
        
        if (x > 0 && y > 0) {
            System.out.println("The point lies in the 1st quadrant.");
        } else if (x < 0 && y > 0) {
            System.out.println("The point lies in the 2nd quadrant.");
        } else if (x < 0 && y < 0) {
            System.out.println("The point lies in the 3rd quadrant.");
        } else if (x > 0 && y < 0) {
            System.out.println("The point lies in the 4th quadrant.");
        } else if (x == 0 && y == 0) {
            System.out.println("The point lies at the origin.");
        } else if (x == 0) {
            System.out.println("The point lies on the y-axis.");
        } else {
            System.out.println("The point lies on the x-axis.");
        }
    }
}
