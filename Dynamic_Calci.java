package Basics;
import java.util.*;

public class Dynamic_Calci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=3,b=4;
		Scanner sc=new Scanner(System.in);
		char ch;
		
		
		do { //post test loop
			
			System.out.println("Enter a operator");
			ch=sc.next().charAt(0);
			
			switch(ch) {
			case '+':
				System.out.println(a+b);
				break;
				
			case'-':
				System.out.println(a-b);
				break;
			case '/':
				if(b!=0) {
					System.out.println(a/b);
				}
				else {
					System.out.println("b is not valid");
				}
				break;
				
			default:
				System.out.println("Enter something isn rang (+,-,/) : ");
				break;
			}
		}while(ch!='q');

	}

}
