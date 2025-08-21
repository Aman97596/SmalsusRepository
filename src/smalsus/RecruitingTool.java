package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RecruitingTool {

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
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--cross dark'])[12]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@ng-click='CreateNewStatus()']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@ng-model='newStatus']")).sendKeys("Test Status");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@ng-click='AddnewStatusTitle()']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Save'])[7]")).click();
		
		//To Select from Position Filter in All Candidates tab//
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@class='svg__iconbox svg__icon--filter dark']")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"myDropdown1\"]/div[1]/ul/li[11]/div/input")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@ng-click=\"FilterData('Position')\"]")).click();
		
		//To DeSelect from Position Filter in All Candidates tab//
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@ng-show='!PositionFilterCheck']")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"myDropdown1\"]/div[1]/ul/li[11]/div/input")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@ng-click=\"FilterData('Position')\"]")).click();
		

		
		
		
		

	}

}
