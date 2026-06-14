public class Start{
	public static void main (String [] args){
		
		Mobile m1 = new Mobile ("Kawser", "01315297479", 15, "Android", false);
		m1.showDetails();
		m1.recharge(100);
		m1.adjustAfterCall(5.40f, 1.2f);
		
		
		Mobile m2 = new Mobile ("Tanvir", "01890570938", 20, "Windows", true);
		m2.showDetails();
		m2.recharge(150);
		m2.adjustAfterCall(10.10f, 1.2f);
		
		
		Mobile m3 = new Mobile ("Ahmmed", "01738694957", 25, "IOS", false);
		m3.showDetails();
		m3.recharge(90);
		m3.adjustAfterCall(9.55f, 1.2f);
		
		
		
		Mobile m4 = new Mobile ("Tahosin", "01945409238", 30, "Android", false);
		m4.showDetails();
		m4.recharge(50);
		m4.adjustAfterCall(11.29f, 1.2f);
		
	}
}