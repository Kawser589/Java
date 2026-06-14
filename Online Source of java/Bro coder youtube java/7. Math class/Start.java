public class Start {
	public static void main(String [] args){
		double x = 3.14;
		double y = -7;
		
		double z = Math.max(x, y);
		double z2 = Math.min(x, y);
		double z3 = Math.abs(y);
		double z4 = Math.sqrt(x);
		double z5 = Math.round(x); // round = only decimal portion
		double z6 = Math.ceil(x); // ceil = add all the portion to reach the next integer
		double z7 = Math.floor(x); // ceil = subtitute all the portion after (.)
		
		
		
		
		System.out.println ("Max: " + z);
		System.out.println ("Min: " + z2);
		System.out.println ("Absulate value: " + z3);
		System.out.println ("Squre root: " + z4);
		System.out.println ("Round value: " + z5);
		System.out.println ("Ceil value: " + z6);
		System.out.println ("Floor value: " + z7);
	}
}