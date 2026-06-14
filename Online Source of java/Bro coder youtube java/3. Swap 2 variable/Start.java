public class Start {
	public static void main (String [] args) {
		String x = "Water";
		String y = "Cool-Aid";
		System.out.println("Before swap x = " +x);
		System.out.println("Before swap y = " +y);
		
		String temp;
		temp = x;
		x = y;
		y = temp;
		
		System.out.println("After Swap x = " +x);
		System.out.println("After Swap y = " +y);
		
	}
}