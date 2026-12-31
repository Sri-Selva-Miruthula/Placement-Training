///3. Transpose of a Matrix ([[1,2],[3,4]] → [[1,3],[2,4]])

import java.util.Scanner;

public class Transpose{

	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter number of rows and columns of the matrix: ");
		int rows=sc.nextInt();
		int clmns=sc.nextInt();

		int[][] matrix=new int[rows][clmns];
		System.out.println("Enter the elements of the matrix: ");
		
		for(int i=0;i<rows;i++){
			for(int j=0;j<clmns;j++){
				matrix[i][j]=sc.nextInt();
			}
		}

		int[][] transpose=new int[clmns][rows];
		
		for(int i=0;i<clmns;i++){
			for(int j=0;j<rows;j++){
				transpose[i][j]=matrix[j][i];
			}
		}

		System.out.print("[");
		for (int i = 0; i < clmns; i++) {
   			System.out.print("[");
    			for (int j = 0; j < rows; j++) {
        			System.out.print(transpose[i][j]);

        			if (j < rows - 1) {
            			System.out.print(",");
        			}
    			}
    			System.out.print("]");

    			if (i < clmns - 1) {
        			System.out.print(",");
    			}
		}
		System.out.print("]");
	}
}