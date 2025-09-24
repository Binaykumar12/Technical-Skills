//wap to read and display elements of an array

import java.util.Scanner;

public class o1 {
    public static void main(String [] args){
        Scanner scn= new Scanner (System.in);
        int [] arr= new int[10];
        
        for(int i=0;i<arr.length;i++){
           arr[i]= scn.nextInt();
        }

        System.out.println("Array elements are: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

        scn.close();
    }
    
}

