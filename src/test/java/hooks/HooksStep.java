package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksStep {
	
	@Before
	public void setUpA() {
		System.out.println("i will run first");
	}
	
	@After
	public void setUpB() {
		System.out.println("i will run in the end");
	}
	

}
