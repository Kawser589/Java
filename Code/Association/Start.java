import java.util.Scanner;
public class Start{
	public static void main(String args[]){
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
		
		StudentList students = new StudentList(100);
		System.out.println("Welcome to Student Management System");
		while(true){
			System.out.println("1. Insert a Student");
			System.out.println("2. Issue Id for Student");
			System.out.println("3. Remove a Student");
			System.out.println("4. Show All Students Information");
			System.out.println("5. Search Student By ID");
			System.out.println("0. Exit");
			
			System.out.print("Enter Option Number:");
			int option = scNum.nextInt();
			if(option==0){break;}
			
			switch(option){
				case 1:
					System.out.println("Enter Student Information");
					System.out.print("Enter Name: ");
					String name = scStr.nextLine();
					System.out.print("Enter Id: ");
					String id = scStr.nextLine();
					System.out.print("Enter Age: ");
					int age = scNum.nextInt();
					System.out.print("Enter Cgpa: ");
					float cgpa = scNum.nextFloat();
					
					Student s = new Student(name,id,age,cgpa);
					students.insert(s);
					
					break;
				case 2:
					System.out.print("Enter Student ID to Issue Id Card: ");
					id = scStr.nextLine();
					Student tempS = students.getById(id);
					if(tempS!=null){
						System.out.print("Id Card No: ");
						int idNo = scNum.nextInt();
						System.out.print("Enter Validity: ");
						String validity = scStr.nextLine();
						System.out.print("Enter Printing Balance: ");
						double balance = scNum.nextFloat();
						
						StudentIdCard idCard = new StudentIdCard(idNo,validity,balance);
						tempS.setIdCard(idCard);
						System.out.println("ID Issued Successfully");
					}
					else{
						System.out.println("No Student with this ID");
					}
					break;
				case 3:
					System.out.print("Enter Student ID Remove: ");
					id = scStr.nextLine();
					students.remove(id);
					break;
				case 4:
					students.showAll();
					break;
				case 5:
					System.out.print("Enter Student ID to Search: ");
					id = scStr.nextLine();
					tempS = students.getById(id);
					if(tempS!=null){
						tempS.showDetails();
					}
					else{
						System.out.println("No Student Found with this ID");
					}
					
					break;
				default:
					System.out.println("Invalid Option, Try Again");
			}
			
		}
		
	}
}