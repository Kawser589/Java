public class Start {
	public static void main (String[] args) {
		Contact c1 = new Contact ("Ayan", "23-54059-3", 21, "01407786519", 'M');
		Contact c2 = new Contact ("Habiba", "23-5XX46-3", 20, "01780603292", 'F');
		Contact c3 = new Contact ("Kawser", "23-53048-3", 22, "01890570938", 'M');
		Contact c4 = new Contact ("Sohali", "XX-xxxxx-X", 18, "01661901615", 'F');
		
		c1.showDetails();
		c1.showOperator();
		
		c2.showDetails();
		c2.showOperator();
		
		c3.showDetails();
		c3.showOperator();
		
		c4.showDetails();
		c4.showOperator();
	}
		
}