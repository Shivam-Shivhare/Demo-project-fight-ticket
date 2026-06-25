package stepdef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjectpackage.Pageclass1;

public class stepdefclass {
	
	public WebDriver driver;
	public Pageclass1 pg;
	
	
	@Given("user launches the Chrome browser")
	public void user_launches_the_chrome_browser() {
		driver=new ChromeDriver();
		pg=new Pageclass1(driver);  
	}

	@When("user opens the URL {string}")
	public void user_opens_the_url(String url) {
	    driver.get(url);
	}
	@When("user handles the popup")
	public void user_handles_the_popup() throws InterruptedException {
	    pg.popup1();
	    
	}

	@When("user enters the origin city")
	public void user_enters_the_origin_city() throws InterruptedException {
	   pg.origincity1(); 
	}

	@When("user selects the origin city from the suggestion list")
	public void user_selects_the_origin_city_from_the_suggestion_list() throws InterruptedException {
	   pg.selectcity1();
	}
	@When("user selects the destination city from the suggestion list")
	public void user_selects_the_destination_city_from_the_suggestion_list() throws InterruptedException {
	   pg.selecttocity1();
	}

	@When("user selects travel date {string}  {string}")
	public void user_selects_travel_date(String expMon, String expdate) throws InterruptedException {
	      pg.calender1(expMon, expdate);
	}

	@When("user clicks on the Add Traveller button")
	public void user_clicks_on_the_add_traveller_button() throws InterruptedException {
	   pg.addtraveller1();
	}

	@When("user adds traveller details")
	public void user_adds_traveller_details() throws InterruptedException {
	   pg.selecttraveller1();
	}

	@Then("user clicks on the Search button")
	public void user_clicks_on_the_search_button() throws InterruptedException {
	   pg.searchbutton1();
	}
	
	@When("select train option")
	public void select_train_option() throws InterruptedException 
	{
	    pg.select_train_option();
		
	}
	
	@When("user enters the Enter origin city")
	public void user_enters_the_enter_origin_city() throws InterruptedException {
		
	    pg.user_enters_the_enter_origin_city1();
	}

	@When("user selects the Enter origin city from the suggestion list")
	public void user_selects_the_enter_origin_city_from_the_suggestion_list() throws InterruptedException {
		
	   pg.user_selects_the_enter_origin_city_from_the_suggestion_list1();
	}

	@When("user enters the Enter destination city")
	public void user_enters_the_enter_destination_city() throws InterruptedException {
		
		pg.user_enters_the_enter_destination_city();
	    
	}
	@When("user selects the Enter destination city from the suggestion list")
	public void user_selects_the_enter_destination_city_from_the_suggestion_list() throws InterruptedException {
		
	  pg.user_selects_the_enter_destination_city_from_the_suggestion_list();
	}


}
