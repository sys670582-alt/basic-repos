import java.util.Scanner;
public class ArthmeticOperators{
public static void main(String []args){
Scanner ff=new Scanner(System.in);
Double x= ff.nextDouble();
Double y= ff.nextDouble();
Double add=x+y;
Double sub=x-y;
Double multipy=x*y;
Double divide=x/y;
System.out.println("Addition is:" +add);
System.out.println("Subtraction is:" + sub);
System.out.println("Multiplication is:"+multipy);
System.out.println("Division is:"+divide);
}
}