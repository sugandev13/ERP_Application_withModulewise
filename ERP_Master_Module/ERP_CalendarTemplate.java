package ERP_Master_Module;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ERP_CalendarTemplate {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
		WebDriver c;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		c = new ChromeDriver();
		
		c.get("https://erp1.cal4care.com:4002/#/login");
		c.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement logInTab = c.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = c.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = c.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = c.findElement(By.id("send_otp_id"));
		sendOtp.click();
		c.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = c.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		c.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement toolTip = c.findElement(By.xpath("//*[@title='Add New Quotation']"));
		
		@SuppressWarnings("deprecation")
		String takeToolTip = toolTip.getAttribute("title");
		System.out.println("The ToolTip = "+takeToolTip);
		
		WebElement Masters = c.findElement(By.xpath("//*[@href='#/custom--']"));
		//Masters.click();
		
		Actions a = new Actions(c);
		a.moveToElement(Masters).build().perform();
		
		WebElement CT = c.findElement(By.xpath("//*[@href='#/calendarTemplate']"));
		a.moveToElement(CT).build().perform();
		CT.click();
		c.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String pageName = c.getTitle();
		System.out.println("The Page Title = "+pageName);
		
		WebElement clickAdd = c.findElement(By.xpath("//*[@title='Add New']"));
		clickAdd.click();
		Thread.sleep(3000);
		
		JavascriptExecutor js = (JavascriptExecutor)c;
		js.executeScript("window.scrollBy(0,1500)");
		
		WebElement saveButton = c.findElement(By.xpath("(//*[@class='btn btn-save'])[1]"));
		saveButton.click();
		
		js.executeScript("window.scrollBy(0,-1500)");
		
		WebElement calendarName = c.findElement(By.id("calendarName"));
		calendarName.sendKeys("Test Calendar Name Automation");
		
		WebElement shortName = c.findElement(By.id("short"));
		shortName.sendKeys("Test Short Name");
		
		Select s = new Select( c.findElement(By.id("billerId")));
		s.selectByIndex(5);
		
		WebElement reportToEmail = c.findElement(By.id("reportToEmail"));
		reportToEmail.sendKeys("abcd@cal4care.com");
		
		WebElement calendarTempType = c.findElement(By.id("Public"));
		calendarTempType.click();
		
		Select s1 = new Select( c.findElement(By.xpath("(//*[@name='billerId'])[2]")));
		s1.selectByIndex(7);
		
		WebElement colorCode = c.findElement(By.xpath("//*[@formcontrolname='color_code']"));
		colorCode.sendKeys("#f31212");
		Thread.sleep(5000);
		
		js.executeScript("window.scrollBy(0,500)");
		
		//WebElement supervisorName = c.findElement(By.xpath("(//*[contains(text(),'Supervisor Name ')])[1]"));
		
		WebElement firstCheckBox = c.findElement(By.id("check-grp-cck-4"));
		firstCheckBox.click();
		
		Select s2 = new Select(c.findElement(By.xpath("//*[@formcontrolname='recurring_value']")));
		s2.selectByIndex(5);
		
		js.executeScript("window.scrollBy(0,500)");
		
		WebElement cusName = c.findElement(By.xpath("(//*[@aria-autocomplete='list'])[10]"));
		cusName.sendKeys("ACU (1955) CONTRACT PTE LTD");
		Thread.sleep(2000);
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		
		WebElement taskName = c.findElement(By.xpath("//*[@formcontrolname='work_name']"));
		taskName.sendKeys("Task 123");
		
		//WebElement assignUser = c.findElement(By.xpath("//*[@formcontrolname='assign_user_id']"));
		//assignUser.sendKeys("Task 1");
		
		Select s3 = new Select(c.findElement(By.xpath("//*[@formcontrolname='assign_user_id']")));
		s3.selectByIndex(4);
		
		Select s4 = new Select(c.findElement(By.xpath("//*[@formcontrolname='assign_template_id']")));
		s4.selectByIndex(3);
		Thread.sleep(3000);
		
		WebElement remove = c.findElement(By.xpath("//*[@class='btn btn-danger ng-star-inserted']"));
		remove.click();
		
		saveButton.click();
		Thread.sleep(3000);
		
		// second tab
		String tab = c.getWindowHandle();
		System.out.println(tab);
		
		c.switchTo().newWindow(WindowType.TAB);
		c.get("https://erp1.cal4care.com:4002/#/vendor");
		Thread.sleep(3000);
		
		Set<String>tab2 = c.getWindowHandles();
		
		for (String secondTab : tab2) {
			c.switchTo().window(secondTab);
			Thread.sleep(3000);
		}
		
		String pageTitle = c.getTitle();
		System.out.println(pageTitle);

	}

}
