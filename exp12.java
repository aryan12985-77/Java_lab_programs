//WAP to uses a java string constructor to create a string from a charaacter array a byte array and a portion of an existing string.
public class exp12{
    public static void main(String[]args){
        char[]  ch={'J','a','v','a',' ','S','t','r','i','n','g'};
        String s1 = new String(ch);
        byte[] b={65,66,67,68,69};
        String s2 = new String(b);
        System.out.println("String from character array: " + s1);
        System.out.println("String from byte array: " + s2);
    }
}