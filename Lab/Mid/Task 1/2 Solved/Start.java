public class Start {
	public static void main (String [] args){
		Triangle t1 = new Triangle (12, 13, 14);
		t1.showInfo ();
		t1.testTriangle ();
		Triangle t2 = new Triangle ( 5, 5, 5);
		
		t2.showInfo ();
		t2.testTriangle ();
		Triangle t3 = new Triangle ( 3, 5, 3);
		t3.showInfo ();
		t3.testTriangle ();
	}
}