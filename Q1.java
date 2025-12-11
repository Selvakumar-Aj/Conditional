//Q1.Write a Java Program to print sum of two numbers
//Q2.Write a Java Program to print difference of two numbers
//Q3.Write a Java Program to print product of two numbers
//Q4.Write a Java Program to print Quoficient of two numbers
//Q5.Write a Java Program to print remainder of two numbers


import java.util.Scanner;
class Q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
       int a=sc.nextInt();
       int b=sc.nextInt();
       System.out.println("Sum:"+(a+b));
       System.out.println("Difference:"+(a-b));
       System.out.println("Product:"+(a*b));
       System.out.println("Remainder:"+(a%b));
       System.out.println("Quotient:"+(a/b));


    }
}
