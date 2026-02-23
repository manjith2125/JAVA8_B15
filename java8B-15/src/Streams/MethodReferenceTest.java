package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class MethodReferenceTest {
	
	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(12,13,6,4,5,8,10,15,16);
		list.stream()
					.filter(x-> x%2==0)
					.map(x-> x+2)
					.forEach(System.out::println);
		
		System.out.println("================Calling  Static Methods============");
		// Using Lamda...
		
		list.stream()
					.filter(x-> Reference.even(x)) // classname.methodname
					.map(x-> Reference.addition(x))
					.forEach(System.out::println);
		// Using <Method Reference> :: double coollon..
		list.stream()
					.filter(Reference::even)
					.map(Reference::addition)
					.forEach(System.out::println);
		
		
		System.out.println("============Calling Instance methods====================");
	
		Reference ref=new Reference();
		
		// Using Lamda...
		list.stream()
					.filter(x-> ref.odd(x))
					.map(x-> ref.mutliply(x))
					.forEach(System.out::println);
		System.out.println("======");
		// Using <Method Reference> :: double coollon..
		
		list.stream()
					.filter(ref::odd)
					.map(ref::mutliply)
					.forEach(System.out::println);
		
		System.out.println("===========Arbitory Method Refernce===========================");
		
List<String>list2=Arrays.asList("Manjith","Yaseen","Yesu", "Ravi","Tarun","Kiran","gopi","Rakesh","suresh","Banti","Kishore");

//Using Lamda...
	list2.stream()
				.filter(x-> x.contains("i"))
				.map(x-> x.toUpperCase()) 	 // Here toUpperCase is a instance method , to call it we need to create an object
											// but here we are not creating any object , it is managing by lamda...
				.forEach(System.out::println);
	
	// Using <Method Reference> :: double coollon...
	list2.stream()
				.filter(x-> x.contains("i"))
				.map(String::toUpperCase)  // Here toUpperCase is a instance method , to call it we need to create an object
											// but here we are not creating object , it is managing by methodRefernce...
				.forEach(System.out::println);
	
	
	System.out.println("===========NEW OBJECT TEST ===============================================");
	
	//Using Lamda...
						//Input   Output
				Function<Integer, Student> fun =t -> new Student(t);
				
				Student stu=fun.apply(101);
				System.out.println(stu);
				
		System.out.println("=======");
		
		// Using <Method Reference> :: double coollon...
		
		        //Input   Output
		Function<Integer, Student> fun1= Student :: new ;
		
		Student stu1=fun1.apply(101);
		System.out.println(stu1);
		
		
	
		
	}

}
