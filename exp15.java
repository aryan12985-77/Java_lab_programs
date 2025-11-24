//WAP in java to compute  GST(18%)  in a given product price using a separete method calculations GST()
import java.util.Scanner;
public class exp15{
    static double GST(double price){
        return price*0.18;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the product price:");
        double price=sc.nextDouble();
        double gst=GST(price);
        System.out.println("The GST amount is: "+gst);
        System.out.println("The total price including GST is: "+(price+gst));
        sc.close();
        
    }
}