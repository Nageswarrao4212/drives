package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo2 {
	static void selectFutureAndPastDates(WebDriver driver,String requiredYear,String requiredMonth,String requiredDate) {
	
				//select month&year
				// open date picker
				driver.findElement(By.xpath("//input[@id='txtDate']")).click();

				// select year
				WebElement drpYear = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
				Select selectYear = new Select(drpYear);
				selectYear.selectByVisibleText(requiredYear);

				// select month
				WebElement drpMonth = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
				Select selectMonth = new Select(drpMonth);
				selectMonth.selectByVisibleText(requiredMonth);
				//SelectDates
				List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				for(WebElement dt:allDates) {
					if(dt.getText().equals(requiredDate)) {
					dt.click();
					break;
					}
				}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_input_type_date
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//click date picker to open
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		String requiredYear="2027";
		String requiredMonth="Dec";
		String requiredDate="13";
		
		selectFutureAndPastDates(driver,requiredYear,requiredMonth,requiredDate);
			
	}
			

	}
/*
 * 📘 Selenium Practice Update – Date Picker Handling (Dropdown-Based Calendar)

Today I practiced handling a Date Picker with Month & Year dropdowns using Selenium WebDriver with Java, and this session was extremely interesting and satisfying.

Unlike the previous date picker, this one involved select dropdowns for year and month, which required a different mindset and logic. I explored multiple approaches, fixed mistakes, and finally built the complete working logic on my own.

🌐 Application Used:
TestAutomationPractice – Date Picker Component

🎥 Demo Recorded:
I have recorded a demo video showing:
✔️ Code execution
✔️ Opening the date picker
✔️ Selecting year using dropdown
✔️ Selecting month using dropdown
✔️ Selecting the required date dynamically
✔️ Final selected date validation

✅ Concepts I strengthened today:
☑️ Handling date pickers with dropdown-based UI
☑️ Using Select class for month & year selection
☑️ Dynamic date selection from calendar table
☑️ Writing reusable methods for date handling
☑️ XPath strategies for dropdowns & calendar cells
☑️ Looping through dates dynamically
☑️ Method parameterization (year, month, date)
☑️ Clean and modular automation logic

🧠 Key Learning:
This date picker was very interesting because it pushed me to think differently.
I tried multiple logics, rectified errors using one of the basic AI tools, understood where I was going wrong, and finally implemented the complete solution independently.

Breaking the problem into year selection → month selection → date selection made everything clear.
Recording the demo also helped me validate my logic and boosted my confidence 💪

Step-by-step practice is really helping me master Selenium concepts 🚀

#Selenium #Java #AutomationTesting #DatePicker #XPath #DropdownHandling #UIAutomation #QA #TestAutomation #LearningByDoing #Practice
 */

