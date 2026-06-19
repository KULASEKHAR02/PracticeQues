package com.example.ques;

public class ReverseString {
	
	public static String reverseString(String s) {
		
		char[] chars = s.toCharArray();
		
		StringBuilder b = new StringBuilder();
		
		for(int i = chars.length-1; i>=0; i--) {
			b.append(chars[i]);
		}
		
		return b.toString();
	}

}
