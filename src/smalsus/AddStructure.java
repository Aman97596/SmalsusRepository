package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddStructure {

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
	 
		
		
	}

}
