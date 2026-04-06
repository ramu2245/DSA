package com.codegnan.list;

import java.util.HashMap;
import java.util.Map;

public class HashCharFreq {
	public static void main(String[] args) {
		String a= "success";
		Map <Character, Integer>  map= new HashMap();
		
		for(char ch :a.toCharArray()) {
			map.put(ch, map.getOrDefault(ch,0)+1);
		}
		System.out.println(map);
		
	}
	
	

}

