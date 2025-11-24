//WAP to find largest number
import java.util.Scanner;
public class exp5{
    public static void main(String[]args){
        Scanner sc =  new Scanner(System.in);
        int num1,num2,max;
        System.out.println("ENter first number :");
        num1=sc.nextInt();
        System.out.println("Enter 2nd  number:");
        num2=sc.nextInt();
        if(num1>num2)
            System.out.println("LArgest is "+num1);
        else
            System.out.println("Largest is"+num2);
    }
}