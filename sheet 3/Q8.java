//wap to merge two arrays in a single sorted array



public class Q8 {
        public static void main(String[] args){
          

   int []arr1 =new int []{15,40,20,80,65};
   int []arr2=new int[] {25 ,10,50,5,90};
   int n1=arr1.length,n2=arr2.length;
   int [] merged =new int[n1+n2];



   for(int i=0;i<n1;i++){
    merged[i]=arr1[i];
   }

   for(int i=0;i<n2;i++){
    merged[n1+i]=arr2[i];
   }

   System.out.println("The final merged array is :");

   for(int i=0;i<merged.length;i++){
    System.out.print(merged[i]+ " ");
   }

   for(int i=0;i<merged.length-1;i++){
    for(int j=0;j<merged.length-1-i;j++){
        if(merged[j]>merged[j+1]){
            int temp=merged[j];
            merged[j]=merged[j+1];
            merged[j+1]=temp;
        }
    }
   }

   System.out.println("The final merged sorted array is :");
   for(int i=0;i<merged.length;i++){
    System.out.print(merged[i]+ " ");
   }

    }
    
}
