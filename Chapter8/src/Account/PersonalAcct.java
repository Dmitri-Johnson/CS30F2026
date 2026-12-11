package Account;

public class PersonalAcct extends Account
{
	//Constructor
	public PersonalAcct(double bal, String fName, String lName, String street, String city, String province, String postalCode)
	{
		super(bal, fName, lName, street, city, province, postalCode);
	}

	public PersonalAcct(String ID)
	{
		super(ID);
	}

	public void withdrawal(double amt)
	{
		super.withdrawal(amt);

		if (getBalance() < 100)
		{
			super.withdrawal(2.00);
		}
	}

	public String toString()
	{
		return(super.toString() + "\nPersonal Account");
	}
}