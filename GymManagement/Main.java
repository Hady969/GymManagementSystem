package project;
import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {
	
    public static void main(String[] args) throws FileNotFoundException,IOException
    {
    	
    	ArrayList <Supplement_List> clients_sup_list = new ArrayList<Supplement_List>();
    	ArrayList<Client> clients = new ArrayList<Client>();
        ArrayList<Employee> employees = new ArrayList<Employee>();
        ArrayList<Coaches> coaches = new ArrayList<Coaches>();
        
        Scanner scan = new Scanner(System.in);
       FileData.ReadData(clients, employees,coaches,clients_sup_list);
        
        int choice,aChoice,mChoice,eChoice,tchoice;
		int coachchoice;
        String fname, lname,address,id, searchEmp, role,activity;
        Coaches Coach;
        int num,salary;
        double rate;
        boolean running = true;
        String arnold = " _    ___   ___  _  ___  _ _  ___  ___  ___ \r\n"
        		+ "| |  | . | | __>| ||_ _|| \\ || __>/ __>/ __>\r\n"
        		+ "| |_ |   | | _> | | | | |   || _> \\__ \\\\__ \\\r\n"
        		+ "|___||_|_| |_|  |_| |_| |_\\_||___><___/<___/\r\n"
        		+ "                                            ";
						        		               
        
        while (running) {
        	System.out.println("GYM SYSTEM");
        	System.out.println(arnold);
        	System.out.println("Welcome to LA FITNESS\n" );
        	
        	System.out.println("  1.Sign Up");
        	System.out.println("  2.Login");
        	System.out.println("  3.Exit");
        	System.out.println("\nChoose an option: ");
        	
        	do {
        		choice = scan.nextInt();
        	}while(choice<1 || choice >3);
        	scan.nextLine();
        	
        	switch(choice) {

case 1:
	boolean validInput = false;
	while(!validInput) {
    try {
        System.out.println("Enter first name: ");
        fname = scan.next();
        System.out.println("Enter last name: ");
        lname = scan.next();
        System.out.println("Enter phone number: ");
        num = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter personal address: ");
        address = scan.nextLine();
        System.out.println("Enter WorkType: ");
        role = scan.next();
        System.out.println("Enter salary: ");
        salary = scan.nextInt();
        Employee e = new Employee(fname, lname, num, address, salary);
        e.setWorktype(role);
        employees.add(e);
        validInput = true;
        System.out.println("Added new employee, ID is: " + e.getId());
        FileData.SaveData(clients, employees, coaches,clients_sup_list);
    } catch (InputMismatchException e) {
        System.out.println("Invalid input. Please enter a valid integer.");
        scan.nextLine(); // Consume the invalid input to avoid an infinite loop
    }
        	}
    break;
        		
        		case 2:
        			boolean foundId = false;
        			Employee employee = null;
        			while(!foundId) {
        			System.out.println("Enter ID: ");
        			id = scan.nextLine();
        			
        				
        				for(Employee ee: employees) {
        					if(id.equals(ee.getId())) {
        						foundId = true;
        						employee=ee;
        						break;
        					}
        					
        				}
        				if(!foundId){
    						System.out.println("Wrong Id ,please try again");
    					
    						
    					}
        			}
        			
        				if(foundId) {
        						while(foundId) {
	        						System.out.println("Hello "+employee.getFullName());
	        						System.out.println("1.Employees");
	        						System.out.println("2.Members");
	        						System.out.println("3.Coaches");
	        						System.out.println("4.Offers Info");
	        						System.out.println("5.Buy Supplements");
	        						System.out.println("6.My Info");
	        						System.out.println("7.Exit");
	        						System.out.println("\nChoose option");
	        						do {
	        							aChoice = scan.nextInt();
	        						}while(aChoice<1||aChoice>7);
	        						scan.nextLine();
	        						
	        						switch(aChoice) {
	        							case 1:
	        								System.out.println("1.Add employee");
	        								System.out.println("2.Remove employee");
	        								System.out.println("3.Display employee");
	        								System.out.println("4.Back");
	        								System.out.println("\nChoose an option");
	        								do {
	        									eChoice = scan.nextInt();
	        								}while(eChoice<1||eChoice>4);
	        								scan.nextLine();
	        								
	        								switch(eChoice) {
	        									case 1:
	        										boolean validInput3 = false;

	        										while (!validInput3) {
	        										    try {
	        										        System.out.println("Enter first name: ");
	        										        fname = scan.next();

	        										        System.out.println("Enter last name: ");
	        										        lname = scan.next();

	        										        System.out.println("Enter phone number: ");
	        										        num = scan.nextInt();

	        										        scan.nextLine(); // Consume the newline character left by nextInt()

	        										        System.out.println("Enter personal address: ");
	        										        address = scan.nextLine();

	        										        System.out.println("Enter WorkType: ");
	        										        role = scan.next();

	        										        System.out.println("Enter salary: ");
	        										        salary = scan.nextInt();

	        										        Employee n = new Employee(fname, lname, num, address, salary);
	        										        n.setWorktype(role);
	        										        employees.add(n);
	        										        FileData.SaveData(clients, employees, coaches, clients_sup_list);
	        										        System.out.println("Successfully added new employee, ID is: " + n.getId());

	        										        validInput3 = true; // If no exceptions occur, set flag to true to exit the loop

	        										    } catch (InputMismatchException e) {
	        										        System.out.println("Invalid input. Please enter valid data types.");
	        										        scan.nextLine(); // Consume the invalid input to avoid an infinite loop

	        										    } catch (Exception e) {
	        										        System.out.println("An unexpected error occurred: " + e.getMessage());
	        										        e.printStackTrace(); // Print the stack trace for debugging purposes
	        										    }
	        										}

	        										break;
	        									
	        									case 2:
	        										System.out.println("Enter ID of employee you want to delete: ");
	        										String deleteId = scan.nextLine();
	        										boolean found = false;
	        											int deleteIdx = 0;
	        											for(int i = 0; i<employees.size();i++) {
	        												Employee d= employees.get(i);
	        												if(d.getId().equals(deleteId)) {
	        													found = true;
	        													deleteIdx = i;
	        												}
	        											
	        											if(found) {
	        												employees.remove(deleteIdx);
	        												System.out.println("Successful");
	        												FileData.SaveData(clients, employees,coaches,clients_sup_list);
	        											}
	        											else {
	        												System.out.println("Not Found");
	        											}
	        										}
	        										break;
	        									case 3:
	        										
	        										searchEmp = scan.nextLine();
	        									
	        										
	        											for(Employee s:employees) {
	        												
	        													System.out.println(s);
	        													 System.out.println("---------------------------------------------------");
	        													
	        												}
	        										
	        									
	        										break;
	        									
	        									case 4:
	        										break;
	        								}
	        								
	        								break;
	        							case 2:
	        								System.out.println("1.Add member");
	        								System.out.println("2.Remove member");
	        								System.out.println("3.Display all members");
	        								System.out.println("4.Back");
	        								System.out.println("\nChoose option");
	        								do {
	        									eChoice = scan.nextInt();
	        								}while(eChoice<1||eChoice>4);
	        								scan.nextLine();
	        								
	        								switch(eChoice) {
	        									case 1:
	        										boolean fchoice = false;
	        										while (!fchoice) {
	        										    try {
	        										        System.out.println("Enter first name: ");
	        										        fname = scan.next();
	        										        System.out.println("Enter last name: ");
	        										        lname = scan.next();
	        										        System.out.println("Enter phone number: ");
	        										        num = scan.nextInt();
	        										        scan.nextLine(); // consume the newline character
	        										        System.out.println("Enter personal address: ");
	        										        address = scan.nextLine();
	        										        System.out.println("Choose Membership: ");
	        										        System.out.println("\t1.Deluxe\n\t2.Premium");
	        										        int offerChoice;

	        										        do {
	        										            offerChoice = scan.nextInt();
	        										        } while (offerChoice < 1 || offerChoice > 2);

	        										        Client cs = new Client(fname, lname, num, address);
	        										        String[] activities = null;

	        										        if (offerChoice == 1) {
	        										            cs.setMembership(new Deluxe());
	        										            activities = new String[]{"football", "MMA", "basketball", "tennis", "golf", "box", "gym", "swimming"};
	        										        } else if (offerChoice == 2) {
	        										            activities = new String[]{"football", "basketball", "tennis", "weight lifting", "swimming"};
	        										            cs.setMembership(new Premium());
	        										        }

	        										        System.out.println("Choose activity: ");
	        										        for (String s : activities) {
	        										            System.out.println(s);
	        										        }

	        										        scan.nextLine(); // consume the newline character
	        										        activity = scan.nextLine();
	        										        cs.setActivity(activity);

	        										        System.out.println("Choose Coach: ");
	        										        int indexcoach = 1;

	        										        for (Coaches C : coaches) {
	        										            System.out.println("Coach " + indexcoach + ": " + C.getFullName() + " " + C.getActivity());
	        										            indexcoach = indexcoach + 1;
	        										        }

	        										        indexcoach = 1;
	        										        coachchoice = scan.nextInt();

	        										        if (coachchoice == 1) {
	        										            clients.add(cs);
	        										            FileData.SaveData(clients, employees, coaches, clients_sup_list);
	        										            System.out.println("Successfully added new member, ID is: " + cs.getId());
	        										            break;
	        										        }

	        										        Coaches c = coaches.get(coachchoice - 1);
	        										        while (!c.getActivity().equals(activity)) {
	        										            System.out.println("The coach you chose does not suit the activity you enrolled in, Choose another Coach");
	        										            indexcoach = 1;

	        										            for (Coaches C : coaches) {
	        										                System.out.println("Coach " + indexcoach + ": " + C.getFullName() + " " + C.getActivity());
	        										                indexcoach = indexcoach + 1;
	        										            }

	        										            coachchoice = scan.nextInt();

	        										            if (coachchoice == 1) {
	        										                FileData.SaveData(clients, employees, coaches, clients_sup_list);
	        										                cs.setCoach("NULL");
	        										                c = coaches.get(0);
	        										                break;
	        										            }

	        										            c = coaches.get(coachchoice - 1);
	        										            if (c.getActivity().equals(activity)) {
	        										                break;
	        										            }
	        										        }

	        										        Supplement_List L = new Supplement_List(cs.getId());
	        										        clients_sup_list.add(L);
	        										        cs.setCoach(c.getFullName());
	        										        c.I_Coach(cs);

	        										        clients.add(cs);
	        										        FileData.SaveData(clients, employees, coaches, clients_sup_list);
	        										        System.out.println("Successfully added new member, ID is: " + cs.getId());
	        										        fchoice = true;
	        										       
	        				
	        										    } catch (java.util.InputMismatchException e) {
	        										        System.out.println("Invalid input! Please enter valid input.");
	        										        scan.nextLine(); // clear the buffer
	        										    }
	        										}

	        										break;
	        									 case 2:
	        										String deleteId;
	        										System.out.println("Enter ID of member you want to delete: ");
	        										deleteId = scan.nextLine();
	        										boolean foundDeletion = false;
	        											int deleteIdx = 0;
	        											for(int i = 0; i<clients.size();i++) {
	        												Client deletion = clients.get(i);
	        												if(deletion.getId().equals(deleteId)) {
	        													foundDeletion = true;
	        													deleteIdx = i;
	        												}
	        											}
	        											
	        											if(foundDeletion) {
	        												clients.remove(deleteIdx);
	        												System.out.println("Deletion Successful");
	        												FileData.SaveData(clients, employees,coaches,clients_sup_list);
	        											}
	        											else {
	        												System.out.println("Not Found");
	        											}
	        										
	        										break;
	        									case 3:
	        										String searchC;
	        										
	        										searchC = scan.nextLine();
	        										boolean foundSearch = false;
	        										if(searchC.equalsIgnoreCase("back")) {
	        											break;
	        										}
	        										else {
	        											for(Client cSearch:clients) {
	        												
	        													System.out.println(cSearch);
	        													 System.out.println("---------------------------------------------------");
	        													foundSearch = true;
	        												}
	        											}
	        										
	        										break;
	        									
	        									case 4:
	        										break;
	        								}
	        								break;
	        							case 3:
	        								System.out.println("1.Add Coach");
	        								System.out.println("2.Remove Coach");
	        								System.out.println("3.Display all Coaches");
	        								System.out.println("4.Display Coach's Clients");
	        								System.out.println("5.Back");
	        								System.out.println("\nChoose option");
	        								do {
	        									tchoice = scan.nextInt();
	        								}while(tchoice<1||tchoice>4);
	        								scan.nextLine();
	        								switch(tchoice) {
	        								case 1:
	        								
	        									boolean validInput4 = false;

	        									while (!validInput4) {
	        									    try {
	        									        System.out.println("Enter Coach first name: ");
	        									        fname = scan.next();

	        									        System.out.println("Enter Coach last name: ");
	        									        lname = scan.next();

	        									        System.out.println("Enter phone number: ");
	        									        num = scan.nextInt();
	        									        scan.nextLine(); // Consume the newline character left by nextInt()

	        									        System.out.println("Enter personal address: ");
	        									        address = scan.nextLine();

	        									        System.out.println("Enter Activity: ");
	        									        role = scan.next();

	        									        System.out.println("Enter salary: ");
	        									        salary = scan.nextInt();

	        									        validInput4 = true; // If no exceptions occur, set flag to true to exit the loop
	        									     // Create and add the coach after the loop
	    	        									Coaches C = new Coaches(fname, lname, num, address, salary);
	    	        									C.setActivity(role);
	    	        									coaches.add(C);
	    	        									FileData.SaveData(clients, employees, coaches, clients_sup_list);
	    	        									System.out.println("Successfully added new coach, ID is: " + C.getId());

	        									    } catch (InputMismatchException e) {
	        									        System.out.println("Invalid input. Please enter valid data types.");
	        									        scan.nextLine(); // Consume the invalid input to avoid an infinite loop

	        									    } catch (Exception e) {
	        									        System.out.println("An unexpected error occurred: " + e.getMessage());
	        									        e.printStackTrace(); // Print the stack trace for debugging purposes

	        									        // Ask the user to enter the specific information again
	        									        System.out.println("Please enter the information again.");
	        									    }
	        									}

	        									

    										break;
    									
    									       case 2:
    									    	   
    									    	   
    										        System.out.println("Enter ID of the Coach you want to delete: ");
    										        String deleteId = scan.nextLine();
    										        boolean found = false;
    											    int deleteIdx = 0;
    										      	for(int i = 0; i<coaches.size();i++) {
    										      		
    												    Coaches c= coaches.get(i);
    												    if(c.getId().equals(deleteId)) {
    												    	
    													    found = true;
    													    deleteIdx = i;
    												}
    											
    											if(found) {
    												coaches.remove(deleteIdx);
    												System.out.println("Successful");
    												FileData.SaveData(clients, employees,coaches,clients_sup_list);
    											}
    											else {
    												System.out.println("Not Found");
    											}
    										}
    										break;
    									       case 3:
    										
    									    	   String searchCoa = scan.nextLine();
    									
    										
    									    	   for(Coaches c:coaches) {
    												
    													System.out.println(c);
    													 System.out.println("---------------------------------------------------");
    													
    												}
    										
    									
    										break;
    										
    					
    									       case 4:
    									    	   boolean IDhere=false;
    									    	   String coachID;
    									    	   Coaches SearchCoach = null;
    									    	   System.out.println("Enter Coach ID ");
    									    	  			while(!IDhere) {
    									    	  
    									    	  	   
    									    	 
    									    	  					coachID=scan.nextLine();
    									    	    
    									    	  					if (coachID.equalsIgnoreCase("back")) {
    									    	  						break;
    									    	  					}
    									    	   
    									    	 
    									    	  					for(Coaches c:coaches) {
    									    	  								if(c.getId().equals(coachID)) {
    									    	  									SearchCoach =c;
    									    	  									IDhere=true;
    									    	  									break;
    									    	  								}
    									    		
    									    	  					}
    									    	  						if(!IDhere) 
    									    	  						{
    									    	  							System.out.println("You entered the wrong ID , try again ");
    									    		       									    	   }
    									    	   
    									    	  						else {
    									    	  							System.out.println(SearchCoach.my_clients());
    									    	  						}

    									    	  								}
    									    	  						break;
	        						
    									    	  
    									 
    									    	   
    									
    									       case 5:
    									    	   
    									    	   break;
    								}
    								
	        								break;
	        								case 4:
	        								System.out.println("1.Deluxe");
	        								System.out.println("2.Premium");
	        								System.out.println("3.Back");
	        								System.out.println("\nChoose option");
	        								do {
	                							mChoice = scan.nextInt();
	                						}while(mChoice<1||mChoice>3);
	        								scan.nextLine();
	        								if(mChoice == 1)
	        									System.out.println(new Deluxe());
	        								if(mChoice == 2)
	        									System.out.println(new Premium());
	        								if(mChoice == 3)
	        									break;
	        								break;
	        								
		        							case 5:
		        								
		        								String Members_Id ;
		        								int sup_choice = 1000000; 
		        								String supplements [][][] = Supplement_List.getsupplementlist();
		        								boolean validInput1 = false;
		        								System.out.println("Enter member's ID");
	        									Members_Id = scan.nextLine();
	        									boolean there_is = false;
	        									Supplement_List L1 = new Supplement_List("0") ;
	        									for (Supplement_List SL : clients_sup_list)
	        									{
	        										if (SL.get_client_Id()== Members_Id) {
	        											there_is = true;
	        											L1 = SL;
	        											break;
	        										}
	        										else {
	        											L1 = new Supplement_List(Members_Id);
	        										}
	        									
	        									}
	        								
		        								while (sup_choice != 0) {
		        							       

		        									
		        								System.out.println("Choose your supplement . Enter 0 to exit");
		        								L1.printsupplementlist();
		        								sup_choice = scan.nextInt();
		        								
		        								
		        					
		        								
		        								while (!validInput1) {
		        						            try {
		        						                System.out.print("Enter your choice: ");
		        						                

		        						                // Check if the user entered a valid supplement number
		        						                if (sup_choice >= 1 && sup_choice <= 6) {
		        						                    validInput1 = true; // Break out of the loop if the input is valid
		        						                } else {
		        						                    System.out.println("Invalid choice. Please enter a valid supplement number.");
		        						                }
		        						            } 
		        						            catch (InputMismatchException e) {
		        						                System.out.println("Invalid input. Please enter a valid number.");
		        						                scan.nextLine(); // Consume the invalid input to avoid an infinite loop
		        						            }
		        								}
		        								
		        								
		        								switch (sup_choice) {
		        					            case 1:
		        					               L1.addSupplement(supplements[0][0][0],supplements[0][0][1],supplements[0][0][2]) ;
		        					               FileData.SaveData(clients, employees,coaches,clients_sup_list);
		        					               break;
		        					            case 2:
		        					            	 L1.addSupplement(supplements[1][0][0],supplements[1][0][1],supplements[1][0][2]) ;
		        					            	 FileData.SaveData(clients, employees,coaches,clients_sup_list);
		        					            	 break;
		        					            case 3:
		        					            	 L1.addSupplement(supplements[2][0][0],supplements[2][0][1],supplements[2][0][2]) ;
		        					            	 FileData.SaveData(clients, employees,coaches,clients_sup_list);
		        					            	 break;
		        					            case 4:
		        					            	 L1.addSupplement(supplements[3][0][0],supplements[3][0][1],supplements[3][0][2]) ;
		        					            	 FileData.SaveData(clients, employees,coaches,clients_sup_list);
		        					            	 break;
		        					            case 5:
		        					            	 L1.addSupplement(supplements[4][0][0],supplements[4][0][1],supplements[4][0][2]) ;
		        					            	 FileData.SaveData(clients, employees,coaches,clients_sup_list);
		        					            	 break;
		        					            case 6:
		        					            	 L1.addSupplement(supplements[5][0][0],supplements[5][0][1],supplements[5][0][2]) ;
		        					            	 FileData.SaveData(clients, employees,coaches,clients_sup_list);
		        					            	 break;
		        									}
		        											}
		        											
		        										
	        									
	        										
	        							break;
	        								

	        								
	        								
	        									
	        							case 6:
	        								System.out.println(employee);
	        								break;
	        							case 7:
	        										
	        							
	        								break;
	        						}
	        					
        						}
        						}
        					
        					
        				else {
        					
        					System.out.println("ID not found");
        				}
        				case 3:
        			System.out.println("GoodBye!");
        			running = false;
        			FileData.SaveData(clients, employees, coaches,clients_sup_list);
        			break;
        			
        	}
}
        
    }
    
  
    
    
    
    
    
    
}
