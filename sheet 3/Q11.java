//wap to find the second largest element in an array

public class Q11 {
    public static void main(String[]args){
        int  [] arr= {4,2,9,5,19,20};
        int max=arr[0];
        int second =arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                second=max;
                max=arr[i];
            }
            else if(arr[i]>second && arr[i]!=max)
                   second= arr[i];

        }
        System.out.println(second);
        }
}
