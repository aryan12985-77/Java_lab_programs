
import java.util.Scanner;

class checkEven{
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int num;
        System.out.println("Enter number to check");
        num=Sc.nextInt();
        if(num%2==0)
            System.out.println(num+"is even");
        else
            System.out.println(num+"is odd");
    }
}

    

