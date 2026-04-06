package com.codegnan.strings;

public class reverseString {
	public static void main(String[] args) {
		String  s = "codegnan";
		StringBuilder st = new StringBuilder(s);
		int left =0;
		int right = s.length()-1;
		
		while(left<right) {
			char ch = s.charAt(left);
			st.setCharAt(left++, s.charAt(right));
			st.setCharAt(right--, ch);
			
		}
		System.out.println(st);
	}
}



