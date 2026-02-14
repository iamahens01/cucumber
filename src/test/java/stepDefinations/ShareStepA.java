package stepDefinations;

import io.cucumber.java.en.Given;
import sharedData.ShareValue;

public class ShareStepA {
	
	@Given("variable comes here first")
	public void variable_comes_here_first() {
		ShareValue.setObj("COFORGE");
		System.out.println("initial value"+ ShareValue.getCompanyName());
		
		ShareValue.setObj("NIIT");
	}

}
