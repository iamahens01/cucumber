package stepDefinations;

import java.util.Map;
import java.util.Map.Entry;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class DatatableExStep {
	
	@Given("user is on sign up screen")
	public void user_is_on_sign_up_screen() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("Given");
	}
	@Then("user enter details")
	public void user_enter_details(DataTable dataTable) {
		
		
		Map<String,String> data = dataTable.asMap();
		
		for(Entry<String,String>e:data.entrySet()) {
			System.out.println(e.getKey()+ ":" +e.getValue());
			
		}
	    // Write code here that turns the phrase above into concrete actions
	    // For automatic transformation, change DataTable to one of
	    // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
	    // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
	    // Double, Byte, Short, Long, BigInteger or BigDecimal.
	    //
	    // For other transformations you can register a DataTableType.
	}

}
