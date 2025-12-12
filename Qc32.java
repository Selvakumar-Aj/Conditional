import java.util.Scanner;

public class Qc32 DistanceBetweenPoints {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the x1 coordinate: ");
        int x1 = sc.nextInt();
        System.out.print("Enter the y1 coordinate: ");
        int y1 = sc.nextInt();
        System.out.print("Enter the x2 coordinate: ");
        int x2 = sc.nextInt();
        System.out.print("Enter the y2 coordinate: ");
        int y2 = sc.nextInt();
        
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("The distance between the points is: " + distance);
    }
}
