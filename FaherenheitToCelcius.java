import java.util.Scanner;
public class FaherenheitToCelcius {
    public static void main(String[]args){
        Scanner input =  new Scanner(System.in);
        System.out.println("Enter your temp in f:");
        float fah = input.nextFloat();
        float cel = (fah -32)*5/9;
        System.out.println("the temperature is"+cel);

    }

}
