public class Triangle {
	
		private int x;
		private int y;
		private int z;
		
		public void Triangle () {}
		
		public void setX (int x) {
			if ( x >= 0 ){
				this.x = x;
			}
			else {
				System.out.println("Invalid input for X ");
			}
		}
		public int getX (){
			return x;
		}
		public void setY (int y) {
			if ( y >= 0 ){
				this.y = y;
			}
			else {
			System.out.println("Invalid input for Y ");
			}
		}
		public int getY (){
			return y;
		}
		public void setZ (int z){
			if ( z >= 0){
				this.z = z;
			}
			else {
				System.out.println ("Invalid input for Z ");
			}
		}
		public int getZ (){
			return z;
		}
		
		public Triangle (int x, int y, int z){
			setX (x);
			setY (y);
			setZ (z);
		}
		public void testTriangle (){
			if ( x==y && y==z){
				System.out.println("This is a Equilateral Triangle");
			}
			else if ( x!=y && y!=z && z!=x){
				System.out.println("This is a Scalene Triangle");
			}
			else{
				System.out.println("This is a Isosceles Triangle");
			}
			System.out.println("-----------------------------");
		}
		public void showInfo (){
			System.out.println("X = " +x);
			System.out.println("Y = " +y);
			System.out.println("Z = " +z);
			
		}
}
				
			