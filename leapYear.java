import java.util.Scanner;
public class leapYear{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int year;
        System.out.println("Enter number to check:");
        year=sc.nextInt();
        if(year%10==0&&year%400==0 || year%100!=0 && year%4==0){
            System.out.println(year+"is leap year");
        }else{
            System.out.println(year+"is not leap year");
        }
    }
}