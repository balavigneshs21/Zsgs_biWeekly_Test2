package biweekly_test2;

import java.util.Arrays;
import java.util.Scanner;

public class rearrangeSentence {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();//To be or not to be
		System.out.println(rearrangeByLength(input));
		

	}
	static String rearrangeByLength(String s) {
		int count=countSize(s);
		String arr[]=new String[count];
		arr=addTheElements(arr,s);
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].length()>arr[j].length()) {
					String temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		String output="";
		for(int i=0;i<arr.length;i++) {
			String current=arr[i];
			output+=current;
			if(i<arr.length-1) {
				output+=" ";
			}
		}
		char first=output.charAt(0);
		first=(char)(first-32);
		return first+output.substring(1);
		
	}
	static String[] addTheElements(String arr[],String s) {
		int index=0;
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==' ') {
				if(!result.equals(" ")) {
					arr[index++]=result;
					result="";
					continue;
				}
			}
			if(ch>='A'&&ch<='Z') {
				ch=(char)(ch+32);
			}
			result+=ch;
		}
		if(!result.equals(" ")) {
			arr[index++]=result;
		}
		return arr;
	}
	static int countSize(String s) {
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==' ') {
				count++;
			}
		}
		return count+1;
	}

}
