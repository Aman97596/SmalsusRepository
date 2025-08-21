package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CleanUpTool {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shareweb.ch/site/Joint/Admin/Pages/Manage/TestContact-Delete-Tool.aspx");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='eMail / email']")).sendKeys("team@hochhuth-consulting.de");
		driver.findElement(By.xpath("//input[@value='Next']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Ddlgn2021@");
		driver.findElement(By.xpath("//input[@value='Sign in']")).click();
		
		Thread.sleep(10000);
		
	    driver.findElement(By.xpath("(//input[@placeholder='Title'])[3]")).sendKeys("test");	
	}

}
