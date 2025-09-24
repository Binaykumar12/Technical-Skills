//write a program to find sum of the right diagonal of an array


#include<stdio.h>

int main(){
    int n;
    scanf("%d\n",&n);

    int arr[n][n];
    int sum=0;
    
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            scanf("%d",&arr[i][j]);
        }
       
    }

    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            printf("%d\t",arr[i][j]);
        }
        printf("\n");
       
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(i+j==n-1)
             sum+=arr[i][j];
        }
    }

    printf("the diagonal sum is:%d",sum);
    return 0;
}
