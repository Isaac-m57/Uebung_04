package h1;

public class H1_main 
{
	static int zone;
	static double price;
	public static void main(String[]args) 
	{
		zone = 5;
		price = 30;
		switch(zone) 
		{
			case 1:
				price = 2;
				break;
			case 2:
				price = 2.35;
				break;
			case 3:
			case 4:
				price = 2.85;
				break;
			case 5:
				price = 3.55;
				break;
			case 6:
				
			default:
				price = 4;
		}
		System.out.println("Der Preis ist "+price+"€.");
	}
}
