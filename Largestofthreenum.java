package javaweeklyassignment;

import java.util.Scanner;

public class Largestofthreenum {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the first number: ");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		
		System.out.println("Enter the third number: ");
		int c = sc.nextInt();
		
		
		if(a>=b && a>=c)
		{
			System.out.println("The largest number: "+a+".");
		}
		
		else if (b>=c)
			
		{
			System.out.println("The largest number :"+b+".");
		}
		
		else
		{
			System.out.println("The largest number :"+c+".");
		}
		sc.close();

	}

}
