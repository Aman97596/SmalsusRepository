package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddPositionsPopup {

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
		
		
		driver.findElement(By.xpath("//button[@ng-click='Addeditskillpopup()']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@ng-click='OpenPositionPopups()']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@ng-model='newPosition'])[2]")).sendKeys("Test Position");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//textarea[@ng-model='JobDescriptionBody'])[2]")).sendKeys("Test Description");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@ng-model='Skill'])[2]")).sendKeys("Test Skill");
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//i[@class='fa fa-plus'])[22]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Save'])[4]")).click();
		
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//button[@ng-click='cancelParentPopup()'])[2]")).click();
		
		System.out.println("Test Position is added to the Add Position Popup");
		driver.navigate().refresh();
		
		Thread.sleep(7000);
		
		driver.findElement(By.xpath("//button[@id='myBtn']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@ng-click='OpenPositionPopup()']")).click();
		

		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@ng-model='newPosition'])")).sendKeys("Test Position1");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//textarea[@ng-model='JobDescriptionBody'])")).sendKeys("Test Description1");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@ng-model='Skill'])")).sendKeys("Test Skill");
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//i[@class='fa fa-plus'])[4]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Save'])[2]")).click();
		
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--cross dark'])[9]")).click();
		
		System.out.println("Test Position1 is  successfully added from Add Candidate Popup");

	}

}
