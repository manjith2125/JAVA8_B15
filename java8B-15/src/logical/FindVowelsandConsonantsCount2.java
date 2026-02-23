package logical;

public class FindVowelsandConsonantsCount2 {
	
	public static void main(String[] args) {
		
		String name="Your One Stop Java".toLowerCase();
		
		long VowelsCount=name.chars().filter(ch->ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u').count();
		
		
		long ConsonantsCount=name.chars().filter(ch-> ch>='a'&& ch<='z').filter(ch->!(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')).count();
		
		System.out.println(VowelsCount);
		
		System.out.println(ConsonantsCount);
		
		
	}

}
