package biweekly_test2;

import java.util.Scanner;

public class shortestPalindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();//aacecaaa
		System.out.println(findShortPalindrome(s));
		

	}
	static String findShortPalindrome(String s) {
		String output="";
		int left=0,right=s.length()-1;
		while(left<=right) {
			if(isPalindrome(s.substring(left,right+1))) {
				if(right<s.length()) {
					String remaining=s.substring(right+1);
					output=takeTheElements(remaining,output);
					return output+s;
				}
			}
			right--;
		}
		return "";
			
	}
	static String takeTheElements(String rem,String output) {
		for(int i=rem.length()-1;i>=0;i--) {
			output=output+rem.charAt(i);
		}
		return output;
	}
	static boolean isPalindrome(String s) {
		String reverse="";
		for(int i=s.length()-1;i>=0;i--) {
			reverse+=s.charAt(i);
		}
		return s.equals(reverse);
		
	}

}
