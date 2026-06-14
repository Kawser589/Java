public class Start{
	public static void main(String[] args){
		
		String s1 = "xyzSasaasdasd@2-----fsdfsdfsdf---------2#sasdABCDCE007";
		
		System.out.println(s1.length());
		System.out.println(s1.charAt( (s1.length()-1)/2 )); //index start from 0 -> length-1
		System.out.println(s1.indexOf('C'));//returns the indexOf the first macthing element
		System.out.println(s1.indexOf('X'));
		
		System.out.println( s1.substring( s1.length()-3 , s1.length()).equals("007") );
		
		
		
		//System.out.println(s1.substring( s1.indexOf('@')+1 , s1.indexOf('#') ));
		System.out.println(s1.substring( 1 , 3 ));
		
		System.out.println(s1.startsWith("xyz"));
		
		String s2 = "AbCdEfGh";
		System.out.println(s2);
		System.out.println(s2.toUpperCase());
		System.out.println(s2.toLowerCase());
		System.out.println(s2);
		
		
		
		
		String s3 = "abc";
		String s4 = "ABC";
		System.out.println(s4.compareTo(s3));
		
	}
}