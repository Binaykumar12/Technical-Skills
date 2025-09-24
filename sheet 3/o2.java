//wap to find the sum  and average of elements of an array

import java.util.Scanner;

public class o2 {
    public static void main(String [] args){
        Scanner scn= new Scanner (System.in);
        int sum=0;

        int n=scn.nextInt();
        int [] arr= new int[n];

         for(int i=0;i<arr.length;i++){
           arr[i]= scn.nextInt();
        }

            for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }

        System.out.println("Sum "+ sum + " Average "+ (sum/n));
        scn.close();

    }
    
}
