package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Pages {

	WebDriver driver;

	public Login_Pages (WebDriver driver) {
        this.driver = driver;
    }
	
public void enterUserName(String user_name){
		
		driver.findElement(By.name("email")).sendKeys(user_name);
	}
	
	public void enterPassword(String password)
	{
		driver.findElement(By.name("pass")).sendKeys(password);
		
	}
	public void submitbtn()
	{
		
		driver.findElement(By.xpath("//span[@class='x1lliihq x193iq5w x6ikm8r x10wlt62 xlyipyv xuxw1ft' and text()='Log in']")).click();
		
	}
	
}
