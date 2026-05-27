package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    private By formsCard = By.xpath("//h5[text()='Forms']");
    private By practiceForm = By.xpath("//span[text()='Practice Form']");

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By genderMale = By.xpath("//label[text()='Male']");
    private By mobile = By.id("userNumber");
    private By subject = By.id("subjectsInput");
    private By hobbySports = By.xpath("//label[text()='Sports']");
    private By address = By.id("currentAddress");
    private By submit = By.id("submit");

    private By successModal = By.id("example-modal-sizes-title-lg");
    private By closeModal = By.id("closeLargeModal");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public void openPracticeForm() {
        removeAds();
        jsClick(formsCard);
        removeAds();
        jsClick(practiceForm);
    }

    public void fillForm(String fName, String lName, String mail,
                         String phone, String sub, String addr) {

        type(firstName, fName);
        type(lastName, lName);
        type(email, mail);

        jsClick(genderMale);

        type(mobile, phone);

        type(subject, sub);
        waitForElement(subject).sendKeys(Keys.ENTER);

        jsClick(hobbySports);

        type(address, addr);

        jsClick(submit);
    }

    public boolean isSubmissionSuccessful() {
        return isDisplayed(successModal);
    }

    public void submitEmptyForm() {
        jsClick(submit);
    }

    public boolean isMandatoryFieldErrorShown() {
        try {
            String firstNameBorder = waitForElement(firstName).getCssValue("border-color");
            String lastNameBorder = waitForElement(lastName).getCssValue("border-color");
            String mobileBorder = waitForElement(mobile).getCssValue("border-color");

            System.out.println("First Name Border: " + firstNameBorder);
            System.out.println("Last Name Border: " + lastNameBorder);
            System.out.println("Mobile Border: " + mobileBorder);

            return firstNameBorder.contains("220")
                    || lastNameBorder.contains("220")
                    || mobileBorder.contains("220")
                    || firstNameBorder.contains("rgb(220, 53, 69)")
                    || lastNameBorder.contains("rgb(220, 53, 69)")
                    || mobileBorder.contains("rgb(220, 53, 69)");

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isMaleSelected() {
        return waitForElement(By.id("gender-radio-1")).isSelected();
    }

    public void closePopupIfVisible() {
        try {
            jsClick(closeModal);
        } catch (Exception e) {
            System.out.println("Modal not visible");
        }
    }
}