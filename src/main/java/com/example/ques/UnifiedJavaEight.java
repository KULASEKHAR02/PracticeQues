package com.example.ques;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UnifiedJavaEight {
	
	public static List<Employee> highEarners(List<Employee> li){
		List<Employee> highEarners = li.stream()
										.filter(e -> e.getSalary() > 30000)
										.toList();
		
		return highEarners;
	}
	
	public static void itEmployeesAbove45k(List<Employee> li) {
		li.stream()
			.filter(e -> "it".equalsIgnoreCase(e.getDept()) && e.getSalary() > 45000)
			.forEach(e -> System.out.println(e));
	}
	
	public static void employeeNames(List<Employee> li) {
		String names = li.stream()
			.map(e -> e.getName())
			.collect(Collectors.joining(", ")); 
		
		System.out.println(names);
	}
	
	public static void salaryRise(List<Employee> li) {
		li.stream()
			.map(
				e -> new Employee(
						e.getId(),
						e.getManagerId(),
						e.getName(),
						(int) (e.getSalary()* 10),
						e.getCity(),
						e.getDept()
						)
				
			)
			.forEach(System.out::println);
	}
	
	public static void salaryRaiseDir(List<Employee> li) {
		li.stream()
			.map(e -> {
				int salary = e.getSalary() + 5000;
				e.setSalary(salary);
				return e;
				
			}
			).forEach(System.out::println);
		

}
	
	
	public static void sorting(List<Employee> li) {
		
		li.stream()
			.sorted(Comparator.comparing(Employee::getCity)
					.thenComparing(Employee::getSalary)
					.reversed())
			.forEach(System.out::println);
	}
	
	public static void distinctSkipLimit(List<Employee> li) {
		li.stream()
			.map(e-> e.getCity())
			.distinct()
			.skip(1)
			.limit(1)
			.forEach(System.out::println);
		
	}
	
	public static void reduceTest(List<Employee> li) {
		int totalSalary =li.stream()
			.map(e -> e.getSalary())
			.reduce(0, (a,b) -> a+b);
		System.out.println(totalSalary);
	}
	
	public static void highestSalaryReduce(List<Employee> li) {
		Optional<Integer> salary = li.stream()
		 	.map(e -> e.getSalary())
		 	.reduce( (a,b) -> a>b ? a : b);
		
		System.out.println(salary.orElse(0));
	}
	
	public static void findFirstCheck(List<Employee> li) {
		System.out.println( li.stream()
			.filter(e -> e.getSalary() > 35000)
			.findFirst().orElse(null));
	}
	
	public static void allMatchTest(List<Employee> li) {
		System.out.println(li.stream()
							.allMatch(e -> e.getDept()!=null));
	}
	
	public static void collectTest(List<Employee> li) {
		
		List<String> deptList = li.stream()
									.filter(e-> e.getDept()!=null)
									.map(Employee::getDept)
									.collect(Collectors.toList());
		System.out.println(deptList);
		
		System.out.println(li.stream()
								.filter(e -> e.getDept()!=null)
								.map(e-> e.getDept())
								.collect(Collectors.toSet()));
		
		System.out.println(li.stream()
							.map(e-> e.getName())
							.collect(Collectors.joining(",", "[", "]"))); // delimiter, prefix , suffix
		
		LinkedHashMap<String,Integer> lhm= li.stream()
							.collect(Collectors.toMap(e -> e.getName(), //key
									e-> e.getSalary(), 					//value
									(oldValue, newValue) -> oldValue, // to fix duplicates specifiying to keep old value can be new+old or an operation
									LinkedHashMap::new));             // standard tomap gives hashmap b default to get linkedhashmap we use this
		
		System.out.println(lhm);
		
		// Collectors.toMap can be just key and value or key , value and fix for duplicates or like above specified
		
		
	}
	
	public static void collectorsOps(List<Employee> li) {
		System.out.println(li.stream()
			.collect(Collectors.summingInt(e-> e.getSalary())));
		
		System.out.println(li.stream()
							.collect(Collectors.averagingInt(Employee::getSalary)));
		
		System.out.println(li.stream()
							.count());
	}
	
	
	public static void groupingByTest(List<Employee> li) {
		
				Map<String, List<Employee>> deptgrp = li.stream()
							.filter(e -> e.getDept()!=null)
							.collect(Collectors.groupingBy(Employee::getDept));
				
				System.out.println(deptgrp);
				
				Map<String, Long> empCount = li.stream()
						.filter(e -> e.getDept()!=null)
						.collect(Collectors.groupingBy(Employee::getDept, Collectors.counting())); // second collectors.counting is downstream operation
			
			System.out.println(empCount);
			
			// if nested map then think of collectors.mapping to use isntead of going for collectingandthen
			// mapping is used for in between operations , while final value isnt calc yet
			// collectingandthen used for already collected value likes maxby minby , as  name suggests
			
			
			
			Map<String, List<String>> deptWiseNames = li.stream()
					.filter(e -> e.getDept()!=null)
					//														// downstream                    // downstream
					.collect(Collectors.groupingBy(Employee::getDept , Collectors.mapping(Employee::getName, Collectors.toList())));
													// key 									values            list for collecting values
		
		System.out.println(deptWiseNames);
		
		
		Map<String , Integer> sumOfSalariesByDept = li.stream()
													.filter(e -> e.getDept()!=null)
													.collect(Collectors.groupingBy(Employee::getDept, Collectors.summingInt(Employee::getSalary)));
		
		System.out.println(sumOfSalariesByDept);
		
		 
		Map<String, Optional<Employee>> highestPaidEmpByDept = li.stream()
																.filter(e-> e.getDept()!=null)
																.collect(Collectors.groupingBy(Employee::getDept,
																								Collectors.maxBy(Comparator.comparing(e-> e.getSalary()))));
		
		System.out.println(highestPaidEmpByDept);
		
		Map<String, Optional<String>> highestPaidEmpNameByDept = li.stream()
														.filter(e -> e.getDept()!=null)
														.collect(Collectors.groupingBy(Employee::getDept,// key
																// collectingandthen for wrapping maxby inside it so that we can get name instead of emp obj
																Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)), 
																		// after max we are mappiung emp obj to name
																		e -> e.map(Employee::getName))));
																		// to get rid of optional 
																		// e -> e.map(Employee::getname).orelse("unknown")
		
		System.out.println(highestPaidEmpNameByDept);
		
		Map<String, List<String>> multiLevelGrouping = li.stream()
																		.filter(e->e.getDept()!=null)
																		.collect(Collectors.groupingBy(Employee::getCity,
																										 Collectors.mapping(Employee::getName , Collectors.toList())));
		
		System.out.println(multiLevelGrouping);
		
		String highestPayingDept = li.stream()
									 .filter(e-> e.getDept()!=null)
									 .collect(Collectors.groupingBy(Employee::getDept, Collectors.summingInt(Employee::getSalary)))
									 .entrySet().stream()
									 .max(Map.Entry.comparingByValue())
									 .map(Map.Entry::getKey)
									 .orElse("0");
		
		System.out.println(highestPayingDept);
		
	}
	
	public static void mapTest(List<Employee> li) {
		
		Map<String, Integer> hm = li.stream()
									.filter(e-> e.getDept()!=null)
									.collect(Collectors.groupingBy(Employee:: getDept ,
											                        Collectors.summingInt(Employee::getSalary)));
		
		System.out.println(hm);
		
		for(Map.Entry<String, Integer> entry : hm.entrySet()) {
			// Map.Entry<String, Integer> provides single entry of key value pair 
			// entryset has all entries of key value pairs
			// more of like, for( int i : list li) kind of 
			// map has hm.entryset() , hm.keyset , hm.values
			System.out.println(entry);
			System.out.println(entry.getKey());
			
		/////------------------------------------------------	// values return collection<Integer>  ----------------------------------------
		/// Collection<Integer> col = hm.values();
		    Collection<Integer> val = hm.values();
			Collections.max(val); // takes "collection" as argument
		}
		
		hm.entrySet().stream()
					.filter(e -> e.getValue() > 40000)
					.forEach(System.out::println);
		
		System.out.println("\n");
		
		System.out.println(hm.getOrDefault("TEST", 0));
		System.out.println(hm.size());
		hm.putIfAbsent("TEST", 123);
		
		
		System.out.println(hm);
		
		
		// filtering with both
		 
		System.out.println(hm.entrySet()
							 .stream()
							 .filter(e-> e.getKey().length()>1 && e.getValue() > 30000)
							 .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
		
		Map<String , String> salaryToGrade = hm.entrySet()
												.stream()
												.collect(Collectors.toMap(Map.Entry::getKey, e-> {
																	int sal = e.getValue();	
																	if (sal < 35000) return "c";
																	if (sal < 112000) return "a";
																	if (sal < 55000) return "c";
																	return "a+";
																		
												}
												));
		
		System.out.println(salaryToGrade);
		// comparingbyvalue requires generics to be passed but for comparingbykey doesnt require
		
		Map<String, Integer> mapComparingByValue = hm.entrySet()
													.stream()
													.sorted(Map.Entry.<String, Integer>comparingByValue()
															
																	.thenComparing(Map.Entry.comparingByValue()))
													.skip(1)
													.limit(3)
													.collect(Collectors.toMap(
															Map.Entry::getKey, 
															Map.Entry::getValue,
															(oldval, newval) -> oldval,
															LinkedHashMap::new));
		
		System.out.println(mapComparingByValue);
		
		
		
					
				
	}
	
	
	public static void streamOps(List<Employee> li) {
		
		// list to map
		
		Map<Employee, Object> hm = li.stream()
									.filter(e -> e.getDept()!=null)
								////////	//function.identity gives the object itself whatever it takes as output its like e -> e
									.collect(Collectors.toMap(Function.identity(), e -> e.getDept()));
		
		System.out.println(hm);
		
		Map<String, List<String>> hmm = new HashMap<>();
		
		// computeifabsent -- pass key , new collection and then at end in add value
		
		hmm.computeIfAbsent("test", k -> new ArrayList<>()).add("apple");
		hmm.computeIfAbsent("test", k -> new ArrayList<>()).add("test2");
		hmm.computeIfAbsent("test2", k -> new ArrayList<>()).add("testt");
		
		System.out.println("\n");
		System.out.println(hmm);
	}
	
}
