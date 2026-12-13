package project;

public class bike extends vehicle {
	
	public bike(String iD, String modelname, double rentalprice) {
		super(iD, modelname, rentalprice);
		
	}

	@Override
	public double calculatePrice(int days) {
		return getRentalprice() * days;
		}
}
