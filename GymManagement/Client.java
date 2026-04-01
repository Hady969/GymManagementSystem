package project;

import java.util.Random;

public class Client extends Person{
	Random gen = new Random();
	private Offers offers;
    private String cId;
    private String MyCoach;
    private String Activity;
    
    public Client(String fname, String lname, int num, String address) {
        super(fname, lname, num, address);
        this.setId(this.fname.substring(0,3)+(gen.nextInt(100)+1));
        this.getMembership();
        this.getActivity();
        this.getCoach();
        
        
   
    }
    
	public void setMembership(Offers m) {
    	this.offers = m;
	}
    //used for read;
    public void setMembership(String m) {
    	if(m.equalsIgnoreCase("Deluxe"))
    		this.offers = new Deluxe();
    	else if(m.equalsIgnoreCase("Premium"))
    		this.offers = new Premium();
    	
    }
    
    public Offers getMembership() {
        return this.offers;
    }
    
    public void setId(String cID) {
    	this.cId = cID;
    }
    
    public String getId() {
    	return this.cId;
    }
        public void setActivity(String Activity) {
    	this.Activity = Activity;
    }
    
    public String getActivity() {
    	return this.Activity;
    }
    
    //used for search by ID
    public boolean equals(String id) {
    	boolean isEqual = false;
    	if(id.equals(this.cId))
    		isEqual = true;
    	else
    		isEqual = false;
    	
    	return isEqual;
    }
    public void setCoach(String Coach) {
    	this.MyCoach = Coach;
    }
    public String getCoach() {
    		return this.MyCoach;
    }

    
    public String toString() {
    	return "Id: "+this.cId+"\nName: "+ this.getFullName()+"\nPhone Num: "+this.phoneNum+"\nAddress: "+this.getAddress()+"\nMembership type: "+this.offers.getName()+"\nCoach: "+this.getCoach();
    }
}
