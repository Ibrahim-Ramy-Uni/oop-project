package project;

public class bus extends vehicle{
private int capacity;

public bus(String iD, String modelname, double rentalprice, int capacity) {
	super(iD, modelname, rentalprice);
	this.capacity = capacity;
}
@Override
public double calculatePrice(int days) {
	return getRentalprice() * days;
	}
}
