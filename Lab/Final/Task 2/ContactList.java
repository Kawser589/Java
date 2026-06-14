public class ContactList{
	private Contact contacts[];
	public ContactList (){
		contacts = new Contact[100];
	}
	public ContactList (int size){
		contacts = new Contact[size];
	}
	public void insert (Contact c){
		boolean flag = false;
		for(int i = 0; i < contacts.length; i ++){
			if (contacts[i] == null){
				contacts[i] = c;
				flag = true;
				break;
			}
		}
		if(flag){
			System.out.println("\nNew Contact Add Succeed...\n\n");
		}
		else{
			System.out.println("\nContact adding FAILED!\n\n");
		}
	}
	public Contact getByPersonId(String personId){
		Contact c = null;
		for (int i = 0; i < contacts.length; i ++){
			if(contacts[i] != null){
				if (contacts[i].getPersonId().equals(personId)){
					 c = contacts[i];
					 break;
				}
			}
		}
		return c;
	}
	public Contact getByPersonName(String personName){
		Contact c = null;
		for (int i = 0; i < contacts.length; i ++){
			if(contacts[i] != null){
				if (contacts[i].getPersonName().equals(personName)){
					 c = contacts[i];
					 break;
				}
			}
		}
		return c;
	}
	public Contact getByMobileNumber(String mobileNumber){
		Contact c = null;
		for (int i = 0; i < contacts.length; i ++){
			if(contacts[i] != null){
				if (contacts[i].getMobileNumber().equals(mobileNumber)){
					 c = contacts[i];
					 break;
				}
			}
		}
		return c;
	}
	public void remove (String mobileNumber){
		boolean flag = false;
		for (int i = 0; i < contacts.length; i ++){
			if (contacts[i] != null){
				if (contacts[i].getMobileNumber().equals(mobileNumber)){
					contacts[i] = null;
					flag = true;
					break;
				}
			}
		}
		if(flag){
			System.out.println("\nContact Delete Successfull...\n\n");
		}
		else{
			System.out.println("\nNo Contact found!!!\n\n");
		}
	}
	public void showAll(){
		for(int i = 0; i<contacts.length; i++){
			if(contacts[i] != null){
				contacts[i].showDetails();
			}
		}
	}
}			