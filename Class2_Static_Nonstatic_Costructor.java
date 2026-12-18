package javaBasics;

public class Class2_Static_Nonstatic_Costructor 
{
		public class FacebookLogin 
	{
	        FacebookLogin()  //this is your constructor
	        {
	                System.out.println("Constructor");
	        }
	        static void add()//this is your static method
	        {
	                System.out.println("Static Method");

	        }
	        void subtract()//this is your non static method
	        {
	                System.out.println("Non Static Method");
	        }
	        public static void main(String[] args) //this is your main method
	        {
	                System.out.println("Main Method");
	                add();
	                Class2_Static_Nonstatic_Costructor f1= new Class2_Static_Nonstatic_Costructor();
	                //new FacebookLogin();
	                f1.subtract();

	                /*
	                 * Syntax of creating an Object:
	ClassName referance_Variable=new ClassName();
	or
	new ClassName();
	                */
	        }
	}

		public void subtract() {
			// TODO Auto-generated method stub
			
		}
	}
