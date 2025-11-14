package p2;

public class P2_main {

	public static void main(String[] args) {
		
		int a = 3, b = 2, c = 7;
		int intResult;
		
		double x = 1.5, y = 2.3;
		double doubleResult;
		
		intResult = c - a * 3; //a
		intResult = c / b; //b
		intResult = a + b / c; //c
		
		
		doubleResult = c / b; //d
		doubleResult = c + a / b; //e
		doubleResult = x + y * b; //f
		
		//Korrektur von (d) & (e) zu
		doubleResult = (double) c / b;
		doubleResult = (double) a / b;
		
		double z = 1; 
		int xyz = (int) 1.7;
		
		System.out.println("Wert von intResult: " + intResult);
		System.out.println("Wert von doubleResult: " + doubleResult);
		System.out.println(xyz);
		
		
	}

}
