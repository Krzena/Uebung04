package h3;

public class H3_main {

	public static void main(String[] args) {
		
		float celsiusFloat = 36.6f;
		float fahrenheitFloat;
		
		double celsiusDouble = 36.6;
		double fahrenheitDouble;
		
		fahrenheitFloat = celsiusFloat * 9/5 + 32;

		fahrenheitDouble = celsiusDouble * 9/5 + 32;
		
		System.out.println("fahrenheitFloat hat den Wert " + fahrenheitFloat);
		System.out.println("fahrenheitDouble hat den Wert " + fahrenheitDouble);
	}

}
