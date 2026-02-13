package BeforeAfterTest3;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class6 {
	
	@BeforeTest  //This is executed before every test module in testing.xml file
	public void ClassBefore1()
	{
		System.out.println("This is executed before every test module2 in testing.xml file");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void ClassSix()  //Test6
	{
		System.out.println("This is BeforeAfter test6 of class six");
	}
}
