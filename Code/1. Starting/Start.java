public class Start{
	public static void main (String [] args) {
	Student s1 = new Student();
	s1.Name = "Kawser";
	s1.ID = "23-53048-3";
	s1.Age = 22;
	s1.CGPA = 3.57f;
	System.out.println ("Name of the Student: " +s1.Name);
	System.out.println ("ID: " +s1.ID);
	System.out.println ("Age: " +s1.Age);
	System.out.println ("Result: " +s1.CGPA);
	}
}