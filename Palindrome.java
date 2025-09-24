package Basics;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=121,t=n;
		int rev=0;
		 while(n!=0) {
			int d=n%10; //1 //2
			rev=rev*10+d ;//0*10+1 =1 //1*10+2=20
			n/=10;
		}
			if(t==rev) {
				System.out.println("it is a Palindrome :"+rev);
			}else {
				System.out.println("it is not Palindrome :"+rev);
			}

	}

}
