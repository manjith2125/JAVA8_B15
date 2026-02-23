package logical;

import java.util.Arrays;
//Checking Anagram

public class Anagarm { 
	
	public static void main(String[] args) {
		 String name1="WARS";
		 String name2="RAWk";
		 if( name1.length()==name2.length()) {
			 char[] ch1=name1.toCharArray(); // converts this string into new CHAR -- ['b','e','i','n',g']
			 char[] ch2=name2.toCharArray();
			 
			 Arrays.sort(ch1);  // Sorts the specified array into ascending numerical order  ['b','e','i','n',g']
			 Arrays.sort(ch2);
			 boolean result=Arrays.equals(ch1, ch2);
			 
			 // if you dont want to use boolean to return you can use "ch1.equals(ch2)" in IF class..
			 
			 if(result) { // in boolean it will direct return the result no need to again compare while using boolean...
				 System.out.println("it is an Anagram...");
			 }else {
				 System.out.println("its not an Anagram, checked from inside if conditon ....");
			 }
			 
			 
		 }
		 
		 else {
			 
			 System.out.println("its not an Anagram, checked from MAIN  If condition ");
			 
		
		 }
		 
 
		 
	}


	
}

