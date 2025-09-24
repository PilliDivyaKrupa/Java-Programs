package Basics;

public class Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1114,t=n; 
		int count=0;
		
		while(n!=0) {
			int d=n%10;
			count++ ;
			n/=10;
		}
		System.out.println("count  is : "+count);

	
	}

}
