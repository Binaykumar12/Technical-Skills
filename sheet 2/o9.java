//write a program to count vowels ,consonants ,digits and special characters in a string.

import java.util.Scanner;

public class o9 {
    public static void main(String [] args){
        Scanner scn= new Scanner (System.in);
        String str= scn.nextLine();

        int v=0,c=0,d=0,s=0;

        str= str.toLowerCase();

        for(char ch:str.toCharArray()){
            if("aeiou".indexOf(ch)>=0)v++;
            else if (ch>='a' && ch<='z')c++;
            else if(ch>='0' && ch<='9')d++;
            else s++;
        }

        System.out.println("Vowels = "+ v+ " consonants = "+c +" digits = " +d +" special characters = "+s);
        scn.close();
    }
    
}
