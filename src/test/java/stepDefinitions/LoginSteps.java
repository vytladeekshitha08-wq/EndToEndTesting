package stepDefinitions;
import hooks.Hooks;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.Login_Pages;
import io.cucumber.java.en.*;
import utils.ExcelReader;

public class LoginSteps {
	WebDriver driver;
           Login_Pages login;
           
           public LoginSteps() {
        	   driver=Hooks.driver;
        	   login=new Login_Pages(driver);
           }
          
       
	@Given("User is on login page")
	public void user_is_on_login_page() {
		driver.get("https://www.facebook.com/");
		
	}

	
	
	@When("user enter valid user_name and password")
	public void user_enter_valid_user_name_and_password() {
		
		
		String[][] data = ExcelReader.getData(
                "src/test/resources/LoginData.xlsx",
                "LoginTestData"
        );
		for (int i = 0; i < data.length; i++) {

            String user_name = data[i][0];
            String password = data[i][1];

            login.enterUserName(user_name);
            login.enterPassword(password);
            login.submitbtn();

            
            driver.get("https://www.facebook.com/");
            //driver.navigate().back(); // reset for next iteration
		}		
	
	}
	@Then("click on Login Button")
	public void click_on_login_button() {
		login.submitbtn();
		
	}

	
}
