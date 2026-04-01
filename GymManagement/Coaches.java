package project;
import java.util.ArrayList;
import java.util.Random;
public class Coaches extends Person {
	
	Random gen = new Random();
	private ArrayList<Client> CoachClients;
    private String id, Activity;
    private double salary;
    
    
    
    public Coaches (String fname,String lname, int num, String address, double salary) {
    	
    	super(fname, lname, num, address);
        this.setId(this.fname.substring(0,3)+"__"+(gen.nextInt(900)+100));
        this.salary = salary;
        this.getActivity();
        this.CoachClients = new ArrayList<>(); 
    }
    public void setSalary(double s) {
		this.salary = s;
	}
    
    public double getSalary() {
    	return this.salary;
    }
   
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getActivity() {
		return this.Activity;
	}

	
	public void setActivity(String s) {
			this.Activity = s;
	}
	
	//used for search by ID
	public boolean equals(String id) {
    	boolean isEqual = false;
    	if(id.equals(this.id))
    		isEqual = true;
    	else
    		isEqual = false;
    	
    	return isEqual;
    }
	
	public void I_Coach (Client c) {
		
		this.CoachClients.add(c);
	}
	public String my_clients() {
		String output = "";
		for(Client c : CoachClients)
	
		output=c.getFullName()+"\n";
	
	return output;
}
	
	public String toString() {
		return "Coach name: "+this.getFullName()+"\nID: "+this.getId()+"\nAddress: "+this.getAddress()+"\nSalary: "+this.getSalary()+"\nActivity:  " + this.Activity;
	}
}

