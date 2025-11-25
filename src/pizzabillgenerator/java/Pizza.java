package pizzabillgenerator.java;
public class Pizza {
	private int price;
	private boolean veg;
	private int extratopins=150;
	private int extracheese=100;
	private int backbag=20;
	private int basepizzaprice;
	private boolean isextracheeseadded=false;
	private boolean isextratopinsadded=false;
	private boolean istakeawayoptadded=false;
	
	public Pizza(boolean veg){
		this.veg=veg;
		if(this.veg) {
			this.price=300;
		}
		else {
			this.price=400;
		}
		basepizzaprice=this.price;
		
	}
	public void addextratopins() {
		isextratopinsadded=true;
		//System.out.println("Extratopins added successfully");
		this.price+=extratopins;
	}
	
	public void addextracheese() {
		isextracheeseadded=true;
		//System.out.println("Extracheese added successfully");
		this.price+=extracheese;
	}
	
	public void addbackbag() {
		istakeawayoptadded=true;
		
		//System.out.println("bag added successfully");
		this.price+=backbag;
	}
	
	public void getbill() {
		String bill="";
		System.out.println("Pizza: "+basepizzaprice);
		if(isextratopinsadded) {
			bill+="Extra topins added: "+extratopins + "\n";
		}
		if(isextracheeseadded) {
			bill+="Extra cheese added: "+ extracheese +"\n";
		}
		if(istakeawayoptadded) {
			bill+="Opt for takeway: "+backbag+"\n";
		}
		bill+="Bill: "+this.price+"\n";
		System.out.println(bill);
		
	}
	

}
;