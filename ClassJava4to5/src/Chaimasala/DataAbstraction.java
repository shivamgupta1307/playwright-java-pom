package Chaimasala;

abstract class DataAbstraction {
 
	abstract void shivani(double x);
	
}


class sub1 extends DataAbstraction
{

	
	void shivani(double x) {
		System.out.println("Squre="+(x*x));
		
	}
	
}

class sub2 extends DataAbstraction
{
	void shivani(double x) {
		System.out.println("Squre root="+Math.sqrt(x));
	}
}
class sub3 extends DataAbstraction
{
	void shivani(double x) {
		System.out.println("Cube="+(x*x*x));
	}
}


