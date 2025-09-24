//wap to find the largest number in the upper triangle of 2d matrix


#include<stdio.h>

int main(){
    int n;
    scanf("%d\n",&n);

    

    int arr[n][n];
    int max=arr[0][0];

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
            if(i+j<n){
                if(arr[i][j]>max)
                  max=arr[i][j];
            }
             
        }
    }

    printf("the max number is:%d",max);
    return 0;
}