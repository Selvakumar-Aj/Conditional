import java.util.Scanner;

public class Q39 DistanceTravelled {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter speed (km/h): ");
        double speed = input.nextDouble();

        System.out.print("Enter time (hours): ");
        double time = input.nextDouble();

        double distance = speed * time;
        System.out.println("Distance travelled = " + distance + " km")
    }
}
