//Q8.Java Program to print the last digit of given number N


import java.util.Scanner;
class Q8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
       int a=sc.nextInt();
       int lastDigit=a%10;
       System.out.println(lastDigit);
    }
}
