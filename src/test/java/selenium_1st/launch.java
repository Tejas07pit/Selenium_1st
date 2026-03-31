package selenium_1st;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.lang.module.ModuleDescriptor.Builder;
import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v142.performance.Performance;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;



public class launch

{
	WebDriver w;
	public void myfirst()
	{
		//web browser start code
		System.out.println("Enter your choice");
		Scanner sc = new Scanner(System.in);
		String Antivirus = sc.next();
		
		if (Antivirus.equalsIgnoreCase("chrome"))
		{
			w	= new ChromeDriver();
			
		}
		
		if (Antivirus.equalsIgnoreCase("edge"))
		{
			w = new EdgeDriver();
			
		}
		

		//w.manage().window().maximize();
		w.manage().deleteAllCookies();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
			
	}
	
	public void locator()
	{
	w.get("https://demoqa.com/automation-practice-form");
	w.findElement(By.id("firstName")).sendKeys("Tejas");
	w.findElement(By.id("lastName")).sendKeys("done");
}
	
	public void waitExample() throws InterruptedException
	
	{
		w.get("https://www.hyrtutorials.com/p/waits-demo.html");
		w.findElement(By.id("btn1")).click();
		Thread.sleep(6000);
		w.findElement(By.id("txt1")).sendKeys("done");
	}
	
	public void navigationExample()
	{
		w.get("https://https://seleniumpractice.blogspot.com/");
		//w.navigate().to("https://seleniumpractice.blogspot.com/?view=magazine");
		w.navigate().back();
		w.navigate().forward();
		w.navigate().refresh();
	}
	
	
	public void alertExample() throws InterruptedException
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		w.findElement(By.name("enter-name")).sendKeys("Tejas");
		w.findElement(By.cssSelector("#confirmbtn")).click();
		Thread.sleep(3000);
		Alert a = w.switchTo().alert();
		String text = a.getText();
		System.out.println(text);
		
		a.accept();
		
	}
	public void terminate()
	
	{
		w.close();
		//w.quit();
	}
	
	public void robotpractic() throws AWTException, InterruptedException
	
	{
		w.get("https://www.foundit.in/creat_account");
		w.findElement(By.xpath("//div[contains(text(),'Upload Resume')]")).click();
		Thread.sleep(2000);
		//w.findElement(By.xpath("//button[contains(text(),'Or select file to upload')]")).click();
		WebElement button = w.findElement(By.cssSelector("#file-upload"));
		Actions a = new Actions(w);
		a.moveToElement(button).click().build().perform();
		
		
		String mypath = "C:\\Users\\Hp\\Desktop\\aanganwadi.pdf";
		StringSelection Selection = new StringSelection(mypath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(Selection, null);
		
		Thread.sleep(2000);
		Robot robot = new Robot();
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		System.out.println("file uploaded");
				
	}
	
	
	public static void main(String[] args) throws AWTException, InterruptedException
		{
		// TODO Auto-generated method stub
		
		
		launch l = new launch ();
		l.myfirst();
		//l.locator();
		//l.waitExample();
		//l.navigationExample();
		//l.alertExample();
		
		//l.terminate();
		//l.robotpractic();
		
		

	}

}
