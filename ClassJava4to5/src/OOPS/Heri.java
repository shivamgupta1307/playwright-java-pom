package OOPS;

public class Heri {

	int a,b;
	void inupt()
	{
		a=20;
		b=10;
	}
}

class L extends Heri
{
	void add()
	{
		System.out.println("Addition="+(a+b));
	}
}
class G extends Heri
{
	void Subtra()
	{
		System.out.println("Subtraction="+(a-b));
	}
}
