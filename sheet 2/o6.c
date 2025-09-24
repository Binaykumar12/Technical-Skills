// Write a program to dynamically allocate memory for an integer array and calculate its  sum using malloc(). 

#include<stdio.h>
#include<stdlib.h>

int main(){

    int n,i,sum=0;
    int *arr;

    scanf("%d",&n);

     arr = (int*)malloc(n*sizeof(int));

    if(arr==NULL){
        printf("Memory not Allocated.\n");
        return 1;
    }



    for(i=0;i<n;i++){
        scanf("%d",&arr[i]);
        sum+=arr[i];
    }

   
   printf("sum is %d",sum);

   free(arr);
   return 0;
}
