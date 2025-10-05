package Chaimasala;

public interface FiratPro {
	
	final static float pi=3.14f;
	float calculate(float x,float y);
}
class rectangle implements FiratPro
{
	public float calculate(float x, float y) {
		
		return x*y;
	}
	
}
class circle implements FiratPro
{	
	public float calculate(float x, float y) {
		
		return pi*x*y;
	}
	
}
