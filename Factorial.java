package Basics;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
//		int fact=1;
		
		//5*4*3*2*1
		
		//for( intai;condtio;inc/decre)
		
//		for(int i=n;i>=1;i--) {
//			fact*=i;
//		}
		
		System.out.println("The fact is  : "+divya(n));
	}
	
	public static int divya(int num) {
		if(num<=1)
			return 1;
		return num*divya(num-1);
	}

}
