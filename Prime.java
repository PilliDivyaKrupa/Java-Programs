package Basics;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=7;
		int flag=0;
		
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				flag=1;
				break;
			}
		}
		
		if(flag!=1) {
			System.out.println("Is a prime : "+n);
		}
		else {
			System.out.println("Is not a prime : "+n);
		}
	}

}
