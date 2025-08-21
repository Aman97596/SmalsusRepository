package smalsus;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DocumentSearch {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://smalsusinfolabs.sharepoint.com/sites/HHHHQA/SP");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman@SmalsusInfolabs.onmicrosoft.com");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Cus31486");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Actions action = new Actions(driver);
		String parentwindow=driver.getWindowHandle();
		Thread.sleep(2000);
		WebElement Admin = driver.findElement(By.xpath("//span[text()='Admin']"));
		action.moveToElement(Admin).build().perform();
		WebElement CreateTask = driver.findElement(By.xpath("//a[text()='Create Task']"));
		action.moveToElement(CreateTask).click().build().perform();
		Thread.sleep(2000);
		Set<String> allWindowIds = driver.getWindowHandles();
		 for (String windowId : allWindowIds) {
             driver.switchTo().window(windowId);

             if (!windowId.equals(parentwindow)) {
				driver.findElement(By.xpath("//input[@placeholder='Enter task Name']")).sendKeys("Test Task");
		
             WebElement taskURl = driver.findElement(By.xpath("//input[@placeholder='Enter task Url']"));
     		taskURl.sendKeys("https://smalsusinfolabs.sharepoint.com/sites/HHHHQA/SP/SitePages/CreateTask.aspx");
     		
     	driver.findElement(By.xpath("//*[text()='Tasks']")).click();
     	Thread.sleep(2000);
     	driver.findElement(By.xpath("//span[text()='Feedback']")).click();
     	Thread.sleep(2000);
     	driver.findElement(By.xpath("//a[text()='6']")).click();
     	Thread.sleep(2000);
     	driver.findElement(By.xpath("//a[text()='Quick']")).click();
     	Thread.sleep(2000);
     	driver.findElement(By.xpath("//a[text()='ThisWeek']")).click();
		

	}
	}
	}
}
