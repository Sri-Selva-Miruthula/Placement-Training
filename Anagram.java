
import java.util.Scanner;
public class Anagram{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String s1=sc.nextLine();
		String s2=sc.nextLine();
		if(s1.length()!=s2.length()){
		System.out.println("Not an anagram");
		return;
		}
		for(int i=0;i<s1.length();i++){
			int c=0;
			for(int j=0;j<s1.length();j++){
				if(s1.charAt(i)==s2.charAt(j)){
					c+=1;
				}
			}
			if(c==0){
				System.out.println("Not an anagram");
				return;
			}
		}
		System.out.println("Anagram");
	}
}