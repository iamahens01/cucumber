package stepDefinations;

import io.cucumber.java.en.When;
import sharedData.ShareValue;

public class ShareStepB {
	@When("variable comes here second")
	public void variable_comes_here_second() {
		System.out.println(ShareValue.getCompanyName());
	}

}
