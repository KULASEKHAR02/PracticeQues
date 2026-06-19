package com.example.ques;

import java.util.Comparator;
import java.util.List;

public class JavaEight {
	
	public static List<Integer> even(List<Integer> ili){
		List<Integer> li = ili.stream()
								.filter(n -> n%2 ==0)
								.toList();
		
		return li;
		
	}
	
	private static Employee highestSalary(List<Employee> empList) {
		
		Employee emp = empList.stream()
								.max(Comparator.comparing(Employee::getSalary))
								.orElseThrow(() -> new RuntimeException("NO EMPLOYEE FOUND"));
		
		return emp;
	}
	
	

}
