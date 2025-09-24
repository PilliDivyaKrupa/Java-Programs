package Basics;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int c=10,a=9,b=11;
		
		if(a>b && a>c) {
			System.out.println("a is largest : "+a);
		}
		else if(b>a && b>c){
			System.out.println("b is largest : "+b);
		}
		else {
			System.out.println("c is largest : "+c);
		}
	}

}
