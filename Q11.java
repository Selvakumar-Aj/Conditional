//Q11.Write a Java Program to print the middle digit of a 3-digit number.

import java.util.Scanner;
class Q11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
       int a=sc.nextInt();
       int first=a/10;
       int mid=first%10;
       System.out.println(mid);
    }

}
