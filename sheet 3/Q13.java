//wap to print transpose of a matrix

public class Q13 {
    public static void main(String []args){
        int [][]matrix= {{1,2,3},{4,5,6},{7,8,9}};

                System.out.println("The original matrix is : ");
                 for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                        System.out.print(matrix[i][j]+" ");
            }
                    System.out.println();
        }

        int [][]transpose= new int[matrix.length][matrix.length];

                System.out.println("The transpose matrix is :");
                 for(int i=0;i<transpose.length;i++){
            for(int j=0;j<transpose.length;j++){
                transpose[i][j]=matrix[j][i];
                        System.out.print(transpose[i][j]+" ");

            }
                    System.out.println();
        }



    }
}
