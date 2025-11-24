import java.util.Scanner;
public class sumArray{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        //take array size from user
        System.out.println("Enter size of array:");
        int n=sc.nextInt();

        int[]arr=new int[n];   
        //take array element from user     
        System.out.println("Enter"+n+"Elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //calculate sum
        int  sum=0;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }
        //display result
        System.out.println("Sum of all elements="+sum);
        sc.close();
    }
}