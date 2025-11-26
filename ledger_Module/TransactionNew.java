package ledger_Module;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TransactionNew {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
		WebDriver T;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		T = new ChromeDriver();
		
		T.get("https://erp1.cal4care.com:4002/#/login");
		T.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement logInTab = T.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = T.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = T.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = T.findElement(By.id("send_otp_id"));
		sendOtp.click();
		T.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = T.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		T.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		
		WebElement transactionNew = T.findElement(By.xpath("(//*[@href='#/transactionnew'])[1]"));
		//transactionNew.click();
		
		Actions a = new Actions(T);
		a.moveToElement(transactionNew).build().perform();
		Thread.sleep(2000);
		
		WebElement TN = T.findElement(By.xpath("(//*[@href='#/transactionnew'])[2]"));
		TN.click();
		Thread.sleep(2000);
		
		WebElement add = T.findElement(By.xpath("//*[@title='Add New Transaction']"));
		
		@SuppressWarnings("deprecation")
		String add1 = add.getAttribute("title");
		System.out.println(add1);
		
		add.click();
		Thread.sleep(3000);
		
		Select billerName = new Select(T.findElement(By.id("biller_name8")));
		billerName.selectByIndex(4);
		
		Select priority = new Select(T.findElement(By.id("priority")));
		priority.selectByIndex(2);
		Thread.sleep(2000);
		
		Select vendor = new Select(T.findElement(By.id("vendorName")));
		vendor.selectByIndex(23);
		
		Select type = new Select(T.findElement(By.id("purchaseType")));
		type.selectByIndex(2);
		
		WebElement invoiceNo = T.findElement(By.xpath("//*[@formcontrolname='PE_invoiceNo']"));
		invoiceNo.sendKeys("05082025");
		
		WebElement invoiceDate = T.findElement(By.id("invoice_Date"));
		invoiceDate.sendKeys("08/05/2025");
		
		WebElement invoiceAmount = T.findElement(By.xpath("//*[@formcontrolname='PE_invoiceAmount']"));
		invoiceAmount.sendKeys("5");
		Thread.sleep(1000);
		
		WebElement contentOfPurchase = T.findElement(By.xpath("//*[@formcontrolname='PE_contentofPurchase']"));
		contentOfPurchase.sendKeys("Check PE with Se");
		
		WebElement poNumber = T.findElement(By.xpath("//*[@formcontrolname='PE_poNumber']"));
		poNumber.sendKeys("123405");
		Thread.sleep(1000);
		
		WebElement taxAmount = T.findElement(By.xpath("//*[@formcontrolname='PE_taxAmount']"));
		taxAmount.sendKeys("132");
		
		Select taxProvider = new Select(T.findElement(By.id("TaxProvider")));
		taxProvider.selectByIndex(3);
		
		Select frightProvider = new Select(T.findElement(By.id("FreightProvider")));
		frightProvider.selectByIndex(2);
		
		WebElement frightAmount = T.findElement(By.xpath("//*[@formcontrolname='PE_FreightAmount']"));
		frightAmount.sendKeys("102");
		
		WebElement fileAttchment = T.findElement(By.id("PE_FileAttachment"));
		fileAttchment.sendKeys("C:\\Users\\kk\\Downloads\\AttendanceReport_export_1753959348224.xlsx");
		
		WebElement submit = T.findElement(By.xpath("(//button[@class='btn btn-primary mr-4'])[1]"));
		submit.click();
		Thread.sleep(8000);
		
		String pageTitle = T.getTitle();
		System.out.println("Page Title ="+pageTitle);
		
		List<WebElement> rows = T.findElements(By.xpath("//tr[@class='ng-star-inserted']"));
		
		int rowsCount = rows.size();
		System.out.println("Total No.Of Rows = "+rowsCount);
		Thread.sleep(5000);
		
		/*
		 * add.click();
		 * 
		 * JavascriptExecutor js = (JavascriptExecutor)T;
		 * js.executeScript("window.scrollBy(0,1500)");
		 * 
		 * submit.click();
		 */
		
		String tab1 = T.getWindowHandle();
		System.out.println(tab1);
		
		a.moveToElement(transactionNew).build().perform();
		
		WebElement pettyCash = T.findElement(By.xpath("//*[@href='#/pettyCash']"));
		a.contextClick(pettyCash).build().perform();
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		
		Set<String> tab2 = T.getWindowHandles();
		System.out.println(tab2);
		
		ArrayList<String> twoTab = new ArrayList<String>(T.getWindowHandles());
		T.switchTo().window(twoTab.get(1));
		Thread.sleep(12000);
		
		List<WebElement> rowsInPettyCash = T.findElements(By.xpath("//tr[@class='hover1 ng-star-inserted']"));
		int rows2 = rowsInPettyCash.size();
		System.out.println("Pettycash Rows = "+rows2);
		/*
		 * for (String tabTwo : tab2) { T.switchTo().window(tabTwo); }
		 */
		
		WebElement searchButton = T.findElement(By.xpath("(//*[@title='Search'])[2]"));
		searchButton.click();

	}

}
