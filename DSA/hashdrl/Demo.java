package com.codegnan.hashdrl;

import java.util.HashMap;

public class Demo {
	
	public int longestSeq(int nums[]) {
		int longestse =0;
		HashMap<Integer, Boolean> map = new HashMap<>();
		for(int num : nums) {
			map.put(num, Boolean.FALSE);
			
		}
		for(int num:nums) {
			int currentLength =1;
			int nextNum = num +1;
			while(map.containsKey(nextNum)&& map.get(nextNum)==false) {
				currentLength++;
				map.put(nextNum, Boolean.TRUE);
				nextNum++;
			}
			int prevNum = num-1;
			while(map.containsKey(prevNum) && !map.get(prevNum)) {
				currentLength++;
				map.put(prevNum, Boolean.TRUE);
				prevNum--;
			}
			longestse =Math.max(longestse, currentLength);
		}
		return longestse;
	}
	public static void main(String args[]) {
		Demo d = new Demo();
		int nums[] = {-1,0,1,2,3,7,100,101,3,1,4};
		int result =d.longestSeq(nums);
		System.out.println(result);
	}
	
}
