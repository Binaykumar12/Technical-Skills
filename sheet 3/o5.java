//wap to search an element in an array using linear search

import java.util.Scanner;

public class o5
 {
    public static void main(String []args){
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int n =scn.nextInt();
        int []arr=new int[n];

        System.out.println("Enter the array elements : ");

        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
        
        System.out.println("Enter the target: ");
        int target= scn.nextInt();

        for(int i=0;i<arr.length;i++){
        if(arr[i]==target)
         System.out.println("The element is found at index  " + i);
        }

        scn.close();
    }
    
}
