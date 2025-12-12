import java.util.Scanner;

public class  Q31 CircumferenceOfCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();
        double circumference = 2 * Math.PI * radius;
        System.out.println("Circumference of the circle = " + circumference);
    }
}
