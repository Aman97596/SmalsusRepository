package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddStatusPopup {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/HR/SitePages/Recruiting-Tool.aspx");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		String Title = driver.getTitle();
		System.out.println("Title of the page is " +  Title);
		Thread.sleep(3000);
		
	
		driver.findElement(By.xpath("//button[@ng-click='CreateNewStatus()']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@ng-model='newStatus']")).sendKeys("Test Status");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@ng-click='AddnewStatusTitle()']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Save'])[7]")).click();
		
		System.out.println("New Status is Added to Add New Status Popup");
		
		
	}

}
