//wap to check whether a character is vowel or consonant using if else .
import java.util.Scanner;
public class Q13 {
    public static void main(String[]args){
        Scanner scn=new Scanner(System.in);

        String z=scn.next();
        
        if((z=='a') ||( z=='e') ||(z=='i') ||(z=='o') ||(z=='u')){
        System.out.println("Vowel");

        }
        else
        {
                    System.out.println("Consonant");

        }
scn.close();

    }
}
