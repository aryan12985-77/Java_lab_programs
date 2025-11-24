import java.util.Scanner;
class Evencheck{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num;
        System.out.println("enter number:");
        num=sc.nextInt();
        if(num%2==0)
            System.out.println(num+"is even\n");
        else
            System.out.println(num+"is odd\n");
    }
}