import java.util.Scanner;

public class Q40 KilometersToMeters {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        double meters = km * 1000;
        System.out.println(km + " km = " + meters + " meters");
    }
}
