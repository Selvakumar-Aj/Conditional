import java.util.Scanner;

public class Q42 DistributeCandies {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total candies: ");
        int candies = input.nextInt();

        System.out.print("Enter number of people: ");
        int people = input.nextInt();

        int candiesPerPerson = candies / people;
        int remaining = candies % people;

        System.out.println("Each person gets: " + candiesPerPerson);
        System.out.println("Remaining candies: " + remaining);
    }
}
