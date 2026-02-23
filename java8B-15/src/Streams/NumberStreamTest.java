package Streams;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NumberStreamTest {
	
	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(12,3,5,8,5,10,54,25,65,22,86,75,42,12,55,36,76,10,21,32,10,36);
		list.stream()
					.filter(x -> x%2==0) // To apply Any Condition...
					.map(x -> x*2)		// To apply the logic..
					.sorted()			// To Sort the objects in an order...
					.sorted(null)
					.distinct() 		// To Remove duplicate objects
					.limit(10)			// Limit the result
					.skip(0)			// To Skip the Results .. we can skip first ordered elements .. Here i skipped nothing ..
					.forEach(x -> System.out.println(x));  // To itterate the object..
		
		list.stream().forEach(x -> System.out.println(x));
		
		System.out.println("=======================collect.====================");
		
		List<Integer> oddlist=list.stream().filter(x -> x%2!=0).collect(Collectors.toList());
		System.out.println("oddlist::"+oddlist);
		System.out.println("=======================Minum.====================");
		
		int min=list.stream().mapToInt(x -> x).min().getAsInt();
		System.out.println("Min ::"+min);
		
		System.out.println("=======================Maximum.====================");
		
		int max=list.stream().mapToInt(x->x).max().getAsInt();
		System.out.println("Max ::"+max);
		
		System.out.println("=======================count.====================");
		
		long count=list.stream().count();
		System.out.println("Count :: "+count);
		
		System.out.println("=======================Sum.====================");
		
		long sum=list.stream().mapToInt(x->x).sum();
		System.out.println("Sum ::"+sum);
		
		System.out.println("=======================Match Operations====================");
		
		boolean anyMatch=list.stream().anyMatch(x -> x==2);
		System.out.println("AnyMatch::"+anyMatch);
		
		boolean allMatch=list.stream().allMatch(x -> x<100);
		System.out.println("AnyMatch::"+allMatch);
		
		boolean noneMatch=list.stream().noneMatch(x -> x==2);
		System.out.println("AnyMatch::"+noneMatch);
		
		System.out.println("=======================Find Operations====================");
		
		Optional<Integer>findAny=list.stream().findAny();
		System.out.println("FindAny::"+findAny);
		
		Optional<Integer> findfirst=list.stream().findFirst();
		System.out.println("FindFirst ::"+findfirst);
		
		
		
		
		
		
		
		
		
		
		
	}

}
