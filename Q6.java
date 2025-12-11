//Q6.Write a Java Program to Swap two numbers using third variable

import java.util.Scanner;
class Q6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
       int a=sc.nextInt();
       int b=sc.nextInt();
       System.out.println("Before swapping\n"+"a:"+a+" "+"b:"+b);
       int c=a;
       a=b;
       b=c;
       System.out.println("After swapping\n"+"a:"+a+" "+"b:"+b);


    }
}
