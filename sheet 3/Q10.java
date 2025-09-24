//wap to find duplicate elements in an array 

public class Q10 {
    public static void main(String[]args){
        int [] arr=new int [] {10,20,20,30,30,40,50,60,60,10};
        int max=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)max=arr[i];
        }

        int []frequency= new int[max+1];

        for(int i =0;i<arr.length;i++){
            frequency[arr[i]]++;
        }

        System.out.println("Duplicate elements are : ");
        for(int i=0;i<frequency.length;i++){
            if(frequency[i]>1)
             System.out.print(i+" ");
        }
    }
}
