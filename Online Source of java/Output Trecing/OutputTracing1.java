public class OutputTracing1 {
public static void main(String[] args) {
	int[] hi = {2, 7, 9, 4};
	String cat = "Meaow Meaow";
	int[] hello = {1, 6, 3, 8};
	char as = 'c';
	int[][] bye= {hi, hello};
	int m = 0;
	for(int j = 0; j < 2; j++){
	for (int i = 0; i < 4; i++){
	System.out.print(bye[j][i] + " ");
	if(hello[i] % 3 == 0){
	m += hi[i];
	System.out.println(as += 2);
	}
	}
}
	if(m % 2 == 0){
	System.out.println(cat + as);
	}
	}
}