package billing;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DeliveryOrder {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver D;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		D = new ChromeDriver();
		
		D.get("https://erp1.cal4care.com:4002/#/login");
		D.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement logInTab = D.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = D.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = D.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = D.findElement(By.id("send_otp_id"));
		sendOtp.click();
		D.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = D.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		D.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(5000);
		
		WebElement billing = D.findElement(By.xpath("//*[@href='#/bing--']"));
		
		Actions a = new Actions(D);
		a.moveToElement(billing).build().perform();
		
		WebElement deliveryOrder = D.findElement(By.xpath("//*[@href='#/deliveryorder']"));
		deliveryOrder.click();
		Thread.sleep(2000);
		
		WebElement addButtonName = D.findElement(By.xpath("//*[@title='Add New Delivery Order']"));
		
		@SuppressWarnings("deprecation")
		String toolTip = addButtonName.getAttribute("title");
		System.out.println("Add Button Name = "+toolTip);
		
		addButtonName.click();
		Thread.sleep(2000);
		
		WebElement cusName = D.findElement(By.xpath("(//input[@role='combobox'])[10]"));
		cusName.sendKeys("Suganthakumar Testing");
		Thread.sleep(3000);
		
		Select invNo = new Select(D.findElement(By.id("invoice_number")));
		invNo.selectByIndex(2);
		
		Select warrenty = new Select(D.findElement(By.id("warranty_type_cbo")));
		warrenty.selectByIndex(2);
		
		WebElement goButton = D.findElement(By.xpath("(//*[contains(text(),'Go>>')])[4]"));
		goButton.click();
		D.navigate().refresh();
		Thread.sleep(3000);
		
		WebElement footer = D.findElement(By.id("footer_2"));
		footer.click();
		
		WebElement selectExtraLogo = D.findElement(By.xpath("(//*[@class='form-check-input mt-4'])[3]"));
		selectExtraLogo.click();
		
		WebElement reMarks = D.findElement(By.id("remarks"));
		reMarks.sendKeys("Automation");
		
		WebElement saveButton = D.findElement(By.xpath("(//*[@data-dismiss='modal'])[955]"));
		saveButton.click();
		
		List<WebElement> noOfRows = D.findElements(By.xpath("//*[@class='ng-star-inserted']"));
		int rows = noOfRows.size();
		System.out.println("No Of Rows = "+ rows);
		
		String pageName = D.getTitle();
		System.out.println("Page Title = "+pageName);
		
		String pageURL = D.getCurrentUrl();
		System.out.println(pageURL);
		
		
	}

}
