package StringJava;

public class String_second {

	public static void main(String[] args) {
	  String s1="shiva concept solution";
	  char arr[]= {'s','h','i','v','a','m',' ','g','u','p','t','a'};
	 String s2=new String(arr);
	  int len;
	  len=s1.length();
	  
	  
	  System.out.println("String is "+s1);
	  System.out.println("String is length "+len);
	  for(int i=0;i<len;i++)
	  {
		  System.out.println(s1.charAt(i));
		  
	  }
	  System.out.println("String is uppercase ="+s1 .toUpperCase());
	  System.out.println("String is Lowercase ="+s1.toLowerCase());
	  System.out.println(arr);
	  String p=s1.substring(0,22);
	  String q=s2.substring(0,12);
	  System.out.println(p+q);
	  
	 if(s1==s2)
		 System.out.println("String is aqual");
	 else
		 System.out.println("String is not aqual");
	 s1=s1+s2;
	 System.out.println(s1);
	
	}
}
