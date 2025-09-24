//wap to shift all zeros to end of the array
public class Hi {

    public static void main(String [] args){
        int [] arr =new int [] {0,10,0,9,8,0,7};
        int n=arr.length;
        int low=0;
        int high=n-1;

        while(low<=high){
            if( arr[low]==0 && arr[high]==0){
                high--;
            }
            else if(arr[low]==0 && arr[high]!=0){
                int temp= arr[low];
                arr[low]=arr[high];
                arr[high]=temp;
                low++;
                high--;
            }
            else {
                low++;
            }

        }

        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }


    }
}


