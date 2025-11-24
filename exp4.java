import java.util.Scanner;
class Exp4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double num1,num2,result;
        System.out.println("Enter first:");
        num1= sc.nextDouble();
        System.out.println("Enter second:");
        num2=sc.nextDouble();
        result=num1+num2;
        System.out.println("sun:"+result);
    }
}