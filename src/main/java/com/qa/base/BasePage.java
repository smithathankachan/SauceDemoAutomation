package com.qa.base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BasePage {
	public static WebDriver driver;
public static Properties p;
public BasePage()
{
	
try {
	 p=new Properties();
	FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	p.load(file);
	
}
catch(Exception e)
{
	e.printStackTrace();
}
}

public static void initialization()
{
	String url=p.getProperty("browser");
	if (url.equalsIgnoreCase("chrome"))
	{
		driver=new ChromeDriver();
	}
	else if (url.equalsIgnoreCase("edge"))
	{
		driver=new EdgeDriver();
	}
	else if (url.equalsIgnoreCase("firefox"))
	{
		driver=new FirefoxDriver();
	}
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get(p.getProperty("url"));
}
}
