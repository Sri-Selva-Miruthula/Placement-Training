///Print digit in reverse

import java.util.Scanner;
public class Rev{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int digit=0;
		while(n>0){
			digit=n%10;
			System.out.printf("%d ",digit);
			n=n/10;
		}
	}
}