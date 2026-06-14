public class Contact{
	private String personName;
	private String personId;	
	private int personAge ;
	private String mobileNumber; 
	private String gender;
	
	public Contact () {}
	
	public Contact (String personName, String personId, int personAge, String mobileNumber, String gender) {
		setPersonName (personName);
		setPersonId (personId);
		setPersonAge (personAge);
		setMobileNumber (mobileNumber);
		setPersonGender (gender);
	}
	
	public void setPersonName (String personName){
		this.personName = personName;
	}
	public String getPersonName () {
		return personName;
	}
	
	public void setPersonId (String personId){
		this.personId = personId;
	}
	public String getPersonId (){
		return personId;
	}
	
	public void setPersonAge ( int personAge){
		this.personAge = personAge;
	}
	public int getPersonAge (){
		return personAge;
	}
	
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getMobileNumber(){
		return mobileNumber;
	}
	
	public void setPersonGender (String gender){
		this.gender = gender;
	}
	public String getPersonGender (){
		return gender;
	}
	
	public void showDetails (){
		System.out.println("\nName: " +personName);
		System.out.println("ID: " +personId);
		System.out.println("Age: " +personAge);
		System.out.println("Mobile Number: " +mobileNumber);
		System.out.println("Gender: " +gender + "\n");
	}
}