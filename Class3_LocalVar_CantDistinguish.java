package javaBasics;

public class Class3_LocalVar_CantDistinguish 
{
	public static void main(String[] args) 
	{
		System.out.println("Start");

		int a=100;// Local variables can not be distinguish between static and non static			
		int b=200;// Local variables can not be distinguish between static and non static				
		int c=90;// Local variables can not be distinguish between static and non static				
		int d=70;// Local variables can not be distinguish between static and non static				
		if(a==100)
		{
			if(b>=200)
			{
				System.out.println("Statement 1");
			}
			if(c>=90)
			{
				System.out.println("Statement 2");
			}if(d>=80)
			{
				System.out.println("Statement 3");
			}
			if((a+b)>=70)
			{
				System.out.println("Statement 4");
			}
			
		}
		else
		{
			System.out.println("Statement 5");
		}
	}
}
