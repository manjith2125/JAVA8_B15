package Streams;

import java.util.Arrays;
import java.util.List;

public class FlatMapTest {
	
	public static void main(String[] args) {
		
		List<Integer> list1=Arrays.asList(1,2,3,4,5);
		List<Integer> list2=Arrays.asList(6,7,8,9,10);
		List<Integer> list3=Arrays.asList(11,12,13,14,15);
		
		List<List<Integer>> list=Arrays.asList(list1,list2,list3);
		
//		list.stream()
//					.forEach(System.out::println);
		
		list.stream()
					.flatMap(x-> x.stream()) // Converts list of list into single list using "FLATTERING".. 
					.forEach(System.out::println);
		
		
	}

}
