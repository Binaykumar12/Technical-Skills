//wap to check whether a string is palinderome or not

import java.util.Scanner;

public class o8 {
    public static void main(String [] args){
       Scanner scn =new Scanner(System.in);
       String str= scn.nextLine();
String rev="";

for(int i=str.length()-1;i>=0;i--){
    rev=rev+str.charAt(i);
}

if(str.equals(rev))System.out.println("Palindrome");
else
 System.out.println("Not a palindrome");
 scn.close();

       
        
                                                                                        

    }
    
}
