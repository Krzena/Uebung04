package h2;

public class H2_main {

	public static void main(String[] args) {
		
		boolean x = true , y = false;
		
		boolean a = true, b = true , c = true;
		
		int input = 10;
		
	
		if (input == 10 || input == 11) {
			x = true;
			} else {
			x = false;
		}
		
		if (input == 11 || input == 1) {
			y = true;
			} else {
			y = false;	
		}
		
		boolean E1 = x;
		boolean E2 = y;
		boolean E3 = (x != y);
		
		a = (E1 && E2);
		
		b = (E1 || E3);
		
		c = !y;
		
		System.out.println("x hat den Wert " + x);
		System.out.println("y hat den Wert " + y);
		System.out.println("a hat den Wert " + a);
		System.out.println("b hat den Wert " + b);
		System.out.println("c hat den Wert " + c);
	}
}


