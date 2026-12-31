//Sorting an array
import java.util.Scanner;
public class Sorting{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int[] array=new int[n];
		int temp=0;
		for(int i=0;i<n;i++){
			array[i]=sc.nextInt();
		}
		for(int i=0;i<n-1;i++){
			for(int j=i+1;j<n;j++){
				if(array[i]>array[j]){
					temp=array[i];
					array[i]=array[j];
					array[j]=temp;
				}
			}
		}
		System.out.println("Sorted Array: ");
		for(int i=0;i<n;i++){
			System.out.println(array[i]);
		}
	}
}