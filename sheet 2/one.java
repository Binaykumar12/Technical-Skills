//Write a program to check whether a number is positive, negative, or zero using if else
import java.util.Scanner;

public class one{
    public static void main(String [] args){
        Scanner scn=new Scanner(System.in);

        int n=scn.nextInt();

        if(n<0)System.out.println("Negative Number");
        else if(n>0)System.out.println("Positive Number");
        else
         System.out.println("Zero");
         scn.close();
    }
}