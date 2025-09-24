//wap to sort an array in ascending order using bubble sort

import java.util.Scanner;

public class Q7 {
    public static void main(String []args){
        Scanner scn =new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n =scn.nextInt();

        int [] arr= new int[n];
        System.out.println("Enter the array elements : ");
        for(int i =0;i<n;i++){
            arr[i]=scn.nextInt();
              }

       for(int i=0;i<n-1;i++){
        for(int j=0;j<n-1-i;j++){
        if(arr[j]>arr[j+1]){
            int temp=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=temp;
        }
    }
       }

       System.out.println("The sorted array is : ");
       for(int i=0;i<n;i++){
        System.out.print(arr[i]+ " ");
       }
              
scn.close();
    }
    
}