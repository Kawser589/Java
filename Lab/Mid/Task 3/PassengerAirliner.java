public class PassengerAirliner extends AirTransporter{
	
	private int passengerCapacity;
	public PassengerAirliner(){
		//super();
		//System.out.println("E - constructor");
	}
	public PassengerAirliner(String manufacturer, double maxAltitude, double maxSpeed,int passengerCapacity){
		super(manufacturer, maxAltitude, maxSpeed) ;
		this.passengerCapacity = passengerCapacity;
	}	
	public void setPassengerCapacity(int passengerCapacity){
		this.passengerCapacity = passengerCapacity;
	}
	public int getPassengerCapacity() {
		return passengerCapacity;
	}
	public void showDetails() {
		super.showDetails();
		System.out.println("Passenger Capacity: " + passengerCapacity);
	}	
}