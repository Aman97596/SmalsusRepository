package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CallNotes {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");	
    WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/Team-Portfolio.aspx");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
 
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
 
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
 
		Thread.sleep(2000);
 
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
 
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
 
	
		
		Thread.sleep(2000);
		WebElement WebElement1 = driver.findElement(By.xpath("//*[@class=\"svg__iconbox svg__icon--burgerMenu\"]"));
		
		Thread.sleep(2000);
		WebElement1.click();
		
		Thread.sleep(2000);
		WebElement CallNotes = driver.findElement(By.xpath("(//*[@Class=\"dropdown-item hreflink\"])[6]"));
		CallNotes.click();
		
		Thread.sleep(2000);
		WebElement TaskName = driver.findElement(By.xpath("//*[@class=\"form-control\"]"));
		TaskName.sendKeys("Test Notes");
		Thread.sleep(2000);
		
		Select SelectSite = new Select(driver.findElement(By.xpath("//select[@placeholder='Select Site']")));
		Thread.sleep(2000);
		SelectSite.selectByValue("HHHH");
		
		
		Thread.sleep(2000);
		WebElement selectUrl = driver.findElement(By.xpath("(//*[@type=\"text\"])[3]"));
		selectUrl.sendKeys("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/Team-Portfolio.aspx");
		
		Thread.sleep(2000);
		WebElement Description = driver.findElement(By.xpath("(//*[@class=\"form-control\"])[5]"));
		Description.sendKeys("Test Description Create Call Notes");
		
		//Add More items
		Thread.sleep(2000);
		WebElement AddMoreItems = driver.findElement(By.xpath("//*[@class=\"btn btnCol btn-primary pull-left\"]"));
		AddMoreItems.click();
		
		
		Thread.sleep(2000);
		//taskName
		WebElement TaskName1 = driver.findElement(By.xpath("(//*[@class=\"form-control\"])[6]"));
		TaskName1.sendKeys("test Notes 2");
		
		Thread.sleep(4000);
		Select SelectSite1 = new Select(driver.findElement(By.xpath("(//select[@placeholder='Select Site'])[2]")));
		Thread.sleep(2000);
		SelectSite1.selectByValue("HHHH");
		
		Thread.sleep(2000);
		WebElement selectUrl2 = driver.findElement(By.xpath("(//input[@type=\"text\"])[6]"));
		selectUrl2.sendKeys("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/Team-Portfolio.aspx");
		
		Thread.sleep(2000);
		WebElement Description1 = driver.findElement(By.xpath("(//*[@class=\"form-control\"])[10]"));
		Description1.sendKeys("Test Description Create Call Notes");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Save']")).click();
		
		WebElement Dashboard = driver.findElement(By.xpath("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/Dashboard.aspx"));
	    Dashboard.click();
	    
	    driver.findElement(By.xpath("//div[text()='Draft Tasks']")).click();
		
	
 

	}

}
