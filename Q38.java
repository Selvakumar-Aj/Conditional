import java.util.Scanner;

public class Q38 SplitBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total bill amount: ");
        double totalBill = input.nextDouble();

        double share = totalBill / 3;
        System.out.println("Each friend should pay = " + share);
    }
}
