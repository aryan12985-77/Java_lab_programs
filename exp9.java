//WAP in java that calculates income tax based on the following slabs:
//5%,10%,20% using conditional conditions.
import java.util.Scanner;

public class exp9 {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);

System.out.print("Enter your income: ");
double income = sc.nextDouble();
double tax = 0;
if (income <=250000){
    tax=0;
}else if(income <=500000){
    tax = income*0.05;
}else if(income <=1000000){
    tax=income*0.10;
} else {
    tax = income * 0.20;
}
System.out.println("Your income tax is: " + tax);
sc.close();
    }
}