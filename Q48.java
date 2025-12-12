import java.util.Scanner;

public class Q48 MangoDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total mangoes: ");
        int totalMangoes = input.nextInt();

        System.out.print("Enter price per mango: ");
        double price = input.nextDouble();

        int payableMangoes = totalMangoes - (totalMangoes / 4);
        double totalAmount = payableMangoes * price;

        System.out.println("Total amount to pay = " + totalAmount);
    }
}
