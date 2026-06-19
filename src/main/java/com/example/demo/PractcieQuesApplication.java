package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.dsa.Dsa;
import com.example.interview.CoreJava;
import com.example.ques.Employee;
import com.example.ques.Frequency;
import com.example.ques.ReverseString;
import com.example.ques.TwoSum;
import com.example.ques.UnifiedJavaEight;

@SpringBootApplication
public class PractcieQuesApplication {

	public static void main(String[] args) {
		
	
		SpringApplication.run(PractcieQuesApplication.class, args);
		
		List<Employee> li = Arrays.asList(new Employee(0,0,"CEO", 80000, "blr" , null),
				new Employee(1,2,"sekhar", 25000, "blr" , "IT"),
				new Employee(2,4,"test2", 30000, "blr" , "IT"),
				new Employee(3,4,"test3", 32000, "chn" , "HR"),
				new Employee(4,0,"test4", 50000, "blr" , "CORPORATE"),
				new Employee(5,4,"test5", 60000, "blr" , "IT"));
		
		String revString = ReverseString.reverseString("test");
		
		System.out.println(revString);
		
		LinkedHashMap<Character, Integer> hm = Frequency.freqCheck("testingFreq");
		
		System.out.println(hm);
		
		List<Integer> lis = TwoSum.twoSumCheck(Arrays.asList(1,2,3,4,5,6), 9);
		
		System.out.println(lis);
		
		List<Employee> highEarners = UnifiedJavaEight.highEarners(li);
		
		System.out.println(highEarners);
		
		UnifiedJavaEight.itEmployeesAbove45k(li);
		
		UnifiedJavaEight.employeeNames(li);
		
		UnifiedJavaEight.salaryRise(li);
		
//		UnifiedJavaEight.salaryRaiseDir(li); modifies li directly
//		System.out.println(li);
		System.out.println("\n");
		UnifiedJavaEight.sorting(li);
		System.out.println("\n");
		UnifiedJavaEight.distinctSkipLimit(li);
		
		UnifiedJavaEight.reduceTest(li);
		
		UnifiedJavaEight.highestSalaryReduce(li);
		
		System.out.println("\n");
		
		UnifiedJavaEight.findFirstCheck(li);
		
		UnifiedJavaEight.allMatchTest(li);
		
		System.out.println("\n");
		
		UnifiedJavaEight.collectTest(li);
		
		System.out.println("\n");
		
		UnifiedJavaEight.collectorsOps(li);
		
		System.out.println("\n");
		
		UnifiedJavaEight.groupingByTest(li);
		
		System.out.println("\n");
		
		UnifiedJavaEight.mapTest(li);
		
		System.out.println("\n");
		
		UnifiedJavaEight.streamOps(li);
		
		
	// ---------------------------------------	// interview class methods//               --------------------------------------------------
		
		System.out.println("\n");
		System.out.println("\n");
		String s = "testing reverse ";
		
		CoreJava.reverseString(s);
		
		CoreJava.duplicateChars(s);
		CoreJava.firstNonRepeatedChar(s);
		
		CoreJava.groupEmpByDeptAndHighSalaryInDept(li);
		
		int[] arr = {1,2,3,3,4,1,4,45,23};
		System.out.println("\n");
		CoreJava.secondHighestNumInArray(arr);
		
		System.out.println("\n");
		int[] testArr = {1,2,-1,3,-4,5,6,-7};
		
		Dsa.maxSubArrayKadane(testArr);
		
		int k = 3;
		
		Dsa.maxSumofKconsecElements(testArr, k);
		
		System.out.println("\n");
		
		Dsa.twoSum(testArr, k);
		
	}

}
