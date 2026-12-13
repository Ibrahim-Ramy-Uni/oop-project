package project;

public class customer {
private String customerID;
private String customerName;
private int phoneNumber;

public customer(String customerID, String customerName, int phoneNumber) {
	super();
	this.customerID = customerID;
	this.customerName = customerName;
	this.phoneNumber = phoneNumber;
}

public String getCustomerID() {
	return customerID;
}

public String getCustomerName() {
	return customerName;
}

public int getPhoneNumber() {
	return phoneNumber;
}

@Override
public String toString() {
	return "customer [customerID=" + customerID + ", customerName=" + customerName + ", phoneNumber=" + phoneNumber
			+ "]";
}

}
