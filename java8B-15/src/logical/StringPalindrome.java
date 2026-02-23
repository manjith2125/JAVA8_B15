package logical;

public class StringPalindrome {
	public static void main(String[] args) {
		String name="amma";
		String reverse ="";
		
		for(int i=name.length()-1;i>=0;i--) {
			reverse=reverse+name.charAt(i);
		}
		System.out.println(reverse);
		if(reverse.equals(name)) {
			System.out.println("its is a palindrome....");
		}else {
			System.out.println("its is not a palindrome....");
		}
		

	}
	}
	
	
