package com.qa.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.base.BasePage;

public class HomePage extends BasePage {
	public HomePage() {
		PageFactory.initElements(driver, this);
	}
// Define WebElements using @FindBy annotations
	@FindBy(xpath = "//div[@class='app_logo']")
	WebElement appLogo;

	@FindBy(className = "title")
	WebElement pageTitle;

	@FindBy(className = "inventory_list")
	WebElement inventoryList; // container for items

	@FindBy(className = "inventory_item")
	List<WebElement> inventoryItems;

	@FindBy(id = "react-burger-menu-btn")
	WebElement menuButton;

	// select the actual menu item elements (links) inside the menu container
	@FindBy(css = ".bm-item-list a")
	List<WebElement> menuItems;
	private By menuItemsBy = By.cssSelector(".bm-item-list a");
	
	
	@FindBy(id="react-burger-cross-btn")
	WebElement menuCloseButton;
	@FindBy(linkText = "About")
	WebElement aboutMenuItem;
    @FindBy(linkText = "Logout")
	WebElement logoutMenuItem;
    @FindBy(linkText = "Reset App State")
    WebElement resetAppStateMenuItem;
    @FindBy(linkText = "All Items")
    WebElement allItemsMenuItem;

	
// Define methods to interact with the page and retrieve information
	//this method is display applogo
	public boolean isAppLogoDisplayed() {
		return appLogo.isDisplayed();
	}

	public String getPageTitle() {
		return pageTitle.getText();
	}

	public int getInventoryCount() {
		return inventoryItems == null ? 0 : inventoryItems.size();
	}
//menubuttonclick
	public void clickMenuButton() {
		menuButton.click();
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			// wait until at least one menu item is visible or close button appears
			wait.until(ExpectedConditions.or(
					ExpectedConditions.visibilityOfElementLocated(menuItemsBy),
					ExpectedConditions.visibilityOf(menuCloseButton)));
		} catch (Exception e) {
			// ignore - caller checks visibility via isMenuItemsVisible/isMenuOpen
		}
	}
// Return the list of menu item WebElements (e.g. "All Items", "About", "Logout", "Reset App State")
	public List<WebElement> getMenuItems() {
		return menuItems;
	}
//menuitems is adaed to another arraylist
	public List<String> getMenuItemTexts() {
		List<String> texts = new ArrayList<>();
		if (menuItems == null)
			return texts;
		for (WebElement e : menuItems) {
			texts.add(e.getText().trim());
		}
		return texts;
	}
//return menuitems visible or not
	public boolean isMenuItemsVisible() {
		try {
			List<WebElement> elems = driver.findElements(menuItemsBy);
			if (elems == null || elems.isEmpty())
				return false;
			for (WebElement e : elems) {
				try {
					if (e.isDisplayed())
						return true;
				} catch (Exception ex) {
					// ignore
				}
			}
			return false;
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Check that the menu contains exactly these 4 items (order-insensitive):
	 * "All Items", "About", "Logout", "Reset App State"
	 */
	public boolean isMenuItemsCorrect() {
		
		String[] expected = { "All Items", "About", "Logout", "Reset App State" };
		List<String> actual = getMenuItemTexts();
		if (actual.size() != expected.length) {
			System.out.println("Menu items count does not match expected. Expected: " + expected.length + ", Actual: " + actual.size());
			return false;
		}
		for (String exp : expected) {
			if (!actual.contains(exp)) {
				System.out.println("Menu item '" + exp + "' is NOT present in the menu.");
				return false;
			}
		}
		System.out.println("All expected menu items are present.");
		return true;
	}
	//return closemenu is clickable or not
	
	public boolean closeMenu() {
		try
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
wait.until(ExpectedConditions.elementToBeClickable(menuCloseButton));
			menuCloseButton.click();
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Error clicking menu close button: " + e.getMessage());
			return false;
		}
	}
    
	public boolean isMenuItemsClickable() {
		// Verify that each menu item is clickable without performing navigation.
		
		try {
			List<WebElement> items = driver.findElements(menuItemsBy);
			if (items == null || items.isEmpty()) {
				System.out.println("No menu items found to check.");
				return false;
			}
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			boolean allClickable = true;
			for (WebElement item : items) {
				try {
					wait.until(ExpectedConditions.elementToBeClickable(item));
					System.out.println("Menu item is clickable: '" + item.getText().trim() + "'");
				} catch (Exception ex) {
					System.out.println("Menu item NOT clickable: '" + item.getText().trim() + "' - " + ex.getMessage());
					allClickable = false;
				}
			}
			return allClickable;
		} catch (Exception e) {
			System.out.println("Error while checking menu items: " + e.getMessage());
			return false;
		}
	}
	
	//click about menuitem
	public void clickAboutMenuItem() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.elementToBeClickable(aboutMenuItem));
			aboutMenuItem.click();
		} catch (Exception e) {
			System.out.println("Error clicking 'About' menu item: " + e.getMessage());
		}}
	
		//click logout menuitem
		public void clickLogoutMenuItem() {
			try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.elementToBeClickable(logoutMenuItem));
			logoutMenuItem.click();
		} catch (Exception e) {
			System.out.println("Error clicking 'Logout' menu item: " + e.getMessage());
			}
	}
		//click resetappstate menuitem
		public void clickResetAppStateMenuItem() {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
				wait.until(ExpectedConditions.elementToBeClickable(resetAppStateMenuItem));
				resetAppStateMenuItem.click();
			} catch (Exception e) {
				System.out.println("Error clicking 'Reset App State' menu item: " + e.getMessage());
			}
			}
		
		//click allitems menuitem
		public void clickAllItemsMenuItem() {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
				wait.until(ExpectedConditions.elementToBeClickable(allItemsMenuItem));
				allItemsMenuItem.click();
			} catch (Exception e) {
				System.out.println("Error clicking 'All Items' menu item: " + e.getMessage());
			}
		}
		
		
}

	

