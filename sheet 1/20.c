//wap to print the sum of series 1+2+3+4....n using for loop

#include<stdio.h>

int main(){
    int n;
    scanf("%d",&n);
    
    int sum=0;
    
    for(int i=1;i<=n;i++){
       sum+=i;  
    }

    printf("%d",sum);
    return 0;
}