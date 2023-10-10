package utilitiy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class PageBase {
	protected WebDriver driver;
	protected PageFactory pageFactory;
	 public PageBase(WebDriver driver, PageFactory pageFactory) {
	        this.driver = driver;
	        this.pageFactory = pageFactory;
	    }
	
	
	public void clickElement(String loc) 
	{
		driver.findElement(By.xpath(loc)).click();
	}
	
	public void enterValue(String loc, String data) 
	{
		driver.findElement(By.xpath(loc)).sendKeys(data);
	}
	
	public void findByXpath(String loc) 
	{
		driver.findElement(By.xpath(loc));
	}
	
	public void switchtoChild() 
	{
		
	}
	
	public void waitforClick(String loc, int sec ) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(loc)));
	}
	
	public PageBase loginURL(String URL)
	{
		driver.get(URL);
		return this;
	}
}
