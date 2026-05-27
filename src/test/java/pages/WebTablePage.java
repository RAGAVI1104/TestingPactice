package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablePage extends BasePage {

    private By elementsCard = By.xpath("//h5[text()='Elements']");
    private By webTablesMenu = By.xpath("//span[text()='Web Tables']");

    private By addButton = By.id("addNewRecordButton");

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By age = By.id("age");
    private By salary = By.id("salary");
    private By department = By.id("department");
    private By submit = By.id("submit");

    private By searchBox = By.id("searchBox");
    private By tableBody = By.className("rt-tbody");
    private By deleteButton = By.xpath("//span[contains(@id,'delete-record')]");
    private By nextButton = By.xpath("//button[text()='Next']");

    public WebTablePage(WebDriver driver) {
        super(driver);
    }

    public void openWebTablePage() {
        removeAds();
        jsClick(elementsCard);
        removeAds();
        jsClick(webTablesMenu);
    }

    public void addNewRecord(String fName, String lName, String mail,
                             String userAge, String userSalary, String dept) {

        jsClick(addButton);

        type(firstName, fName);
        type(lastName, lName);
        type(email, mail);
        type(age, userAge);
        type(salary, userSalary);
        type(department, dept);

        jsClick(submit);
    }

    public void searchRecord(String name) {
        type(searchBox, name);
    }

    public boolean isRecordVisible(String name) {
        try {
            wait.until(driver -> getText(tableBody).contains(name));
            return getText(tableBody).contains(name);
        } catch (Exception e) {
            return false;
        }
    }

    public void deleteVisibleRecord() {
        jsClick(deleteButton);
    }

    public boolean isRecordDeleted(String name) {
        try {
            wait.until(driver -> !getText(tableBody).contains(name));
            return !getText(tableBody).contains(name);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPaginationButtonAvailable() {
        try {
            return isDisplayed(nextButton);
        } catch (Exception e) {
            return false;
        }
    }
}