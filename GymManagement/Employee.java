package project;

import java.util.Random;

public class Employee extends Person{
    Random gen = new Random();
    private String id, worktype;

    private double salary;
    
    
    public Employee(String fname, String lname, int num, String address, double salary) {
        super(fname, lname, num, address);
        this.setId(this.fname.substring(0,3)+"##"+(gen.nextInt(900)+100));
        this.getWorktype();
        this.salary = salary;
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

	public String getWorktype() {
		return this.worktype;
	}

	
	public void setWorktype(String s) {
			this.worktype = s;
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
	
	public String toString() {
		return "Employee name: "+this.getFullName()+"\nID: "+this.getId()+"\nAddress: "+this.getAddress()+"\nSalary: "+this.getSalary();
	}
}