package com.example.interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.example.ques.Employee;

public class CoreJava {
	
	public static void reverseString(String s) {
		
		char[] chars = s.toCharArray();
		int left = 0;
		int right = chars.length-1;
		while(left < right) {
			char temp = chars[left];
			chars[left] = chars[right];
			chars[right] = temp;
			left++;
			right--;
		}
		
		System.out.println(new String(chars).trim());
	}
	
	public static void duplicateChars(String s) {
		
		// string doesnt have stream dir , so need to use chars for converting to char stream of ascii values
		// and then we use maptoobj for converting ascii to char
		//Map<Character , Long> k =
			List<Character> li = 	s.toLowerCase().chars()
						.mapToObj( e -> (char) e)
						.filter(e -> !Character.isWhitespace(e))
						.collect(Collectors.groupingBy(Function.identity() , Collectors.counting()))
						.entrySet()
						.stream()
						.filter( e -> e.getValue() >1)
						.map( e -> e.getKey())
						.toList();
		
		System.out.println(li);
	}
	
	public static void firstNonRepeatedChar(String s) {
		
		// Map<Character , Long> k =
			Character fc=	s.chars()
			 .mapToObj( c -> (char) c)
			 .filter( e -> !Character.isWhitespace(e))
			 .collect(Collectors.groupingBy(e -> e ,
					 						LinkedHashMap::new,
					 						Collectors.counting()))
			 .entrySet()
			 .stream()
			 .filter(e -> e.getValue()==1)
			 .map( e -> e.getKey())
			 .findFirst()
			 .orElse(null);
		
		
		System.out.println(fc);
			
	}
	
	public static void groupEmpByDeptAndHighSalaryInDept(List<Employee> li) {
		
		Map<String, Employee> hm =li.stream()
			.filter( e -> e.getDept()!= null)
			.collect(Collectors.groupingBy( e -> e.getDept(), 
					Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing( e -> e.getSalary())), Optional::get)));
			
			
		hm.forEach((dept, emp) -> System.out.println(dept + " : " + emp.getSalary()));
		
		
		
	}
	
	public static void secondHighestNumInArray(int[] arr) {
		
		int i = Arrays.stream(arr)
			  .distinct()
			  .boxed() // for int to Integer
			  .sorted(Comparator.reverseOrder())
			  .skip(1)
			  .findFirst()
			  .orElse(null);
		
		System.out.println(i);
			  
	}

}
