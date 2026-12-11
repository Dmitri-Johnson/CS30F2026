package Account;

import java.util.Scanner;

public class AccountTest
{
	public static void main(String[] args)
	{
		PersonalAcct acct1 = new PersonalAcct(250, "Kaleb", "Sue", "123 Maple St", "Calgary", "AB", "T2P 1J9");
		BusinessAcct acct2 = new BusinessAcct(1000, "Taj", "Evan", "456 Centre Ave", "Calgary", "AB", "T2G 0E5");

		Scanner input = new Scanner(System.in);

		String action;
		int acctNum;
		double amt;
		Account activeAcct = acct1;

		do
		{
			System.out.println("\n(S)how \\ (D)eposit \\ (W)ithdraw \\ (A)ddress \\ (Q)uit");
			System.out.println("Enter Choice: ");
			action = input.next();

			if (!action.equalsIgnoreCase("Q"))
			{
				System.out.println("Enter Account number (1 or 2): ");
				acctNum = input.nextInt();

				switch(acctNum)
				{
					case 1: activeAcct = acct1; break;
					case 2: activeAcct = acct2; break;
				}

				if (action.equalsIgnoreCase("S"))
				{
					System.out.println(activeAcct);
				}
				else if (action.equalsIgnoreCase("D"))
				{
					System.out.println("Enter deposit amount: ");
					amt = input.nextDouble();
					activeAcct.deposit(amt);
				}
				else if (action.equalsIgnoreCase("W"))
				{
					System.out.println("Enter withdrawal amount: ");
					amt = input.nextDouble();
					activeAcct.withdrawal(amt);
				}
				else if (action.equalsIgnoreCase("A"))
				{
					activeAcct.changeAddress();
				}
			}

		}while(!action.equalsIgnoreCase("Q"));
	}
}