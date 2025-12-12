public class Q28 {
    
}
import java.util.Scanner;

public class Q28 PerimeterOfSquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side length of the square: ");
        double side = input.nextDouble();
        double perimeter = 4 * side;
        System.out.println("Perimeter of the square = " + perimeter);
    }
}
