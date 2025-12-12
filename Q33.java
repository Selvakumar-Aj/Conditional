import java.util.Scanner;

public class Q33 CuboidProperties {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of the cuboid: ");
        double length = input.nextDouble();

        System.out.print("Enter the width of the cuboid: ");
        double width = input.nextDouble();

        System.out.print("Enter the height of the cuboid: ");
        double height = input.nextDouble();

        double surfaceArea = 2 * (length * width + length * height + width * height);
        double volume = length * width * height;
        System.out.println("Surface Area of the cuboid = " + surfaceArea);
        System.out.println("Volume of the cuboid = " + volume);
    }
}
