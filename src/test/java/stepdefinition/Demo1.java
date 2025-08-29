package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Demo1 {

	WebDriver driver=null;;
	@Given("the login page is opened")
	public void the_login_page_is_opened() {
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.linkText("Log in")).click();
	}
 
	@When("user enters aravind.guggilla57@gmail.com as username")
	public void user_enters_aravind_guggilla57_gmail_com_as_username() {
		driver.findElement(By.id("Email")).sendKeys("aravind.guggilla57@gmail.com");
	}
 
	@When("user enters aravind as password")
	public void user_enters_aravind_as_password() {
		driver.findElement(By.name("Password")).sendKeys("aravind");
	}
 
	@Then("user find the demo webshop application homepage")
	public void user_find_the_demo_webshop_application_homepage() {
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	  driver.findElement(By.cssSelector("a[class='ico-logout']")).click();
	}
 
 
}

