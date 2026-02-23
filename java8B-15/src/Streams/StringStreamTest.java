package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StringStreamTest {
	public static void main(String[] args) {
		
		List<String> list=Arrays.asList("Manjith","Yaseen","Yesu", "Ravi","Tarun","Kiran","gopi","Rakesh","suresh","Banti","Kishore");
		list.stream()
		.filter(s -> s.length()==4)
		.map(s -> s.concat(" java"))
		.map(s-> s.toUpperCase())
		.sorted()
		.distinct()
		.limit(10)
		.skip(1)
		.forEach(s -> System.out.println(s));
		
		System.out.println("=============================================================");
		list.stream().forEach(k-> System.out.println(k));
		
		System.out.println("=============================================================");
		
		List<String> filterlist=list.stream().filter(f-> f.length()==5).collect(Collectors.toList());
		System.out.println("Filterlist based on 5 digits::::"+filterlist);
		
		//System.out.println("=============================================================");
        System.out.println("=======================count.====================");
		
		long count=list.stream().count();
		System.out.println("Count :: "+count);
       System.out.println("=======================Find Operations====================");
		
		Optional<String>findAny=list.stream().findAny();
		System.out.println("FindAny::"+findAny);
		
		Optional<String> findfirst=list.stream().findFirst();
		System.out.println("FindFirst ::"+findfirst);
		
		
		System.out.println("=======================Match Operations====================");
		
		boolean anyMatch=list.stream().anyMatch(x-> x.length()<15);
		System.out.println("anymatch :: "+anyMatch);
		
		boolean anyMatch1=list.stream().anyMatch(x-> x=="Ravi");
		System.out.println("anymatch :: "+anyMatch1);
		
		boolean allMatch=list.stream().allMatch(x-> x.length()<8);
		System.out.println("anymatch :: "+allMatch);
		
		

		
	}

}
