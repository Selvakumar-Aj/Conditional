import java.util.Scanner;

public class Q23 AlphabetCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (Character.isLetter(ch))
            System.out.println("Alphabet");
        else
            System.out.println("Not an Alphabet");
    }
}
