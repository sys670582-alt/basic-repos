import java.util.Scanner;
public class SwapTwoNumber{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
double a ,b;
a = sc.nextDouble();
b =sc.nextDouble();
double c =0;
c =a;
a = b;
b = c;
System.out.println("value of a is:"+a);
System.out.println("value of b is"+b);
}
}