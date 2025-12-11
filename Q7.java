//Q7.Write a Java Program to Swap of two numbers without using third variable
import java.util.Scanner;
class Q7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
       int a=sc.nextInt();
       int b=sc.nextInt();
       System.out.println("Before swapping\n"+"a:"+a+" "+"b:"+b);
       a=a+b;
       b=a-b;
       a=a-b;
       System.out.println("After swapping\n"+"a:"+a+" "+"b:"+b);


    }
}
