import java.util.Scanner;

public class Q43 TotalCakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of ingredients available: ");
        int ingredients = input.nextInt();

        System.out.print("Enter ingredients needed per cake: ");
        int perCake = input.nextInt();

        int totalCakes = ingredients / perCake;
        System.out.println("Total cakes that can be made = " + totalCakes);
    }
}
