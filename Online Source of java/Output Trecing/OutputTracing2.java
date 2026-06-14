public class OutputTracing2{
public static void main(String[] args) {
String joss = " Khaia pani khao";
String[] khana = {"Muri", "Pizza", "Fuchka", "Falooda"};
int[] pina = {2, 1, 0, 3};
String taka = "";
String faka = new String("Fuchka");
System.out.println(faka == khana[2]);
if(taka.isEmpty()){
for(int i = 0; i < khana.length; i++){
System.out.print(khana[pina[i]] + " " + khana[i].length() + " ");
}
System.out.println(joss);
System.out.println(joss.substring(2, 9));
}
System.out.println(joss.compareTo(faka));
if(faka.equals(khana[2])){
for(int i = 0; i < khana.length; i++){
System.out.print(khana[i].toLowerCase() + " ");
} System.out.println();
System.out.println(joss.substring(5));
}
System.out.println(khana[3].indexOf('o'));
System.out.println(faka.charAt(2));
System.out.println(khana[0] + joss); } 
}