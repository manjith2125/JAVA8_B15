package Streams;

import java.util.Optional;

public class OptionalTest {
	// To avoid the null check and null pointer exceptions....
	
	public static void main(String[] args) {
		
		//Optional<String> opt1=Optional.ofNullable("Java");
		Optional<String> opt1=Optional.ofNullable(null);
				System.out.println(opt1);
System.out.println("==============");

				Optional<String> opt2=Optional.ofNullable("Java");
				System.out.println(opt2);
				
	System.out.println("==============");		
	
						String s="Java";
						//String s=null;
						if(s!=null) {
							System.out.println(s.toUpperCase());
						}else {
							System.out.println("Data is getting Null");
						}
		
	System.out.println("============================");	
	
	if(opt2.isPresent()) {
		
		
	}else {
		
	}
	
	Object opt3=Optional.ofNullable("Java").orElse("Data is getting Null");
	
	System.out.println(opt3);
	
	System.out.println("============================");	
	
	Object opt4=Optional.ofNullable(null).orElseThrow(()-> new RuntimeException("Data is getting Null"));
	System.out.println(opt4);
	
	
		
	}

}
