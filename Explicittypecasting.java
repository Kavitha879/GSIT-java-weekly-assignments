package javaassignment;

import java.util.Scanner;

public class Explicittypecasting 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
//			promt the user for a decimal number
	System.out.println("Enter a Decimal number");
	double originalvalue =scanner.nextDouble();
	
	
//		Explicit Type casting from double to int
	int convertedvalue  = (int) originalvalue;
	//Display both values 
	
	System.out.println("Original decmal value "+originalvalue);
	System.out.println("Converted integer value"+convertedvalue);
	
		

	}

}
