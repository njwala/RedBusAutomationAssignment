package com.redbus.assignment;

import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment3 {

	public static void main(String[] args) {
		
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--start-maximized");
		WebDriver driver=new ChromeDriver(option);// with the help o finterface, Loose coupling is achieved
		driver.get("https://www.redbus.in/");
		By sourceLocator=By.xpath("(//div[contains(@class,'srcDestWrapper')])[1]");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement source=wait.until(ExpectedConditions.visibilityOfElementLocated(sourceLocator));
		source.click();
		
		By suggestionLocator=By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
		WebElement suggestionElement=wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionLocator));
		
		 By fromLocationCategoryLocators = selectLocation(driver,wait,"Mumbai");
		 By toLocationCategoryLocators = selectLocation(driver,wait,"Pune");
		 
		 By searchButtonLocator=By.xpath("//button[contains(@class,'primaryButton')]");
		 WebElement searchButton=wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		 searchButton.click();
		 
		 By dialogLocator=By.xpath("//div[@role='dialog' and @aria-label='Select your preference']");
		 By closeButtonLocator=By.xpath("//button[@aria-label='Close']");
		 WebElement dialog=wait.until(ExpectedConditions.presenceOfElementLocated(dialogLocator));
		 dialog.findElement(closeButtonLocator).click();
		 
		 
		 By primoBusFilterLocator=By.xpath("//div[contains(text(),'Primo Bus')]");
		 WebElement primoBusFilter=wait.until(ExpectedConditions.presenceOfElementLocated(primoBusFilterLocator));
		 primoBusFilter.click();
		 
		 By sleeperFilterLocator=By.xpath("//div[contains(text(),'SLEEPER')]");
		 WebElement sleeperFilter=wait.until(ExpectedConditions.presenceOfElementLocated(sleeperFilterLocator));
		 sleeperFilter.click();
		 
		 By subtitleLocator=By.xpath("//div/span[contains(text(),'buses')]");
		 if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subtitleLocator,"buses"))) {
			 WebElement subTitle=wait.until(ExpectedConditions.presenceOfElementLocated(subtitleLocator));
			 System.out.println(subTitle.getText());
	     }
		 By rowsLocator=By.xpath("//li[contains(@class,'tupleWrapper___d5a78a undefined')]");
		 By busListLocator=By.xpath(".//div[contains(@class,'travelsName')]");
		// List<WebElement> rowList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(busListLocator));
		 //System.out.println("total rows:" +rowList.size());
		// for(WebElement bus:rowList) {
	//		 System.out.println(" buses:" +bus.getText());
		// }
		// WebElement lastBus=busList.get(busList.size()-1); //last bus
		// System.out.println("last bus:" +lastBus.getText());
		 
		 //how to scroll to last element in selenium, because when the page is scrolled down, the new  bus list gets added
		 // using JavascriptExecutor
		 
		 JavascriptExecutor js= (JavascriptExecutor)driver;
		 while(true) { // lazy loading 
			 List<WebElement> rowList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(rowsLocator));
			 List<WebElement> endOfListLocator=driver.findElements(By.xpath("//span[contains(text(),'End of list')]"));
			 
			 if(!endOfListLocator.isEmpty()) {
				 break;
			 }
			 js.executeScript("argument[0].scrollIntoView({behavior:'smooth'})", rowList.get(rowList.size() -3));
			 
		 }
		// js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", rowList.get(rowList.size()-3));
		// List<WebElement> updatedRows=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(rowsLocator, rowList.size()));
		// System.out.println("New rows size:" +updatedRows.size());
		 
		 //scroll till End of list 
		 
		 // 
		
		 
	}
		 
	private static By selectLocation(WebDriver driver,WebDriverWait wait,String cityName) {
		 WebElement searchBoxElement=driver.switchTo().activeElement();
		 searchBoxElement.sendKeys(cityName);
		 By locationCategoryLocators=By.xpath("//div[contains(@class,'searchCategory')]"); 
		  List<WebElement> locationCategoriesList=wait.until(ExpectedConditions.
		  numberOfElementsToBeMoreThan(locationCategoryLocators,2));
		  System.out.println(locationCategoriesList.size());
		  
		  WebElement locationSearchResult=locationCategoriesList.get(0); 
		  By locationListLocator=By.xpath(".//div[contains(@class,'listHeader')]");
		  List<WebElement>
		  locationLists=locationSearchResult.findElements(locationListLocator);// chaining of elements 
		  for(WebElement location: locationLists) {
		  System.out.println(location.getText()); String
		  searchedLocation=location.getText();
		  
		  if(searchedLocation.equalsIgnoreCase(cityName)) { 
			  location.click(); 
			  break; 
			  }
		  
		  }
		return locationCategoryLocators;
	}
  }
