package pizzabillgenerator.java;

public class Main {
	public static void main (String args[] ) {
		Pizza basepizza= new Pizza(true);
		basepizza.addextracheese();
		basepizza.addextratopins();
		basepizza.addbackbag();
		basepizza.getbill();
		
		Deluxepizza dp= new Deluxepizza(true);
		
		dp.addextracheese();
		dp.addextratopins();
		dp.addbackbag();
		dp.getbill();
		
		
		
		
		}

}
