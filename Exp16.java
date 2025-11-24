//WAP to simulate a shopping cart item usnng an ArrayList and print all added   iytems

import java.util.*;
import java.util.Scanner;

public class Exp16{
    public static void main(String []args){
        ArrayList<String>cart=new ArrayList<>();

        cart.add("Milk");
        cart.add("bread");
        cart.add("Eggs");
        cart.add("Butter");

                System.out.println("Shooping cart items:");
        for(String item: cart){
            System.out.println("_"+ item);
        }
    }
}