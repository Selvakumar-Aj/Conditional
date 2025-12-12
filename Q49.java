import java.util.Scanner;

public class Q49 PenDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total pens: ");
        int totalPens = input.nextInt();

        System.out.print("Enter price per pen: ");
        double price = input.nextDouble();

        int setsOf5 = totalPens / 5;
        int remainingPens = totalPens % 5;

        int payablePens = setsOf5 * 3 + remainingPens;
        double totalAmount = payablePens * price;

        System.out.println("Total amount to pay = " + totalAmount);
    }
}
