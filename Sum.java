package Basics;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=111; //1+1+1=3
		int sum=0;
		while(n!=0) {
			sum+=n%10;
			n/=10;
			}
		System.out.println("the sum is :"+sum);
		

	}

}
