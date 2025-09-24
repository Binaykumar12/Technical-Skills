//wap to count the number of digits in a integer using while loop

#include<stdio.h>

int main(){
    int n;
    scanf("%d",&n);
    
    int count=0;
    
   while(n-->0){
    n/=10;
    count++;
   }
   printf("%d",count);

    return 0;
}