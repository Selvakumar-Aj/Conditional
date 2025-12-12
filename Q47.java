import java.util.Scanner;

public class Q47 CostPrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter selling price: ");
        double sellingPrice = input.nextDouble();

        System.out.print("Enter loss percentage: ");
        double loss = input.nextDouble();

        double costPrice = sellingPrice / (1 - loss / 100);
        System.out.println("Cost Price = " + costPrice);
    }
}
