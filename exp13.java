//WAP to demostrate exception handling by catchinng an arhemetic exception when dividing two numbers.
import java.util.Scanner;
public class exp13{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter first number :");
            int a = sc.nextInt();
            System.out.println("Enter second number:");
            int b =sc.nextInt();
            int result = a/b;
            System.out.println("Result of division: " + result);
        }catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
}