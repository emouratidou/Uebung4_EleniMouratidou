package h2;

public class H2_Main {
	public static void main(String[] args) {
		
		boolean x = false;
		boolean y = false;
		boolean a = false;
		boolean b = false;
		boolean c = false;
		int input = 10;
	
		
		switch (input) {
		  case 10:
		  case 11:
			  x = true;
			  break;
		 default:
			  x = false;
		}	
		
		switch (input) {
		  case 1:
		  case 11:
			  y = true;
			  break;
		default:
			  y = false; 
		}
		
		
		boolean E1 = x ;
		boolean E2 = y ;
		boolean E3 = (x != y);
		

		a = E1 && E2 ;
		
		b = E1 || E3 ;
	
		
		if (x && y) {
			c = false;}
			
			else if (x && !y)
				c = true;
			else if (!x && y)
				c = false;
			else c = true;
		
		System.out.println("x: " +x);
		System.out.println("y: " +y);
		System.out.println("a: " +a);
		System.out.println("b: " +b);
		System.out.println("c: " +c);
		System.out.println("Input: " +input);
		
		
		}
	}