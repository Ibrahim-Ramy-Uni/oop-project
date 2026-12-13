package project;

public class car extends vehicle {
	
private int numOfseats;

public car(String iD, String modelname, double rentalprice, int numOfseats) {
	super(iD, modelname, rentalprice);
	this.numOfseats = numOfseats;
}

public int getNumOfseats() {
	return numOfseats;
}

@Override
public double calculatePrice(int days) {
	return getRentalprice() * days;

}


}
