package javaBasics;

public class Class1_CallingStaticMethod 
{
	static void add()
	{
		System.out.println("Addition Program");
		
		sub();   //Calling the static method inside the other static method
	}
	
	static void sub()
	{
		System.out.println("Substraction Program");
	}
	
	public static void main(String []args)
	{
		
		System.out.println("Main Method");
		add();
		
		
	}
	}
	
	

