//Print distinct element

import java.util.Scanner;
public class Unique{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int[] array=new int[n];
		int temp=0;
		for(int i=0;i<n;i++){
			array[i]=sc.nextInt();
		}
		System.out.println("Unique elements are: ");
		for(int i=0;i<n;i++){
			boolean repeat=false;
			for(int j=0;j<n;j++){
				if(i!=j&&array[i]==array[j]){
					repeat=true;
					break;
				}
			}
			if(!repeat){
				System.out.printf(" %d ",array[i]);
			}
		}
	}
}