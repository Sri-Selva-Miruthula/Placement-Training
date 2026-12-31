/// Print all odd and even numbers upto n

import java.util.Scanner;
public class OddEven{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String odd="";
		String even="";
		for(int i=1;i<=n;i++){
			if(i%2==0){
				even+=i+" ";
			}
			else{
				odd+=i+" ";
			}
		}

		System.out.println("Odd: "+odd+" , Even: "+even);
	}
}