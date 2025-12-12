import java.util.Scanner;

public class  Q37 MinutesToSeconds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter minutes: ");
        int minutes = input.nextInt();

        int seconds = minutes * 60;
        System.out.println(minutes + " minutes = " + seconds + " seconds");
    }
}
