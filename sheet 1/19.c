//wap to print the sum of all even numbers and odd numbers from 1 to n separately using for loop

#include<stdio.h>

int main(){
    int n;
    scanf("%d",&n);

    int even=0,odd=0;

    for(int i=1;i<=n;i++){
        if(i%2==0)even+=i;
        else
         odd+=i;
    }

    printf("The odd number sum is %d and the even number sum is %d ",odd,even);
    return 0;
}