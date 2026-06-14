import java.util.Scanner;

public class ContactManagement{
	public static void main (String [] args){
		Scanner scStr = new Scanner(System.in);
		Scanner scNum = new Scanner(System.in);
		// "\n" are used just for a good view in consol...
		ContactList contacts = new ContactList(200);
		System.out.println("=== Welcome to Contact Management System ===");
		while(true){
			System.out.println("\n1. Show Available Contact");
			System.out.println("2. Insert a new Contact");
			System.out.println("3. Show a Contact");
			System.out.println("4. Delete a Contact");
			System.out.println("5. Search a Contact By Name");
			System.out.println("6. Search a Contact By Number");
			System.out.println("7. Update a Contact");
			System.out.println("0. Exit\n");
			
			System.out.print("Enter Option Number: ");
			int option = scNum.nextInt();
			System.out.print("\n");
			if (option == 1){
				
				contacts.showAll();
			}
			if (option == 2){
				System.out.println("**Enter Contact Information**\n");
					System.out.print("Enter Person Name: ");
					String personName = scStr.nextLine();
					System.out.print("Enter Person ID: ");
					String personId = scStr.nextLine();
					System.out.print("Enter Person Age: ");
					int personAge = scNum.nextInt();
					System.out.print("Enter Person Mobile Number: ");
					String mobileNumber = scStr.nextLine();
					System.out.print("Enter Gender: ");
					String gender = scStr.nextLine();
					
					Contact c = new Contact(personName, personId, personAge, mobileNumber, gender);
					contacts.insert(c);
			}
			if (option == 3){
				System.out.print("Enter Person ID to See Details: ");
					String personId = scStr.nextLine();
					Contact c = contacts.getByPersonId(personId);
					if(c != null){
						c.showDetails();
					}
					else{
						System.out.println("\nNo one Found with this ID. Search again..\n");
					}
			}
			if (option == 4){
				System.out.print("Enter Person Mobile Number to remove contact: ");
					String mobileNumber = scStr.nextLine();
					contacts.remove(mobileNumber);
			}
			if (option == 5){
				System.out.print("Enter Person Name to search Contact: ");
				String personName = scStr.nextLine();
				Contact c = contacts.getByPersonName(personName);
				if (c != null ){
					c.showDetails();
				}
				else{
					System.out.println("\nNo one found by this name!\n");
				}
			}
			if (option == 6){
				System.out.print("Enter Person Moblie Number to search Contact: ");
				String mobileNumber = scStr.nextLine();
				Contact c = contacts.getByMobileNumber(mobileNumber);
				if (c != null ){
					c.showDetails();
				}
				else{
					System.out.println("\nNo one found by this number. Search again..\n");
				}
			}
			if(option == 7){
				while(true){
				System.out.println("\t1. Update Name\n\t2.Update Number\n\t0. <- Back");
				
				System.out.print("\tEnter Submenu Number: ");
				int Option = scNum.nextInt();
				
					if(Option == 0){
						break;
					}
					if (Option == 1){		
						System.out.print("Enter Person Old Name to search Contact: ");
						String personName = scStr.nextLine();
						Contact c = contacts.getByPersonName(personName);
						if (c != null ){
							c.showDetails();
							System.out.print("Enter new Name: ");
							personName = scStr.nextLine();
							c.setPersonName(personName);
							System.out.println("\nNew name Update successful..!\n");
							c.showDetails();
						}
						else{
							System.out.println("\nNo one found by this name. Search again.!\n");
						}
						break;
			
					}
					if(Option == 2){
						System.out.print("Enter Person Old Moblie Number to search Contact: ");
						String mobileNumber = scStr.nextLine();
						Contact c = contacts.getByMobileNumber(mobileNumber);
						if (c != null ){
							c.showDetails();
							System.out.print("Enter New Mobile Number to update number: ");
							mobileNumber = scStr.nextLine();
							c.setMobileNumber(mobileNumber);
							System.out.println("\nNew number Update Successful...\n\n");
							c.showDetails();
						}
						else{
							System.out.println("\nNo one found by this number. Search Again!\n\n");
						}
						break;
					}
				}
					
			}
			if (option == 0){
				break;
			}
		}
	}
}				