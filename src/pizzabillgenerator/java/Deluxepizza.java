package pizzabillgenerator.java;

public class Deluxepizza extends Pizza {
	Deluxepizza(boolean veg){
		super(veg);
		super.addextracheese();
		super.addextratopins();
		
	}

	@Override
	public void addextratopins() {}

	@Override
	public void addextracheese() {}




	

}
