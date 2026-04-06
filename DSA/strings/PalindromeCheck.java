package com.codegnan.strings;

public class PalindromeCheck {
	public static void main(String[] args) {
		//String s = "A man, a plan, a canal: panama";
		String s = "Was it a car or a cat I saw?";
		//s =s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();      //here we are changing the string
		//System.out.println(s);
		int left =0;
		int right  =s.length() -1;		
		/*if(s.charAt(left) != s.charAt(right)) {
			System.out.println("not a plaindrome
			
			 
			  ");
			return;
		}
		else {
			left++;
			right--;
		}*/	
		while(left<right) {
			if(!Character.isLetterOrDigit(s.charAt(left))) { // here we are checking  it is character or symbol
				left++;	
			}
			else if(!Character.isLetterOrDigit(s.charAt(right))) {
				right--;
			}
			else {
				if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
					System.out.println("not a palindrome");
					return;
				}
				right--;
				left++;
			}
		}		
		System.out.println("Palindrome");	
	}
}
