package stepdefinitions;

import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;

public class DataTableSteps {

	@When("I enter the data for single col mutiple rows")
	public void i_enter_the_data_for_single_col_mutiple_rows(DataTable dataTable) {

		List<String> names = dataTable.asList();
		for (String name : names) {
			System.out.println(name);
		}

	}

	@When("I enter the data for single col mutiple rows using direct list")
	public void i_enter_the_data_for_single_col_mutiple_rows_using_list(List<String> names) {

		for (String name : names) {
			System.out.println(name);
			System.out.println(5/0);
		}

	}

	@When("I enter the data for single row mutiple cols")
	public void i_enter_the_data_for_single_row_mutiple_cols(DataTable dataTable) {

		List<Map<String, String>> myData = dataTable.asMaps(String.class, String.class);
		System.out.println(myData.get(0).get("Name"));
		System.out.println(myData.get(0).get("Age"));
		System.out.println(myData.get(0).get("Email"));
		System.out.println(myData.get(0).get("ID"));
	}

	@When("I enter the data for multiple rows and mutiple cols")
	public void i_enter_the_data_for_multiple_rows_and_mutiple_cols(DataTable dataTable) {

		List<Map<String, String>> myData = dataTable.asMaps(String.class, String.class);
		System.out.println(myData.size());
		for (int i = 0; i < myData.size(); i++) {
			System.out.println(myData.get(i).get("Name"));
			System.out.println(myData.get(i).get("Age"));
			System.out.println(myData.get(i).get("Email"));
			System.out.println(myData.get(i).get("ID"));
		}
	}

}
