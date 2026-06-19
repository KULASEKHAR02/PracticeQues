package com.example.ques;

public class ComparableTest implements Comparable<ComparableTest> {
	
	private String name;
	private int age;

	@Override
	public int compareTo(ComparableTest o) {
		return this.age - o.age;
	}

	

}
