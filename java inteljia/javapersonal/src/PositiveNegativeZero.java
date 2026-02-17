import java.util.Scanner;

public class PositiveNegativeZero {;
        public   static void main(String[]args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Welcome to number\n");
            int num = input.nextInt();
            if(num >0){
                System.out.println("your number is greater than zero");

            } else if (num ==0) {
                System.out.println("Your number zero");


            }else{
                System.out.println("Your number is negative");
            }
        }
    }
