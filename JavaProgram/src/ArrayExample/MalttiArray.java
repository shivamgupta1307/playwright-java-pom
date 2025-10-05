package ArrayExample;

public class MalttiArray {

	public static void main(String[] args) {
		int dept,student,marks,tot=0;
		int a[][][]= {{{50,51,52},{60,61,62}},
				      {{70,71,72},{80,81,82}},
				      {{75,76,77},{85,86,87}}};
		for(dept=0;dept<3;dept++)
		{
			System.out.println("Department "+(dept+1)+" ");
			for(student=0;student<2;student++)
			{
				System.out.println("Student "+(student+1)+"marks :");
			for(marks=0;marks<3;marks++)
			{
				System.out.println(a[dept][student][marks]+" ");
				tot +=a[dept][student][marks];
				
			}
			System.out.println("total :"+tot);
			tot=0;
			
		}
			System.out.println();
		}
	}

}
