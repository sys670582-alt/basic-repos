import java.util.Scanner;
public class LeapYear{
public static void main(String [] args);
scanner sc =new scanner(System.in);
int a =sc.nextInt();
if((a % 4 ==0 || a %100 =! 0) && (a % 400 ==0)){
System.out.println("A LeapYear"+a);
}
else{
System.out.println("Is not a LeapYear");
}
}
