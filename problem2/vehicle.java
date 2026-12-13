package project;

public abstract class vehicle implements rentable {
	private String ID;
	private String modelname;
	private double rentalprice;
	private boolean rented;
	private customer rentedby;
	
	public vehicle(String iD, String modelname, double rentalprice) {
		super();
		ID = iD;
		this.modelname = modelname;
		this.rentalprice = rentalprice;
		this.rented = false;
		this.rentedby = null;
	}

	public boolean isRented() {
		return rented;
	}

	public void setRented(boolean rented) {
		this.rented = rented;
	}

	public String getID() {
		return ID;
	}

	public String getModelname() {
		return modelname;
	}

	public double getRentalprice() {
		return rentalprice;
	}

	public customer getRentedby() {
		return rentedby;
	}

	public abstract double calculatePrice(int days);
	
	public boolean rent (int days, customer c) {
		if (rented|| c== null||days<=0)
			return false;
		setRented(true);
		rentedby=c;
		RentalManager.totalRentals++;
		return true;
	}
	
	@Override
	public void returnVehicle() {
		setRented(false);
		rentedby=null;
	}

	@Override
	public String toString() {
		return "vehicle [ID=" + ID + ", modelname=" + modelname + ", rentalprice=" + rentalprice + ", rented=" + rented
				+ "]";
	}
	
}
