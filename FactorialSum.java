   	q//////Sum of factorial of n numbers

import java.util.Scanner;
public class FactorialSum{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		int[] numbers=new int[n];
		String[] s = sc.nextLine().split(" ");
		for (int i = 0; i < s.length; i++) {
   		 numbers[i] = Integer.parseInt(s[i]);
		}
		int sum=0;
		for(int i=0;i<n;i++){
			int prdt=1;
			for(int j=1;j<=numbers[i];j++){
				prdt*=j;
			}
			sum+=prdt;
		}
		System.out.println(sum);
	}
}				
