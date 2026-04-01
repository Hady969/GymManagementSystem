package project;

abstract class  Person {
    protected String fname, lname,address;
    protected int phoneNum;
    
    public Person(String fname,String lname, int num, String address){
        this.fname = fname;
        this.lname = lname;
        this.phoneNum = num;
        this.address = address;
    }

    public void setFirstName(String name){
        this.fname = name;
    }

    public void setLastName(String name){
        this.lname = name;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public void setPhoneNum(int num){
        this.phoneNum = num;
    }

    public String getFullName(){
        return this.fname+" "+this.lname;
    }
    
    public String getFirstName(){
        return this.fname;
    }
    
    public String getLastName(){
        return this.lname;
    }
    
    public String getAddress(){
        return this.address;
    }

    public int getPhoneNum(){
        return this.phoneNum;
    }
    
    //used for search by Full name
    public boolean equals(String fname, String lname) {
    	boolean isEqual = false;
    	if(fname.equalsIgnoreCase(this.fname) && lname.equalsIgnoreCase(this.lname))
    		isEqual = true;
    	else
    		isEqual = false;
    	
    	return isEqual;
    }
    
}
