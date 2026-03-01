package com.redbus.assignment;

import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment2 {

	public static void main(String[] args) {
		
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--start-maximized");
		WebDriver driver=new ChromeDriver(option);// with the help o finterface, Loose coupling is achieved
		driver.get("https://www.redbus.in/");
		By sourceLocator=By.xpath("(//div[contains(@class,'srcDestWrapper')])[1]");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement source=wait.until(ExpectedConditions.visibilityOfElementLocated(sourceLocator));
		source.click();
		
		By suggestionLocator=By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
		WebElement suggestionElement=wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionLocator));
		WebElement searchBoxElement=driver.switchTo().activeElement();
		searchBoxElement.sendKeys("Mumbai");
		
		By locationCategoryLocators=By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> locationCategoriesList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locationCategoryLocators,2));
		System.out.println(locationCategoriesList.size());
		
		WebElement locationSearchResult=locationCategoriesList.get(0);
		By locationListLocator=By.xpath(".//div[contains(@class,'listHeader')]");
		List<WebElement> locationLists=locationSearchResult.findElements(locationListLocator);//chaining of elements
		for(WebElement location: locationLists) {
			System.out.println(location.getText());
			String searchedLocation=location.getText();
			
			if(searchedLocation.equalsIgnoreCase("Mumbai")) {
				location.click();
				break;
			}
			
		}
		// to element
		WebElement destinationLocator=driver.switchTo().activeElement();
		destinationLocator.sendKeys("Pune");
		
		By toLocationCategoryLocators=By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> toLocationCategoriesList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locationCategoryLocators,2));
		System.out.println(locationCategoriesList.size());
		
		WebElement toLocationSearchResult=toLocationCategoriesList.get(0);
		By toLocationListLocator=By.xpath(".//div[contains(@class,'listHeader')]");
		List<WebElement> toLocationLists=toLocationSearchResult.findElements(locationListLocator);
		for(WebElement toLocation: toLocationLists) {
			System.out.println(toLocation.getText());
			
			if(toLocation.getText().contentEquals("Pune")) {
				toLocation.click();
				break;
			}
			
		}
		
       
		
		
	}
}
