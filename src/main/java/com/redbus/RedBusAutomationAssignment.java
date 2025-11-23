package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment {
	public static void main(String[] args) throws InterruptedException
	{
		
		ChromeOptions chromeOption = new ChromeOptions();
		chromeOption.addArguments("--start-maximized");
		
		WebDriver wd=new ChromeDriver(chromeOption);
		WebDriverWait wait=new WebDriverWait(wd,Duration.ofSeconds(30));
		wd.get("https://redbus.in");
		
//		 maximize the window without using above line of code use chrome option 
//	     wd.manage().window().maximize();
		
		By fromButtonLocator = By.xpath("//div[contains(@class,'srcDestWrapper') and @role=\"button\"]");
		
//		WebElement fromButton=wd.findElement(fromButtonLocator);
		WebElement fromButton=wait.until(ExpectedConditions.visibilityOfElementLocated(fromButtonLocator));
		fromButton.click();
		
		
		By searchSuggestionLocator = By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionLocator));
		
		
		selectLocation(wait,wd,"Mumbai");
		
		selectLocation(wait,wd,"Pune");
		
		By searchButtonLocator = By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
		WebElement searchButton=wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();
		
		By primoButtonLocator = By.xpath("//div[contains(text(),\"Primo\")]");
		WebElement primoButton=wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));
		primoButton.click();
		
//		By eveningButtonLocator = By.xpath("//div[contains(text(),\"Evening\")]");
//		WebElement eveningButton=wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
//		eveningButton.click();
		
		By subtitleLocator = By.xpath("//span[contains(@class,\"subtitle\")]");
		WebElement subtitle=null;
		
		if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subtitleLocator,"buses")))
		{
			subtitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subtitleLocator));
		}
		
		System.out.println(subtitle.getText());
		
        By busNamesLocator = By.xpath("//div[contains(@class,\"travelsName\")]");
		
		// scroll webdriver in selenium 
		JavascriptExecutor js=(JavascriptExecutor)wd;
		
		while(true)  // lazy loading 
		{
			List<WebElement> busNamesList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(busNamesLocator));
			List<WebElement> endoflist=wd.findElements(By.xpath("//span[contains(text(),\"End of list\")]"));
			if(!endoflist.isEmpty())
			{
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", busNamesList.get(busNamesList.size()-3));
			
		}
		
		List<WebElement> allbusNames=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(busNamesLocator));
		System.out.println("Total number of busses are "+allbusNames.size());
		for(WebElement ele : allbusNames)
		{
			System.out.println(ele.getText());
		}
		
		
				
		
	}
	
	public static void selectLocation(WebDriverWait wait,WebDriver wd,String Location)
	{
		WebElement SearchTextBox=wd.switchTo().activeElement();
		SearchTextBox.sendKeys(Location);
	 	
        By searchCategoryLocator = By.xpath("//div[contains(@class,\"searchCategory\")]");
		
		List<WebElement> searchCategory=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 1));
	
		System.out.println(searchCategory.size());
		
		WebElement locationSearchLocator = searchCategory.get(0);
		
		By locationNameLocator = By.xpath(".//div[contains(@class,\"listHeader\")]");
		List<WebElement> locationList=locationSearchLocator.findElements(locationNameLocator);
		System.out.println("number of locations in list is "+locationList.size());
		
		for(WebElement ele : locationList)
		{
			String userLocation=ele.getText();
			if(userLocation.equals(Location))
			{
				ele.click();
				break;
			}
		}
	}

}
