//Write a program to reverse a number and check whether it is a palindrome. 

import java.util.Scanner;

public class four {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
int temp=n;

int rev=0;

while(n>0){
    int rem=n%10;
    rev=rev*10+rem;
    n/=10;

}

if(temp==rev)System.out.println("Palindrome");
else
 System.out.println("Not a palindrome");

 scn.close();
    }

}
