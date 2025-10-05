package NikkuJava;

public class TypeConversion {

	public static void main(String[] args) {
		String s="123";
		String s1="456";
		int s2=Integer.parseInt(s)+Integer.parseInt(s1);
		s="12.34";
		s1="45.6";
		float s3=Float.parseFloat(s)+Float.parseFloat(s1);
		System.out.println(s2+""+s3);

	}

}
