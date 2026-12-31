///Matrix Multiplication

import java.util.Scanner;

public class MatrixMultiplication{

	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number of rows and columns of first matrix: ");
		int row_A=sc.nextInt();
		int clmn_A=sc.nextInt();

		System.out.println("Enter number of rows and columns of second matrix: ");
		int row_B=sc.nextInt();
		int clmn_B=sc.nextInt();

		if(row_B!=clmn_A){
			System.out.println("Multiplication is not possible for the matrices with given dimentions");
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

		int[][] prdt=new int[row_A][clmn_B];

		for(int i=0;i<row_A;i++){
			for(int j=0;j<clmn_B;j++){
				prdt[i][j]=0;
				for(int k=0;k<clmn_A;k++){
					prdt[i][j]+=matrixA[i][k]*matrixB[k][j];
				}
			}
		}

		System.out.print("[");
		for (int i = 0; i < row_A; i++) {
   			System.out.print("[");
    			for (int j = 0; j < clmn_B; j++) {
        			System.out.print(prdt[i][j]);

        			if (j < clmn_B - 1) {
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