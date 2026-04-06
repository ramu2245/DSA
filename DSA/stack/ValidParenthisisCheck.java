package com.codegnan.stack;

import java.util.Stack;

public class ValidParenthisisCheck {
	public static boolean isValid(String s) {
		Stack<Character> st = new Stack<Character>();		
		//String to Character
		for(char ch :s.toCharArray()) {
			if(ch =='(') {
				st.push(')');
			}else if(ch =='[') {
				st.push(']');
			}else if(ch =='{') {
				st.push('}');
			}else if(st.isEmpty() || st.pop()!=ch) {
				return false;
						
			}
					
		}
		return st.isEmpty();
	}
	
	public static void main(String[] args) {
		String s ="[{()[]}()]";
		System.out.println(isValid(s));
		
		
		
	}

}
