///Sum of two matrices (A=[[1,2],[3,4]], B=[[5,6],[7,8]] →[[6,8],[10,12]]) | 

import java.util.Scanner;

public class SumOfMatrix{

	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.println("Enter number of rows and columns of first matrix: ");
		int row_A=sc.nextInt();
		int clmn_A=sc.nextInt();

		System.out.println("Enter number of rows and columns of second matrix: ");
		int row_B=sc.nextInt();
		int clmn_B=sc.nextInt();

		if(row_A!=row_B || clmn_A!=clmn_B){
			System.out.println("Addition is not possible for the matrices with given dimentions");
			return;
		}

		int[][] matrixA=new int[row_A][clmn_A];
		int[][] matrixB=new int[row_B][clmn_B];

		System.out.println("Enter elements of first matrix: ");

		for(int i=0;i<row_A;i++){
			for(int j=0;j<clmn_A;j++){
				matrixA[i][j]=sc.nextInt();
			}
		}

		System.out.println("Enter elements of second matrix: ");

		for(int i=0;i<row_B;i++){
			for(int j=0;j<clmn_B;j++){
				matrixB[i][j]=sc.nextInt();
			}
		}

		int[][] sum=new int[row_A][clmn_A];

		for(int i=0;i<row_A;i++){
			for(int j=0;j<clmn_A;j++){
				sum[i][j]=matrixA[i][j]+matrixB[i][j];
			}
		}
		
		System.out.print("[");
		for (int i = 0; i < row_A; i++) {
   			System.out.print("[");
    			for (int j = 0; j < clmn_A; j++) {
        			System.out.print(sum[i][j]);

        			if (j < clmn_A - 1) {
            			System.out.print(",");
        			}
    			}
    			System.out.print("]");

    			if (i < row_A - 1) {
        			System.out.print(",");
    			}
		}
		System.out.print("]");
				
	}
}
