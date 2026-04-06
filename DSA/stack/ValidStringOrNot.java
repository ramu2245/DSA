package com.codegnan.stack;


public class ValidStringOrNot {
	public static void main(String[] args) {
		String s = "[{()[]}()]";
		boolean isValid = true;
		for(int i=0; i<s.length();i++) {
			if(!Character.isLetterOrDigit(s.charAt(i))) {
				isValid = false;
				break;
			}

			
		}
		if(isValid) {
			System.out.println("valid String");
		}else {
			System.out.println("Not a valid String");
		}
		
		
	}

}
