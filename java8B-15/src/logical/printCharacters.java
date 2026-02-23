package logical;

public class printCharacters {
	public static void main(String[] args) {
		
		String val="Your Java Stop";
		int count=0;
		for(int i=0;i<val.length();i++) {
			System.out.println(val.charAt(i)); // charAt will read the string word by word....
		//	count++;
			char ch=val.charAt(i); // This will store each char[],
		
			if(ch=='o') { // This will search for the letter 'o' in the given string 
				System.out.println(ch);
				count++;
			}
	
		}
		System.out.println(count);
		
		// to split the words..	
		String [] words=val.split(" ");
		
		for(int i=0;i<words.length;i++){
			
		System.out.println(words[i]);
		
		}
		
		
	}

}
