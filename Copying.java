//Copy one array to another array

import java.util.Scanner;
public class Copying{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int[] array=new int[n];
		int[] array2=new int[n];
		for(int i=0;i<n;i++){
			array[i]=sc.nextInt();
		}
		System.out.println("Copied array:");
		for(int i=0;i<n;i++){
			array2[i]=array[i];
			System.out.printf(" %d ",array2[i]);
		}
	}
}