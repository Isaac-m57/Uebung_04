package h2;

public class H2_main 
{
	static boolean x,y,a,b,c;
	static int input;
	public static void main(String[]args) 
	{
		input = 3;
		x = false;
		y = false;
		a = false;
		b = false;
		c = false;
		switch(input) 
		{
			case 0:
				x = false;
				y= false;
				break;
			case 1:
				x = false;
				y = true;
				break;
			case 10:
				y = false;
				x = true;
				break;
			case 11:
				x= true;
				y = true;
			default:
		}
		if(x==true && y==true) 
		{
			a = true;
		}
		if(x==true || x!=y) 
		{
			b = true;
		}
		else {}
		if(x==true && y==true) 
		{
			c = false;
		}
		else if(x==true && y==false) 
		{
			c = true;
		}
		else if(x==false && y==true) 
		{
			c = false;
		}
		else if(x==false && y ==false) 
		{
			c = true;
		}
	}
}
