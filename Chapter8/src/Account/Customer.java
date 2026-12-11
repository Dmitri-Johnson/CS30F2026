package Account;

import java.util.Scanner;

/**
 * Customer class.
 */
public class Customer
{
	private String firstName, lastName;
	private String street, city, province, postalCode;

	/**
	 * constructor
	 * pre: none
	 * post: A Customer object has been created.
	 * Customer data has been initialized with parameters.
	 */
	public Customer(String fName, String lName, String str, String cty, String prov, String postCode)
	{
		firstName = fName;
		lastName = lName;
		street = str;
		city = cty;
		province = prov;
		postalCode = postCode;
	}

	//create changeCity method that asks the user their city and records city in a variable above
	public void changeCity()
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter city: ");
		city = input.nextLine();
	}

	//create changeStreet method that asks the user their street and records street in a variable above
	public void changeStreet()
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter street: ");
		street = input.nextLine();
	}

	//create changeProvince method that asks the user their province and records province in a variable above
	public void changeProvince()
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter province: ");
		province = input.nextLine();
	}

	//create changePostalCode method that asks the user their postal code and records postal code in a variable above
	public void changePostalCode()
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter postal code: ");
		postalCode = input.nextLine();
	}

	/**
	 * Returns a String that represents the Customer object.
	 * pre: none
	 * post: A string representing the Customer object has
	 * been returned.
	 */
	public String toString()
	{
		String custString;

		custString = firstName + " " + lastName + "\n";
		custString += street + "\n";
		custString += city + ", " + province + " " + postalCode + "\n";
		return(custString);
	}
}