package com.codegnan.strings;

public class AnagramCheck {
	
	
	public static void main(String[] args) {
		String s1= "listen";
		String s2 = "silent";
		if(s1.length() != s2.length()) {
			System.out.println("Not a Anagram");
		}else {
			//creating array of boxes
			int arr[] = new int[26];
			
			for(int i =0; i<s1.length();i++) {
				arr[s1.charAt(i) - 'a']++;
				arr[s2.charAt(i) - 'a']--;
			}
			for(int count:arr) {
				if(count !=0) {
					System.out.println(" not an Anagram");
					return;
				}
			}
			System.out.println("anagram");
			
			
		}
		
		
		
		
		
		
	}

}
