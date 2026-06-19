package com.example.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Dsa {
	
	// kadane's algorithm
	// mix of positive and negative nums
	// max subarray sum
	
	public static void maxSubArrayKadane(int[] arr) {
		int currentSum = arr[0];
		int maxSum = arr[0];
		
		for(int i =1; i< arr.length; i++) {
			currentSum = Math.max(arr[i], arr[i] + currentSum);
			// we check for eahc element should we carry exisiting sum or drop that and choose curent elem as currentsum if its max 
			maxSum = Math.max(maxSum, currentSum);
		}
		
		System.out.println("maxSum is : " + maxSum);
	}
	
	// for fixed size of argument
	// --------------------------------------------------//sliding windowfixed  // ------------------------------------------------------
	public static void maxSumofKconsecElements(int[] arr , int k) {
		
		int currSum = 0;
		int maxSum = 0;
		
		for(int i =0; i<k; i++) {
			currSum = currSum + arr[i];
		}
		//calc for first k elements with loop
		maxSum = currSum;
		
		// from k calc currsum by adding curr elemnet and dropping element before the window which doesnt fit in current window
		// for that add curr elem to curr sum and subtract the element which was in k-1 index we can get that by """ currindex - k """
		for(int i =k; i<arr.length; i++) {
			currSum =  currSum + arr[i] - arr[i - k];
			maxSum = Math.max(currSum, maxSum);
		}
		
		System.out.println("max sum of consec elem is: " + maxSum);
	}
	
	
	public static void shortestSubArrWithGivenSum(int[] arr , int k) {
		// {1,2,4,5,2,1,5,6,7}
		
		int left = 0; 
		int right = 0;
		int minLength =Integer.MAX_VALUE;
		int sum =0;
		
		
		for(int i =0; i< arr.length; i++) {
			sum = sum + arr[right];
			
			while(sum >= k) {
				minLength = Math.min(minLength, right - left+1 );
				
				sum -= arr[left];
				left++;
			}
		}
		System.out.println(minLength);
	}
	
	public static void twoSum(int[] arr, int sum) {
		
		Map<Integer, Integer> hm = new HashMap<>();
		
		for(int i =0; i<arr.length; i++) {
			int compliment = sum - arr[i];
			if(hm.containsKey(compliment)) {
				  System.out.println(Arrays.toString(new int[] {hm.get(compliment) , i}));
			}
			hm.put(arr[i] , i);
			
			
		}
	}

}
