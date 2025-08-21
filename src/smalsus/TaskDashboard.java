package smalsus;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class TaskDashboard {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/TaskDashboard.aspx");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()='Use a different account']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()='aman.munjal@hochhuth-consulting.de']")).click();
		Thread.sleep(2000);
		
		String Title = driver.getTitle();
		System.out.println("Title of the page is " +  Title);
		String Name = driver.findElement(By.xpath("//span[@class='nav__text']")).getText();
		System.out.println(Name);
		String[] arrSplit = Name.split(", ");
	     System.out.println("Name on Dashboard is - " + arrSplit[1]);
	    String AccountHoldername = "Aman Munjal";
	    if(arrSplit[1].contentEquals(AccountHoldername))
	     {
	    	 System.out.println("Name is Verified");
	     }
	    
	    String DayDate = driver.findElement(By.xpath("//div[@class='nav__text text-center']")).getText();
	    System.out.println("Day and Date on DashBoard is - " +  DayDate);
	    
		 // Create object of SimpleDateFormat class and decide the format
		 DateFormat dateFormat = new SimpleDateFormat("dd MMMM");
		
		Date date = new Date();
		Format f = new SimpleDateFormat("EEEE");  
		 String str = f.format(new Date());  
		 //prints day name  
		 System.out.println("Day in System is - " + str); 
		
		
		// Now format the date
		 String date1= dateFormat.format(date);
		 
		 // Print the Date
		 System.out.println("Date in System is - " + date1);
		 
		 if(DayDate.contains(str))
		 {
			 System.out.println("Day is Verified");
		 }
		 if(DayDate.contains(date1))
		 {
			 System.out.println("Date is Verified");
		 }
		 
		 String PlaceholderOfTextBoxToUnAssignTask = driver.findElement(By.xpath("//div[@class='mb-2 nontag text-center drophere nav__text']")).getText();
		 System.out.println("PlaceHolder Value of Text Box to UnAssign a task is - " + PlaceholderOfTextBoxToUnAssignTask );
		 
		 String ListOfTaskCategories = driver.findElement(By.xpath("//ul[@class='nav__list text-center']")).getText();
		 System.out.println("List of task Categories - " + ListOfTaskCategories );
		 
		 String TeamsList = driver.findElement(By.xpath("(//ul[@class='nav__list'])[2]")).getText();
		 System.out.println("List of Teams are - " + TeamsList);
		 
		 Thread.sleep(20000);
		
		 driver.findElement(By.xpath("//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1']")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--arrowRight  float-start me-1'])")).click();
		 Thread.sleep(3000);
		 
		 String HHHHTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[12]")).getText();
		 System.out.println("HHHH Team Member 1- " +  HHHHTeamMember1);
		 
		 String HHHHTeamMember2 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[13]")).getText();
		 System.out.println("HHHH Team Member 2- " +  HHHHTeamMember2);
		 
		 String HHHHTeamMember3 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[14]")).getText();
		 System.out.println("HHHH Team Member 3- " +  HHHHTeamMember3);
		 
		 String HHHHTeamMember4 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[15]")).getText();
		 System.out.println("HHHH Team Member 4- " +  HHHHTeamMember4);
		 
		 String HHHHTeamMember5 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[16]")).getText();
		 System.out.println("HHHH Team Member 5- " +  HHHHTeamMember5);
		 
		 String HHHHTeamMember6= driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[17]")).getText();
		 System.out.println("HHHH Team Member 6- " +  HHHHTeamMember6);
		 
		 String SmalsusLeadTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[19]")).getText();
		 System.out.println("Smalsus Lead Team Member 1- " +  SmalsusLeadTeamMember1);
		 
		 String SmalsusLeadTeamMember2 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[20]")).getText();
		 System.out.println("Smalsus Lead Team Member 2- " +  SmalsusLeadTeamMember2);
		 
		 String SmalsusLeadTeamMember3= driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[21]")).getText();
		 System.out.println("Smalsus Lead Team Member 3- " +  SmalsusLeadTeamMember3);
		 
		 String SeniorDeveloperTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[23]")).getText();
		 System.out.println("Senior Developer Team Member 1- " +  SeniorDeveloperTeamMember1);
		 
		 String SeniorDeveloperTeamMember2 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[24]")).getText();
		 System.out.println("Senior Developer Team Member 2- " +  SeniorDeveloperTeamMember2);
		 
		 String SeniorDeveloperTeamMember3 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[25]")).getText();
		 System.out.println("Senior Developer Team Member 3 - " +  SeniorDeveloperTeamMember3);
		 
		 String SeniorDeveloperTeamMember4 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[26]")).getText();
		 System.out.println("Senior Developer Team Member 4- " +  SeniorDeveloperTeamMember4);
		 
		 String SeniorDeveloperTeamMember5 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[27]")).getText();
		 System.out.println("Senior Developer Team Member 5- " +  SeniorDeveloperTeamMember5);
		 
		 String JuniorDeveloperTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[29]")).getText();
		 System.out.println("Junior Developer Team Member 1- " +  JuniorDeveloperTeamMember1);
		 
		 String JuniorDeveloperTeamMember2 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[30]")).getText();
		 System.out.println("Junior Developer Team Member 2- " +  JuniorDeveloperTeamMember2);
		 
		 String JuniorDeveloperTeamMember3 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[31]")).getText();
		 System.out.println("Junior Developer Team Member 3 - " +  JuniorDeveloperTeamMember3);
		 
		 String JuniorDeveloperTeamMember4 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[32]")).getText();
		 System.out.println("Junior Developer Team Member 4- " +  JuniorDeveloperTeamMember4);
		 
		 String JuniorDeveloperTeamMember5 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[33]")).getText();
		 System.out.println("Junior Developer Team Member 5- " +  JuniorDeveloperTeamMember5);
		 
		 String JuniorDeveloperTeamMember6 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[34]")).getText();
		 System.out.println("Junior Developer Team Member 6- " +  JuniorDeveloperTeamMember6);
		 
		 String JuniorDeveloperTeamMember7 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[35]")).getText();
		 System.out.println("Junior Developer Team Member 7- " +  JuniorDeveloperTeamMember7);
		 
		 String JuniorDeveloperTeamMember8 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[36]")).getText();
		 System.out.println("Junior Developer Team Member 8 - " +  JuniorDeveloperTeamMember8);
		 
		 String JuniorDeveloperTeamMember9 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[37]")).getText();
		 System.out.println("Junior Developer Team Member 9- " +  JuniorDeveloperTeamMember9);
		 
		 String JuniorDeveloperTeamMember10 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[38]")).getText();
		 System.out.println("Junior Developer Team Member 10- " +  JuniorDeveloperTeamMember10);
		 
		 String JuniorDeveloperTeamMember11 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[39]")).getText();
		 System.out.println("Junior Developer Team Member 11- " +  JuniorDeveloperTeamMember11);
		 
		 String JuniorDeveloperTeamMember12 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[40]")).getText();
		 System.out.println("Junior Developer Team Member 12- " +  JuniorDeveloperTeamMember12);
		 
		 String JuniorDeveloperTeamMember13 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[41]")).getText();
		 System.out.println("Junior Developer Team Member 13 - " +  JuniorDeveloperTeamMember13);
		 
		 String JuniorDeveloperTeamMember14 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[42]")).getText();
		 System.out.println("Junior Developer Team Member 14- " +  JuniorDeveloperTeamMember14);
		 
		 String JuniorDeveloperTeamMember15 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[43]")).getText();
		 System.out.println("Junior Developer Team Member 15- " +  JuniorDeveloperTeamMember15);
		 
		 String JuniorDeveloperTeamMember16 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[44]")).getText();
		 System.out.println("Junior Developer Team Member 16- " +  JuniorDeveloperTeamMember16);
		 
		 String JuniorDeveloperTeamMember17 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[45]")).getText();
		 System.out.println("Junior Developer Team Member 17- " +  JuniorDeveloperTeamMember17);
		 
		 String JuniorDeveloperTeamMember18 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[46]")).getText();
		 System.out.println("Junior Developer Team Member 18- " +  JuniorDeveloperTeamMember18);
		 
		 
		 String DesignTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[48]")).getText();
		 System.out.println("Design Team Member 1- " +  DesignTeamMember1);
		 
		 String DesignTeamMember2 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[49]")).getText();
		 System.out.println("Design Team Member 2 - " +  DesignTeamMember2);
		 
		 String DesignTeamMember3 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[50]")).getText();
		 System.out.println("Design Team Member 3- " +  DesignTeamMember3);
		 
		
		 
		 String QATeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[52]")).getText();
		 System.out.println("QA Team Member 1- " +  QATeamMember1);
		 
		 String QATeamMember2= driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[53]")).getText();
		 System.out.println("QA Team Member 2 - " +  QATeamMember2);
		 
		 String QATeamMember3= driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[54]")).getText();
		 System.out.println("QA Team Member 3- " +  QATeamMember3);
		 
		 String QATeamMember4 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[55]")).getText();
		 System.out.println("QA Team Member 4- " +  QATeamMember4);
		 
		 String QATeamMember5 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[56]")).getText();
		 System.out.println("QA Team Member 5- " +  QATeamMember5);
		 
		
		 String ExternalStaffTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[58]")).getText();
		 System.out.println("External Staff  Team Member 1- " +  ExternalStaffTeamMember1);
		 
		 String ExternalStaffTeamMember2 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[59]")).getText();
		 System.out.println("External Staff  Team Member 2- " +  ExternalStaffTeamMember2);
		 
		 String ExternalStaffTeamMember3 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[60]")).getText();
		 System.out.println("External Staff  Team Member 3- " +  ExternalStaffTeamMember3);
		 
		 String ExternalStaffTeamMember4 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[61]")).getText();
		 System.out.println("External Staff  Team Member 4- " +  ExternalStaffTeamMember4);
		 
		 
		 String ExTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[63]")).getText();
		 System.out.println("Ex Team Member 1- " +  ExTeamMember1);
		 
		 String ExTeamMember2= driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[64]")).getText();
		 System.out.println("Ex Team Member 2 - " +  ExTeamMember2);
		 
		 String ExTeamMember3= driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[65]")).getText();
		 System.out.println("Ex Team Member 3- " +  ExTeamMember3);
		 
		 String ExTeamMember4 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[66]")).getText();
		 System.out.println("Ex Team Member 4- " +  ExTeamMember4);
		 
		 String ExTeamMember5 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[67]")).getText();
		 System.out.println("Ex Team Member 5- " +  ExTeamMember5);
		 
		 String ExTeamMember6 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[68]")).getText();
		 System.out.println("Ex Team Member 6 - " +  ExTeamMember6);
		 
		 String ExTeamMember7 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[69]")).getText();
		 System.out.println("Ex Team Member 7- " +  ExTeamMember7);
		 
		 String ExTeamMember8 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[70]")).getText();
		 System.out.println("Ex Team Member 8- " +  ExTeamMember8);
		 
		 String MobileTeamMember1 = driver.findElement(By.xpath("(//li[@id='DefaultViewSelectId'])[72]")).getText();
		 System.out.println("Mobile Team Member 1- " +  MobileTeamMember1);
		 
		
		
		 
		 
		 
		 
		 
		 String TodaysWorkingTasks = driver.findElement(By.xpath("//summary")).getText();
		 System.out.println("Todays Working Tasks - " + TodaysWorkingTasks);
		 
		 String WorkingThisWeekTasks = driver.findElement(By.xpath("(//summary)[2]")).getText();
		 System.out.println("Working This Week Tasks - " + WorkingThisWeekTasks);
		 
		 String ImmediateTasks = driver.findElement(By.xpath("(//summary)[3]")).getText();
		 System.out.println("Immediate Tasks - " + ImmediateTasks);
		 
		 String BottleNeckTasks = driver.findElement(By.xpath("(//summary)[4]")).getText();
		 System.out.println("BottleNeck Tasks - " + BottleNeckTasks);
		 
		 String AssignedTasks = driver.findElement(By.xpath("(//summary)[5]")).getText();
		 System.out.println("Assigned Tasks - " + AssignedTasks);
		 
		 Thread.sleep(3000);
		 
		 String ThisWeekTimeEntry = driver.findElement(By.xpath("(//summary)[6]")).getText();
		 System.out.println("This Week Time Entry - " + ThisWeekTimeEntry);
		 
		 Thread.sleep(2000);
		 
		 driver.findElement(By.xpath("(//summary)[2]")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("(//summary)[3]")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("(//summary)[4]")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("(//summary)[5]")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("(//summary)[6]")).click();
		 
		 
		 }

}
