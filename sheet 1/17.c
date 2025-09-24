//wap to check whether a number is a palindrome or not using while loop

#include<stdio.h>

int main(){
    int n;
    scanf("%d",&n);
    int temp=n;

    int rev=0,rem;
    
    while(n>0){
         rem=n%10;
        rev=rev*10 + rem ;
        n/=10;
    }

    if(temp==rev)
     printf("Plaindrome");
    else 
     printf("Not a palindrome");

    return 0;
}