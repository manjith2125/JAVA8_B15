package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class TerminalOperations {
	
	
	public static void main(String[] args) {
		
		
		IntStream.range(0, 15).forEach(System.out::println); 
		System.out.println("==================");
		
		IntStream.range(15, 25).parallel().forEach(System.out::println); // Asychronos...
		System.out.println("==================");
		
		IntStream.range(25, 45).parallel().forEachOrdered(System.out::println); // ForEachOrdered helps to print them one after another...
		
		System.out.println("=====================to Array===========================");
		
		List<Integer> list1=Arrays.asList(12,13,14,15,16,17,18,19,20);
		Object[] arr1=list1.toArray();							 				// Normal Core Java Type..
		Object[] arr2=list1.stream().toArray();							 		// using Streams..
		Integer[] arr3=list1.stream().toArray(x-> new Integer[x]); 				// Using Lamda..
		Integer[] arr4=list1.stream().toArray(Integer[]::new); 					// Using Method I
	
		
		System.out.println("=================Reduce============================");
		
		int sum=list1.stream().reduce((x,y)-> x+y).get();
		System.out.println(sum);
		
		int min=list1.stream().reduce((x,y)->Integer.min(x, y)).get();
		System.out.println("min value ::"+min);
		int max=list1.stream().reduce(Integer::max).get();
		System.out.println("max value ::"+max);
		
		
		
		
		
		
		
		
	}

}
