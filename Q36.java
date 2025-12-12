import java.util.Scanner;

public class Q36 PriceAfterDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter original price: ");
        double price = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discount = input.nextDouble();

        double finalPrice = price - (price * discount / 100);
        System.out.println("Price after discount = " + finalPrice);
    }
}
