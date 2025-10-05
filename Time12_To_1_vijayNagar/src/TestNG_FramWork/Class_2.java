package TestNG_FramWork;

import org.testng.annotations.DataProvider;

public class Class_2 {
	//step=1
	@DataProvider
	//step=2
	public Object getdata() {
		Object data[][] = new Object[3][4];

		data[0][0] = "pavas";
		data[0][1] = "java";
		data[0][2] = 101;
		data[0][3] =75668188;

		data[1][0] = "Priya";
		data[1][1] = "Python";
		data[1][2] = 102;
		data[1][3] = 75668189;

		data[2][0] = "Sainath";
		data[2][1] = "Software testing";
		data[2][2] = 103;
		data[2][3] = 75668190;

		return data;

	}
	

}
