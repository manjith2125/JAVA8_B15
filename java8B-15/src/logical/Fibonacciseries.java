package logical;

public class Fibonacciseries {  // 0,1,1,2,3,5,8,13
	public static void main(String[] args) {
		int num=8;
		int a=0; // 1 1 2 3 5 8 13 21
		int b=1; // 1 2 3 5 8 13 21 34
		int c=1; // 2 3 5 8 13 21 34 55
		
		
		for(int i=0;i<=num;i++) {
			System.out.println(a);
			a=b;  // 1 1 2 3 5 8 13 21
			b=c;   // 1 2 3 5 8 13 21 34
			c=a+b;  // 2 3 5 8 13 21 34 55
			
			
		}
		
//		In addition, this class provides several methods for converting
//		 * an {@code int} to a {@code String} and a {@code String} to an
//		 * {@code int}, as well as other constants and methods useful when
//		 * dealing with an {@code int}.
	}
	

}
