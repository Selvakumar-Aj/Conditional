import java.util.Scanner;

public class Q34 SphereProperties {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of the sphere: ");
        double radius = input.nextDouble();
        double surfaceArea = 4 * Math.PI * radius * radius;
        double volume = (4.0 / 3.0) * Math.PI * radius * radius * radius;
        System.out.println("Surface Area of the sphere = " + surfaceArea);
        System.out.println("Volume of the sphere = " + volume);
    }
}
