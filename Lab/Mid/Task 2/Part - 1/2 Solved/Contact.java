public class Contact{
	private String personName;
	private String personId;	
	private int age ;
	private String mobileNumber; 
	private char gender;
	
	public Contact () {}
	
	public Contact (String personName, String personId, int age, String mobileNumber, char gender) {
		setName (personName);
		setId (personId);
		setAge (age);
		setMNumber (mobileNumber);
		setGender (gender);
	}
	
	public void setName (String personName){
		this.personName = personName;
	}
	public String getName () {
		return personName;
	}
	
	public void setId (String personId){
		this.personId = personId;
	}
	public String getId (String personId){
		return personId;
	}
	
	public void setAge ( int age){
		this.age = age;
	}
	public int getAge (){
		return age;
	}
	
	public void setMNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getMNumber(){
		return mobileNumber;
	}
	
	public void setGender (char gender){
		this.gender = gender;
	}
	public char getGender (){
		return gender;
	}
	
	public void showDetails (){
		System.out.println("Name: " +personName);
		System.out.println("ID: " +personId);
		System.out.println("Age: " +age);
		System.out.println("Moble Number: " +mobileNumber);
		System.out.println("Gender: " +gender);
	}
	public void showOperator () {
		if (mobileNumber.charAt(2) == '3' || mobileNumber.charAt(2) == '7'){
			System.out.println("Operator name: Grameenphone");
		}
		else if (mobileNumber.charAt(2) == '4' || mobileNumber.charAt(2) == '9'){
			System.out.println("Operator name: BanglaLink");
		}
		else if (mobileNumber.charAt(2) == '5'){
			System.out.println("Operator name: TeleTalk");
		}
		else if (mobileNumber.charAt(2) == '6'){
			System.out.println("Operator name: Airtel");
		}
		else{
			System.out.println("Operator name: Robi");
		}
	}
	
}