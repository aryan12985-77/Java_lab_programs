//WAPP a java program to implement a shopping cart where a user can add items prices and display total bill 
import java.util.Scanner;
public class exp10 {
    double totalBill = 0.0;
    char choice;
    do{
        System.out.println("Enter the price of the item: ");
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        totalBill += price;
        System.out.println("Do you want to add more items? (y/n): ");
        choice = sc.next().charAt(0);
    }while(choice == 'y' || choice == 'Y');
    System.out.println("Total Bill: " + totalBill);
    }
