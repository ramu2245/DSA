package com.codegnan.list;

import java.util.HashMap;
import java.util.Map;

public class HashFreq {
	public static void main(String[] args) {
		int arr[]= {1,2,3,1,1,1,2,2,3};
		Map<Integer, Integer> a = new HashMap();
		for(int num:arr) {
			a.put(num, a.getOrDefault(num, 0)+1);
		}
		
		for(Map.Entry<Integer, Integer> entry: a.entrySet()) {
			System.out.println("Number : "+ entry.getKey() + " appers : "+ entry.getValue());
		}
	}

}
