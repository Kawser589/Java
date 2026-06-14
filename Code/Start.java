import java.util.Scanner;
public class Start{
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		float cgpas[] = new float[size];
		System.out.print("Enter CGPA'S:");
		for(int i=0;i<cgpas.length;i++){
			cgpas[i] = sc.nextFloat();
		}
		
		System.out.println("CGPA'S Provided by the User:");
		for(int i=0;i<cgpas.length;i++){
			System.out.println(cgpas[i]);
		}
		
		int max = 0;
		int min = 0;
		float totalCgpa=0;
		
		for(int i=0;i<cgpas.length;i++){
			totalCgpa += cgpas[i];
			if(cgpas[max]<cgpas[i]){
				max = i;
			}
			if(cgpas[min]>cgpas[i]){
				min = i;
			}
		}
		float avg = totalCgpa/cgpas.length;
		System.out.println("Avg Cgpa: "+avg);
		System.out.println("Max Cgpa: "+cgpas[max]+" at index:"+max);
		System.out.println("Min Cgpa: "+cgpas[min]+" at index:"+min);
		
	}
}