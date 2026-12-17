package Mastery;

import java.util.Scanner;

public class NumDigits
{
	public static int numDigits(int n)
	{
		if(n > -10 && n < 10)
		{
			return(1);
		}
		else
		{
			return(1 + numDigits(n / 10));
		}
	}

	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);
		int num;

		System.out.println("Enter an integer: ");
		num = input.nextInt();

		System.out.println("Number of digits: " + numDigits(num));
	}
}

