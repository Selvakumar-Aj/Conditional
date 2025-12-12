import java.util.Scanner;

public class Q50 ATMNotes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter amount to withdraw: ");
        int amount = input.nextInt();

        int hundreds = amount / 100;
        amount %= 100;

        int fifties = amount / 50;
        amount %= 50;

        int tens = amount / 10;
        amount %= 10;

        int ones = amount;

        System.out.println("100s: " + hundreds);
        System.out.println("50s: " + fifties);
        System.out.println("10s: " + tens);
        System.out.println("1s: " + ones);                                                  
}
}