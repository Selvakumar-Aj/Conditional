import java.util.Scanner;

public class Q30 PerimeterOfTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side a: ");
        double a = input.nextDouble();

        System.out.print("Enter side b: ");
        double b = input.nextDouble();

        System.out.print("Enter side c: ");
        double c = input.nextDouble();
        double perimeter = a + b + c;
        System.out.println("Perimeter of the triangle = " + perimeter);
    }
}
