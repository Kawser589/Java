public class CargoAirliner extends AirTransporter{
	private int maxCargoWeight;
	public CargoAirliner(){
		//super();
		//System.out.println("E- constructor");
	}
	public CargoAirliner(String manufacturer, double maxAltitude, double maxSpeed,int maxCargoWeight){
		super(manufacturer, maxAltitude, maxSpeed);
		this.maxCargoWeight = maxCargoWeight;
	}
		
	public void setmaxCargoWeight(int maxCargoWeight){
		this.maxCargoWeight = maxCargoWeight;
	}
	public int getmaxCargoWeight(){
			return maxCargoWeight;
	}
	public void showDetails(){
		super.showDetails();
		System.out.println("Max Weight Capacity: " + maxCargoWeight +" KG");
	}	
}