package javaweeklyassignment;

import java.util.Scanner;

public class Uppercaselowercase {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		
		
		if(ch>=65 && ch<=90)
		{
			System.out.println(ch+ " is an Uppercase letter.");
		}
		
		else if (ch >= 97 && ch<=122)
		{
			System.out.println(ch+" is a lower case letter.");
		}
		else
		{
			System.out.println(ch + "is not an English Aphabet.");
		}
		sc.close();

	}

}
