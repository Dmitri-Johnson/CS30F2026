package Account;

public class BusinessAcct extends Account
{
	//Constructor
	public BusinessAcct(double bal, String fName, String lName, String street, String city, String province, String postalCode)
	{
		super(bal, fName, lName, street, city, province, postalCode);
	}

	public BusinessAcct(String ID)
	{
		super(ID);
	}

	public void withdrawal(double amt)
	{
		super.withdrawal(amt);

		if (getBalance() < 500)
		{
			super.withdrawal(10.00);
		}
	}

	public String toString()
	{
		return(super.toString() + "\nBusiness Account");
	}
}