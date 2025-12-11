//Q15. Write a Java Program to calculate the average of three numbers
import java.util.Scanner;
class Q15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
       int a=sc.nextInt();
       int b=sc.nextInt();
       int c=sc.nextInt();
       int avg=(a+b+c)/3;


       
       System.out.println("Average:"+avg);
    }

}
