package project;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;


public class FileData
{   
    public static void ReadData(ArrayList<Client> clients,ArrayList<Employee> employees,ArrayList<Coaches> coaches,ArrayList<Supplement_List>LSL) throws FileNotFoundException
    {
        Scanner scan = new Scanner(new File("src/project/member.csv"));
        while(scan.hasNext())
        {
        	String line = scan.nextLine();
            String[] tokens = line.split(",");
            Client c = new Client(tokens[0],tokens[1],Integer.parseInt(tokens[2]),tokens[3]);
            c.setId(tokens[4]);
            c.setMembership(tokens[5]);
            c.setActivity(tokens[6]);
            c.setCoach(tokens[7]);
            clients.add(c);
        }
        scan.close();
        scan = new Scanner(new File("src/project/Emp.csv"));
        while(scan.hasNext())
        {
            String line = scan.nextLine();
            String[] tokens = line.split(",");
            Employee e = new Employee(tokens[0],tokens[1],Integer.parseInt(tokens[2]),tokens[3],Double.parseDouble(tokens[4]));
            e.setId(tokens[5]);
            e.setWorktype(tokens[6]);
            employees.add(e);
        }
        scan.close();
        scan = new Scanner(new File("src/Project/Coa.csv"));
        while(scan.hasNext())
        {
            String line = scan.nextLine();
            String[] tokens = line.split(",");
             Coaches C = new Coaches(tokens[0],tokens[1],Integer.parseInt(tokens[2]),tokens[3],Double.parseDouble(tokens[4]));
            C.setId(tokens[5]);
            C.setActivity(tokens[6]);
            coaches.add(C);
        }
        scan.close();
        scan = new Scanner(new File("src/project/SLS.csv"));
        while(scan.hasNext())
        {
        	String line = scan.nextLine();
            String[] tokens = line.split(",");
            Supplement_List SL= new Supplement_List((tokens[0]));
          
            LSL.add(SL);
        }
        scan.close();
        
        
        
    }
    public static void SaveData(ArrayList<Client> clients, ArrayList<Employee> employees,ArrayList<Coaches> coaches,ArrayList<Supplement_List>LSL) throws IOException
    {
        FileWriter save = new FileWriter("src/Project/member.csv");
        int counter =0;
        while(counter!= clients.size())
        {
            Client client = clients.get(counter);
            String line = client.getFirstName() +","+client.getLastName()+","+client.getPhoneNum()+","+client.getAddress()+
                    ","+client.getId()+","+client.getMembership().getName()+","+client.getActivity()+","+client.getCoach();
            save.write(line+"\n");
            save.flush();
            counter++;
        }
        save.close();
        save=new FileWriter("src/Project/Emp.csv");
        counter=0;
        while(counter != employees.size())
        {
            Employee e = employees.get(counter);
            String line = e.getFirstName() + "," + e.getLastName()+ "," + e.getPhoneNum()+","+e.getAddress()+","+e.getSalary()+","+e.getId()+","+e.getWorktype();
            save.write(line + "\n");
            save.flush();
            counter++;
        }
        save.close();
        save=new FileWriter("src/Project/Coa.csv");
        counter=0;
        while(counter != coaches.size())
        {
            Coaches C = coaches.get(counter);
            String line = C.getFirstName() + "," + C.getLastName()+ "," + C.getPhoneNum()+","+C.getAddress()+","+C.getSalary()+","+C.getId()+","+C.getActivity();
            save.write(line + "\n");
            save.flush();
            counter++;
        }
        save.close();
        save=new FileWriter("src/Project/SLS.csv");
        counter=0;
        while(counter!= LSL.size())
        {
            Supplement_List SL = LSL.get(counter);
            String line =  SL.get_client_Id();
            save.write(line+"\n");
           
            counter++;
        }
        save.close();
      
    }
}