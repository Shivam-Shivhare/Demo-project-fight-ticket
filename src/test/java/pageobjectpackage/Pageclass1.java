package pageobjectpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.cucumber.java.en.When;

public class Pageclass1 {
	
	WebDriver currentdriver;
	public Pageclass1(WebDriver remotedriver)
	{
		currentdriver=remotedriver;
		PageFactory.initElements(remotedriver,this);
	}
	
	@FindBy(xpath = "//button[@id='closeButton']") WebElement popup;
	@FindBy(xpath = "//p[@data-testid='originId']") WebElement origincity;
	@FindBy(xpath = "//img[@alt='Kolkata']") WebElement selectcity;
	
	@FindBy(xpath = "(//img[@alt='Mumbai'])[2]") WebElement selecttocity;
	@FindBy(xpath = "//p[text()='Departure']") WebElement calender;
	@FindBy(xpath = "//p[text()='1 Traveller,  Economy']") WebElement addtraveller;
	@FindBy(xpath = "(//button[@data-testid='2'])[1]") WebElement selecttraveller;
	@FindBy(xpath = "//button[text()='Search']") WebElement searchbutton;
	
	//-------------------------------------------------------------------------------------------------------
	@FindBy(xpath = "(//p[text()='Trains'])[2]") WebElement train; 
	@FindBy(xpath = "//input[@placeholder='Enter Origin']") WebElement origin;
	@FindBy(xpath= "//p[text()='Shikohabad Jn (SKB)']") WebElement origin1;
	@FindBy(xpath = "//input[@placeholder='Enter Destination']") WebElement origin2;
	@FindBy(xpath = "//p[text()='New Delhi (NDLS)']") WebElement origin3;
	
	
	
	public void popup1() throws InterruptedException
	{
		Thread.sleep(6000);
		currentdriver.switchTo().frame(1);
		popup.click();
		currentdriver.switchTo().defaultContent();
	}
	public void origincity1() throws InterruptedException
	{
		Thread.sleep(3000);
		((JavascriptExecutor) currentdriver).executeScript("arguments[0].click();", origincity);
		//origincity.click();
	}
	public void selectcity1() throws InterruptedException
	{
		Thread.sleep(1000);
		selectcity.click();
	}
	
	public void selecttocity1() throws InterruptedException
	{
		Thread.sleep(1000);
		selecttocity.click();
	}
	public void calender1(String expMon,String expdate) throws InterruptedException
	{
		Thread.sleep(1000);
	//	calender.click();
		
		//currentdriver.findElement(By.xpath("//p[text()='Departure']")).click();
		while(true) {
		
		String actmonth=currentdriver.findElement(By.xpath("//span[@class='react-calendar__navigation__label__labelText react-calendar__navigation__label__labelText--from']")).getText();
		if(actmonth.equals(expMon))
		{
			List<WebElement>l1=currentdriver.findElements(By.xpath("//button[@class='react-calendar__tile react-calendar__month-view__days__day']/abbr"));
			for(WebElement l2:l1)
			{
				String actdate=l2.getText();
				if(actdate.equals(expdate))
				{
					l2.click();
					break;				
				}
			}
				break;
			}	
		
		else
		{
			currentdriver.findElement(By.xpath("//button[@class='react-calendar__navigation__arrow react-calendar__navigation__next-button']")).click();			
		}
		}
	}
	public void addtraveller1() throws InterruptedException
	{
		Thread.sleep(1000);
		addtraveller.click();
	}
	
	public void selecttraveller1() throws InterruptedException
	{
		Thread.sleep(1000);
		selecttraveller.click();
	}
	public void searchbutton1() throws InterruptedException
	{
		Thread.sleep(1000);
		searchbutton.click();
	}
	 
	
	public void select_train_option() throws InterruptedException
	{
		Thread.sleep(1000);
	    train.click();
		
	}
     public void user_enters_the_enter_origin_city1() throws InterruptedException 
     {
    	 Thread.sleep(1000);
    	 origin.click();		
 	    origin.sendKeys("SKB");
 		String s1=origin.getAttribute("placeholder");		
 		System.out.println(s1);
	    
	 }

	
	public void user_selects_the_enter_origin_city_from_the_suggestion_list1() throws InterruptedException {
		Thread.sleep(1000);
		String s11=origin1.getText();
		origin1.click();
		System.out.println(s11);
	   
	}

	
	public void user_enters_the_enter_destination_city() throws InterruptedException {
		Thread.sleep(2000);
		origin2.click();
		 origin2.sendKeys("NDLS");
		String s3=origin2.getAttribute("placeholder");
		System.out.println(s3);
		
	    
	}
	
	public void user_selects_the_enter_destination_city_from_the_suggestion_list() throws InterruptedException {
		Thread.sleep(1000);			
		String s12=origin3.getText();
		origin3.click();
		System.out.println(s12);
	  
	}
	
	

}
