package project;
import java.util.ArrayList;

public class Offers {
	private ArrayList<Activities> accessibleActivities;
	private int price;
	private String name;
	public Offers(int price, String name) {
		this.accessibleActivities = new ArrayList<Activities>();
		this.price = price;
		this.name = name;
	}
	
	public void addActivity(Activities r) {
		this.accessibleActivities.add(r);
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public String toString() {
		String output = "This Membership offers:";
		for(Activities r:this.accessibleActivities) {
			output += "\n"+r.getDescription();
		}
		output += "\nPrice: "+this.price+"$";
		return output;
	}
}
