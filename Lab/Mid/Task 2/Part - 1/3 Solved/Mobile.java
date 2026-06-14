public class Mobile {
	private String mobileOwnerName;
	private String mobileNumber;
	private double mobileBalance;
	private String mobileOSName;
	private boolean lock;
	
	public Mobile () {}
	
	public Mobile (String mobileOwnerName, String mobileNumber, double mobileBalance, String mobileOSName, boolean lock){
		setName (mobileOwnerName);
		setMNumber (mobileNumber);
		setMBalance (mobileBalance);
		setMOSName (mobileOSName);
		setLock (lock);
	}
	
	public void setName (String mobileOwnerName){
		this.mobileOwnerName = mobileOwnerName;
	}
	public String getName (){
		return mobileOwnerName;
	}
	
	public void setMNumber (String mobileNumber){
		this.mobileNumber = mobileNumber;
	}
	public String getMNumber (){
		return mobileNumber;
	}
	
	public void setMBalance (double mobileBalance){
		this.mobileBalance = mobileBalance;
	}
	public double getMBalance (){
		return mobileBalance;
	}
	
	public void setMOSName (String mobileOSName){
		this.mobileOSName = mobileOSName;
	}
	public String getMOSName (){
		return mobileOSName;
	}
	
	public void setLock(boolean lock){
		this.lock = lock;
	}
	public boolean getLock(){
		return lock;
	}
	
	public void showDetails(){
		if(lock == false){
			System.out.println("Mobile owner name: " +mobileOwnerName );
			System.out.println("SIM number: " +mobileNumber );
			System.out.println("Mobile balance: " +mobileBalance );
			System.out.println("Mobile Operating System: " +mobileOSName );
		}
		else{
			System.out.println ("Your phone is Locked.");
		}
	}
	public void recharge(int amount){
		if(lock == false){
			mobileBalance += amount;
            System.out.println("Recharged amount: " + amount);
            System.out.println("Updated balance: " + mobileBalance);
		}
		else{
			System.out.println ("Please unlock to recharge & -");
		}
	}
	public float adjustAfterCall (float timeDuration, float costPerMinute){
		if (lock == false){
		float cost = timeDuration * costPerMinute;
            mobileBalance -= cost;
            System.out.println("Call duration: " + timeDuration + " minutes");
            System.out.println("Call cost: " + cost);
            System.out.println("Updated balance: " + mobileBalance);
			System.out.println("\n");
            return cost;
        } 
		else {
            System.out.print("call.\n\n");
            return 0;
        }
	}	
}