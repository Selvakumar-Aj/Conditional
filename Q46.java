import java.util.Scanner;

public class Q46 SellingPrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter cost price: ");
        double costPrice = input.nextDouble();

        System.out.print("Enter profit percentage: ");
        double profit = input.nextDouble();

        double sellingPrice = costPrice + (costPrice * profit / 100);
        System.out.println("Selling Price = " + sellingPrice);
    }
}
