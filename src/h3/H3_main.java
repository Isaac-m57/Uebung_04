package h3;

public class H3_main 
{
	static float celsiusFloat, fahrenheitFloat;
	static double celsiusDouble, fahrenheitDouble;
	public static void main(String[]args) 
	{
		celsiusFloat = 14.2F;
		celsiusDouble = 14.2;
		fahrenheitFloat = celsiusFloat * 9/5 +32;
		fahrenheitDouble = celsiusDouble * 9/5 +32;
		System.out.println("FahrenheitFloat: "+fahrenheitFloat);
		System.out.println("FahrenheitDouble: "+fahrenheitDouble);
	}
}
