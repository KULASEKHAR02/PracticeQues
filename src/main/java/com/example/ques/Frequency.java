package com.example.ques;

import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;

public class Frequency {
	
	public static LinkedHashMap<Character, Integer> freqCheck(String s) {
		
		int[] freqArr = new int[26];
		LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();
		
		for(char c: s.toLowerCase().toCharArray()) {
			freqArr[c - 'a']++;
		}
		
		for(int i = 0; i<freqArr.length; i++) {
			if(freqArr[i] >0) {
				Character c = (char) (97+i); 
				hm.put(c, freqArr[i]);
			}
		}
		
		return hm;
		
	}

}
