package com.codegnan.practice;

public class SearchWord {
	public static void main(String[] args) {
		String word = "ramu";
		char target = 'r';
		for(int i = 0; i< word.length(); i++) {
			if(word.charAt(i) == target) {
				System.out.println("target '" + target + "' present in given word " + word + " at position " + i);
				return;
			}
		}
		System.out.println("target '" + target + "' not present in given word " + word);

	}

}
