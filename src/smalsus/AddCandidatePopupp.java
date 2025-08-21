package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddCandidatePopupp {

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
		String TitleOfButton = driver.findElement(By.xpath("//button[@id='myBtn']")).getText();
		System.out.println("Title of Button is - " + TitleOfButton );
	    driver.findElement(By.xpath("//button[@id='myBtn']")).click();
	    
	    driver.findElement(By.xpath("//input[@ng-model='CandidateName']")).sendKeys("Test Candidate");
	    
	    driver.findElement(By.xpath("//input[@ng-model='Experience']")).sendKeys("4");
	    driver.findElement(By.xpath("//input[@ng-model='phonenumber']")).sendKeys("1234567890");
	    Thread.sleep(2000);
	    
	    driver.findElement(By.xpath("//select[@ng-model='Position']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//option[@value='Quality Analyst']")).click();
	    Thread.sleep(2000);
	    WebElement ApplicationDate = driver.findElement(By.xpath("//input[@placeholder='Select Application Date']"));
	    System.out.println("Application Date - " + ApplicationDate.getAttribute("value") );
	    driver.findElement(By.xpath("//input[@placeholder='Enter Email']")).sendKeys("test@gmail.com");
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("(//p)[3]")).sendKeys("Test");
	    driver.findElement(By.xpath("//button[@ng-click='saveData()']")).click();
		Thread.sleep(4000);
		String NewCandidate = driver.findElement(By.xpath("//td[text()=' Test Candidate ']")).getText();
		System.out.println("New Candidate - " +  NewCandidate);
		
		if(NewCandidate.matches("Test Candidate"))
		{
			System.out.println("New Candidate Details is added to the Tool");
		}
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("(//span[@ng-click='updateItem(item)'])[99]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@ng-model='candidate.PhoneNumber']")).clear();
		driver.findElement(By.xpath("//input[@ng-model='candidate.PhoneNumber']")).sendKeys("12345");
		
		driver.findElement(By.xpath("//button[@ng-click='saveFeedback()']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("(//span[@ng-click='deleteformdata(item)'])[99]")).click();
		
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		System.out.println("Test Candidate is deleted from the List");
		
		driver.navigate().refresh();
		

	}

}
