package com.example.ques;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoSum {
	
	public static List<Integer> twoSumCheck(List<Integer> li, int target){
		Map<Integer, Integer> hm = new HashMap<>();
		for(int i=0; i<li.size(); i++) {
			int complement = target - li.get(i);
			if(hm.containsKey(complement)) {
				return Arrays.asList(hm.get(complement), i);
			}
			hm.put(li.get(i), i); 
		}
		throw new IllegalArgumentException("No solution");
	}
	

}
