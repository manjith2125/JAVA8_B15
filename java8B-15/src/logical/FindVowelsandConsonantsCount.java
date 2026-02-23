package logical;

public class FindVowelsandConsonantsCount {
	
	public static void main(String[] args) {
		
		String name="Your Java Stop";
		name=name.toLowerCase();
		int vowels_count=0;
		int Consonants_count=0;
		
		for(int i=0; i<name.length();i++) {
			
			char ch=name.charAt(i);
			//System.out.println(ch);
			
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				
				
				vowels_count++;
			
				
			}
			else {
				Consonants_count++;
			}
		}
		System.out.println("vowels count ::"+vowels_count);
		System.out.println("Consonants count ::"+Consonants_count);
		
	}

}
