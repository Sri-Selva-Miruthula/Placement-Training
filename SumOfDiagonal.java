///9. Sum of Diagonal Elements ([[1,2,3],[4,5,6],[7,8,9]] → Main Diagonal Sum = 15)"

import java.util.Scanner;

public class SumOfDiagonal{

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

		int sum=0;
		for(int i=0;i<rows;i++){
			for(int j=0;j<clmns;j++){
				if(i==j){
					sum+=matrix[i][j];
				}
			}
		}
	
		System.out.printf("Main diagonal sum = %d",sum);
	}
}