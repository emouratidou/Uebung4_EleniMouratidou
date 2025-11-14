package h3;

public class H3_Main {
	public static void main(String[] args) {
		
		float celsiusFloat = 20f;
		float fahrenheitFloat;
		
		double celsiusDouble = 20;
		double fahrenheitDouble;
		
		fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;
		fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0;
		
		System.out.println ("float:");
		System.out.println ("Celsius:" + celsiusFloat);
		System.out.println ("Fahrenheit:" + fahrenheitFloat);
		System.out.println ("double:");
		System.out.println ("Celsius:" + celsiusDouble);
		System.out.println ("Fahrenheit:" + fahrenheitDouble);
	}
}
