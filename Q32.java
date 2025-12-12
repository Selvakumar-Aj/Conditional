import java.util.Scanner;

public class Q32 CubeProperties {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side length of the cube: ");
        double side = input.nextDouble();
        double surfaceArea = 6 * side * side;
        double volume = side * side * side;
        double perimeter = 12 * side;
        System.out.println("Surface Area of the cube = " + surfaceArea);
        System.out.println("Volume of the cube = " + volume);
        System.out.println("Perimeter (sum of all edges) of the cube = " + perimeter);
    }
}
