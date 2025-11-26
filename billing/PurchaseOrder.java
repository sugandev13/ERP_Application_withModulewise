package billing;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PurchaseOrder {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
		WebDriver PO;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		PO = new ChromeDriver();
		
		PO.get("https://erp1.cal4care.com:4002/#/login");
		PO.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement logInTab = PO.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = PO.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = PO.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = PO.findElement(By.id("send_otp_id"));
		sendOtp.click();
		PO.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = PO.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		PO.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(5000);
		
		WebElement addName = PO.findElement(By.xpath("//*[@title='Add New Quotation']"));
		
		@SuppressWarnings("deprecation")
		String addButton = addName.getAttribute("title");
		System.out.println(addButton);
		
		WebElement billing = PO.findElement(By.xpath("//*[@href='#/bing--']"));
		
		Actions a = new Actions(PO);
		a.moveToElement(billing).build().perform();
		
		WebElement purchaseOrder = PO.findElement(By.xpath("//*[@href='#/purchaseorder']"));
		purchaseOrder.click();
		Thread.sleep(3000);
		
		List<WebElement> rows = PO.findElements(By.xpath("//tbody[@class='ng-star-inserted']"));
		
		int listCount = rows.size();
		System.out.println("Total Row Count = "+listCount);
		
		WebElement add = PO.findElement(By.xpath("//*[@title='Add New Purchase Order']"));
		add.click();
		
		
		PO.navigate().refresh();
		Thread.sleep(3000);
		
		WebElement vendorName = PO.findElement(By.xpath("(//*[@aria-autocomplete='list'])[10]"));
		vendorName.sendKeys("Test");
		Thread.sleep(3000);
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		/*
		 * WebElement vendorCompany =
		 * PO.findElement(By.xpath("//*[@formcontrolname='vendorCompany']"));
		 * vendorCompany.sendKeys("Check");
		 */
		
		Select curr = new Select(PO.findElement(By.xpath("//*[@formcontrolname='currency']")));
		curr.selectByIndex(4);
		
		WebElement despatchThrough = PO.findElement(By.xpath("//*[@formcontrolname='despatchThrough']"));
		despatchThrough.sendKeys("Check");
		
		WebElement payment = PO.findElement(By.xpath("//*[@formcontrolname='payment']"));
		payment.sendKeys("Cash");
		
		WebElement exchangeRate = PO.findElement(By.xpath("//*[@formcontrolname='exchangeRate']"));
		exchangeRate.sendKeys("138");
		
		WebElement department = PO.findElement(By.xpath("//*[@formcontrolname='department']"));
		department.sendKeys("ERP");
		
		WebElement location = PO.findElement(By.xpath("//*[@formcontrolname='location']"));
		location.sendKeys("CBE");
		
		WebElement pgSubsidiary = PO.findElement(By.xpath("//*[@formcontrolname='pgsubsidiary']"));
		pgSubsidiary.sendKeys("pgSubsidiary");
		
		WebElement left1 = PO.findElement(By.xpath("//*[@formcontrolname='comm_inform_left_1']"));
		left1.sendKeys("Left One");
		
		WebElement left2 = PO.findElement(By.xpath("//*[@formcontrolname='comm_inform_left_2']"));
		left2.sendKeys("Left Two");
		
		WebElement left3 = PO.findElement(By.xpath("//*[@formcontrolname='comm_inform_left_3']"));
		left3.sendKeys("Left Three");
		
		WebElement right1 = PO.findElement(By.xpath("//*[@formcontrolname='comm_inform_right_1']"));
		right1.sendKeys("Right One");
		
		WebElement right2 = PO.findElement(By.xpath("//*[@formcontrolname='comm_inform_right_2']"));
		right2.sendKeys("Right Two");
		
		WebElement right3 = PO.findElement(By.xpath("//*[@formcontrolname='comm_inform_right_3']"));
		right3.sendKeys("Right Three");
		
		WebElement productName = PO.findElement(By.xpath("//*[@formcontrolname='prodName']"));
		productName.sendKeys("Product One");
		
		WebElement quantity = PO.findElement(By.xpath("//*[@formcontrolname='quantity']"));
		quantity.sendKeys("13");
		
		WebElement price = PO.findElement(By.xpath("//*[@formcontrolname='price']"));
		price.sendKeys("13");
		
		WebElement desc = PO.findElement(By.xpath("//*[@formcontrolname='desc']"));
		desc.sendKeys("13 Check");
		
		JavascriptExecutor js = (JavascriptExecutor)PO;
		js.executeScript("window.scrollBy(0,1000)");
		
		WebElement saveButton = PO.findElement(By.xpath("(//*[@class='btn btn-primary'])[74]"));
		saveButton.click();
		
		String pageTitle = PO.getTitle();
		System.out.println("Page Name = "+pageTitle);
		
		String pageURL = PO.getCurrentUrl();
		System.out.println("Page URL = "+pageURL);
		
		System.out.println("Total Row Count = "+listCount);
		
		PO.switchTo().newWindow(WindowType.TAB);
		PO.get(pageURL);
		

	}

}
