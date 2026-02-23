package logical;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SecondHighest  {
	int duplicate;
	
	public static void main(String[] args)  {
		
		List<Integer> list=Arrays.asList(1,2,3,4,2,5,6,2,7,8,4,10,12,11,21,12,10,5,6,4,8,7,9,5,3);
		// Finding secong highest in an array..
		Integer SecondHighest=list.stream().map(x->x)
					.distinct()
					.sorted(Comparator.reverseOrder())
					.skip(1)
					.findFirst().get();
		//System.out.println(SecondHighest);
					// Duplicate elements in the list... 	
	Set<Integer> duplicates=list.stream()
				.filter(x-> list.stream().filter(y-> y.equals(x)).count()>1)
				.collect(Collectors.toSet());
	System.out.println(duplicates);
	
		
	
				
		
					
			 
		
		
		
	}

}


