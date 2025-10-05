package StringPro;
import java.util.Scanner;
public class CountTotalNumber {

	public static void main(String[] args) {
      String Str=new String();
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter String :");
      Str=sc.nextLine();
      int i,count=1;
      for(i=0;i<Str.length();i++)
      {
    	  char c,d;
    	  c=Str.charAt(i);
    	  d=Str.charAt(i+1);
    	  
    	  if(c==' '&& d !=' ')
    		  count=count+1;
      }
      System.out.println("Total Word ="+count);
      

	}

}
