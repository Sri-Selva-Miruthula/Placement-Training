///Check if two matrices are equal (→ Equal)

import java.util.Scanner;

public class IsEqual{

	public static void main(String[] args){
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows and columns of first matrix: ");
		int row_A=sc.nextInt();
		int clmn_A=sc.nextInt();

		System.out.println("Enter number of rows and columns of second matrix: ");
		int row_B=sc.nextInt();
		int clmn_B=sc.nextInt();

		if(row_A!=row_B || clmn_A!=clmn_B){
			System.out.println("Not equal");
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

		Boolean result=true;
		for(int i=0;i<row_A;i++){
			for(int j=0;j<clmn_A;j++){
				if(matrixA[i][j]!=matrixB[i][j]){
					result=false;
					break;
				}
			}
		}

		if(result){
			System.out.println("Equal");
		}
		else{
			System.out.println("Not equal");
		}
	}
}
