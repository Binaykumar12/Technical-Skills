//wap to implement binary search in a sorted array

import java.util.Scanner;

public class o6 {

    static int binarySearch(int [] arr, int low,int high,int target){
        while(low<=high){
            int mid = low+ (high-low)/2;
            if(arr[mid]==target)
              return mid;

              else if(arr[mid]>target)
               high=mid-1;
               else
                low=mid+1;
        }
        return -1;
    }
    public static void main(String []args){
        Scanner scn =new Scanner(System.in);
        
        System.out.println("Enter the size of array : ");
        int n =scn.nextInt();

        int [] arr= new int[n];
        System.out.println("Enter the sorted array elements : ");
        for(int i =0;i<n;i++){
            arr[i]=scn.nextInt();
        }

        int low=0,high=n-1;

        System.out.println("Enter the value of target : ");
        int target =scn.nextInt();
        
        int index=binarySearch(arr,low,high,target);

        if(index==-1)System.out.println("Element not found.");
        else
        System.out.println("The element is found at index : "+ index);

        scn.close();
    }
    
}
