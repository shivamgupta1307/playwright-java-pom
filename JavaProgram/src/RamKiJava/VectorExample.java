package RamKiJava;
import java.util.*;
public class VectorExample {

	public static void main(String[] args) {
		StringBuffer st=new StringBuffer();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		//st=sc.nextLine();
         st.append(sc.nextLine());
         st.setCharAt(3, 'u');
         System.out.println(st);
         st.insert(3, "abc");
         System.out.println(st);
         st.setLength(20);
         System.out.println(st);
         
	}

}
