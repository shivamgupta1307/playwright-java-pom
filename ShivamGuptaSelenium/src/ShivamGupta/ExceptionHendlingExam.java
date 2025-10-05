package ShivamGupta;

public class ExceptionHendlingExam {
	public static void main(String arge[])
	{
		int a=10,b=0,c;
		try
		{
		c=a/b;
		System.out.println(c);
		}
		catch(Exception ex)
		{
			System.out.print(ex.getMessage());
			
		}
		c=a+b;
		System.out.println(c);

}
}
