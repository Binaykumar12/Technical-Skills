#include<stdio.h>

int main(){
    for(int i =1;i<=100;i++){
        if(i%5==0)continue;
        else 
         printf("%d\t",i);
    }
    return 0;
}