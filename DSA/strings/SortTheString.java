package com.codegnan.strings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortTheString {
	public static void main(String[] args) {
		
		  List <String> f = new ArrayList(); 
		  f.add("pie");
		  f.add("kiwi");
		  f.add("banana");
		  f.add("apple");
		  f.add("appla");
		  
		  for(int i =0; i<f.size(); i++) {
			  for (int j =i+1; j<f.size();j++) {
				  String s1 = f.get(i);
				  String s2 = f.get(j);
				  if(s1.length()> s2.length() || s1.length()== s2.length() && s1.compareTo(s2)>0) {
					  Collections.swap(f, i, j);
					  
				  }
			  }
		  }
		  
		  System.out.println(f);	


		  
	}

}
