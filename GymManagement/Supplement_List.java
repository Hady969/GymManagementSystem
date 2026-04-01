package project;

public class Supplement_List {

		
		private Supplement[] Supplement_List = new Supplement[100];
		private static String[][][] supplements_choice= {
	                // Supplement 1
	                {{"Ashwaganda", "ID001", "Pill"}},

	                // Supplement 2
	                {{"Creatine", "ID002", "Powder"}},

	                // Supplement 3
	                {{"Mass Gainer", "ID003", "Powder"}},
	                
	                {{"Whey","ID004", "Powder"}},
	                
	                {{"VitaminB","ID005","Pill"}},
	                {{"ACup" ,"ID006","Chocolate"}}
	                
	                };
	        
		private String Client_ID = "0";
		private int nbofsupplement = 0;
		private String Category;
		private String Supplement_ID;
		
		public Supplement_List(String ID){
			this.Client_ID= ID;
		}
		
	
		public String  get_client_Id() {
			return Client_ID ;
		}
		
		public int getNbOfSupplement(){
			return nbofsupplement;
		}
		
		public void addSupplement(String SN,String SI,String category){
			if(nbofsupplement < 100)
			{
				Supplement_List[nbofsupplement] = new Supplement(SN,SI,category);
			    nbofsupplement = nbofsupplement + 1;
				System.out.println("New Supplement created successfully!\n");
			}
			else
				System.out.println("Error: Cannot add new Supplement! Maximum capacity of contacts was reached!\n");
		}
		
		
		
			
		public void deleteSupplement(String SN){
			Supplement tmp;
			int foundIndex=0;
			boolean found = false;
			
			for(int i=0; i<nbofsupplement; i++){
				tmp = Supplement_List[i];
				
				if(tmp.SupplementName.toLowerCase().equals(SN.toLowerCase()))
					
				{
					found = true;
					foundIndex = i;
					break;
				}
			}
					
			if(found)
			{
				  //Shift next contacts one place to the left to delete selected contact
				  for(int i=foundIndex; i<(nbofsupplement-1); i++)
				  {
					  Supplement_List[i] = Supplement_List[i+1];
				  }
				  nbofsupplement--;
				  System.out.println("Supplement deleted!\n");
			}
			else
				System.out.println("Error: Suppelement not found!\n");
		}
		public static String [][][] getsupplementlist () {
			
			return supplements_choice;
			
			
			
		}
		public void printSupplement(){
			System.out.println("Supplement List:");
			for(int i=0; i<nbofsupplement; i++)
				System.out.println(Supplement_List[i]);
			System.out.println();
		}

		public void printsupplementlist() {
			
			
			String [][][] supplements_choice = this.supplements_choice;

		        // Print the contents of the supplements_choice array with delimiters
		        for (int i = 0; i < supplements_choice.length; i++) {
		            System.out.println("Supplement " + (i + 1) + ":");
		            System.out.println("Name: " + supplements_choice[i][0][0] + " | "
		                    + "ID: " + supplements_choice[i][0][1] + " | "
		                    + "Category: " + supplements_choice[i][0][2]);
		            System.out.println("----------------------------------------");
		        }
		        
		        
		  
			
			
		
			
		}
		
		

	

}
