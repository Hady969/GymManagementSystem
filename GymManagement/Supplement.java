package project;

public class Supplement {
	

		public String SupplementName;
		public String Supplement_ID;
		public String category;
	
		
		public Supplement(String SN, String SI, String cat){
			this.SupplementName = SN;
			this.Supplement_ID = SI;
			this.category = cat;
		}
		
		public String toString(){
			return "Supplement Name: " + this.SupplementName 
	+ ", Supplement ID: " + this.Supplement_ID + ",Category: " 
	+ this.category ;
		}

	}
