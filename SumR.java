//sum of row elements

import java.util.Scanner;
public class SumR{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter number of rows");
		int rows=sc.nextInt();

		System.out.print("Enter number of columns: ");
       		int cols = sc.nextInt();

        	int[][] arr = new int[rows][cols];

        	System.out.println("Enter array elements:");

        
        	for (int i = 0; i < rows; i++) {
            		for (int j = 0; j < cols; j++) {
                		arr[i][j] = sc.nextInt();
            		}
        	}

		for(int i=0;i<rows;i++){
			int sum_r=0;
			for(int j=0;j<cols;j++){
				sum_r+=arr[i][j];
			}
			System.out.printf("Sum of row %d is %d \n",i,sum_r);
		}
	}
}

