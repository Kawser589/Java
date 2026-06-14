import java.util.Scanner;
public class Start{
	public static void main(String[] args){
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
		
		Student s1 = new Student();
		
		String name = scStr.nextLine();
		s1.setName(name);
		s1.setId(scStr.nextLine());
		s1.setAge(scNum.nextInt());
		s1.setCgpa(scNum.nextFloat());
		
		s1.showDetails();
		
		String name1 = scStr.nextLine();
		String id = scStr.nextLine();
		int age = scNum.nextInt();
		float cgpa = scNum.nextFloat();
		
		Student s2 = new Student(name1,id,age,cgpa);
		s2.showDetails();
		
		
		Student s3 = new Student(scStr.nextLine(),scStr.nextLine(),
								scNum.nextInt(),scNum.nextFloat());
		s3.showDetails();
		
	}
}