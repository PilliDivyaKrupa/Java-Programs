package Basics;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=1114,t=n; 
		int rev=0;
		
		while(n!=0) {
			int d=n%10; //3 //4
			rev=rev*10+d ;//0*10+3 =3 //3*10+4=34
			n/=10;
		}
		
		System.out.println("the value of n now is : "+n);
	    System.out.println("the value of n now is : "+t);
	    System.out.println("rev is  : "+rev);

	}

}
