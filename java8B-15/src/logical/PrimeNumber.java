package logical;

public class PrimeNumber {
	
	public static void main(String[] args) {
		int num=11;
		if( num%2!=0 && num%3!=0 && num%5!=0 && num%7!=0) {
			
			System.out.println("This is prime number ...");
			
		}else {
			System.out.println("This is not prime number....");
		}
		
		
		
//		int num=15;
//		int count=0;
//		for(int i=1;i<=num;i++) {
//			
//			if(num%i==0) {
//				count++;
//			}
//		}
//		if(count==2) {
//			System.out.println("its is prime..");
//		}else {
//			System.out.println("its is not prime...");
//		}
	}

}


