package pages.android.dialogs;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import pages.abstracts.dialogs.LogoutDialog;

public class AndroidLogoutDialog extends LogoutDialog {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"LOGOUT\")")
    private WebElement btnLogOut;

    public AndroidLogoutDialog(WebDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @Override
    public void clickLogoutBtn() {
        click(btnLogOut);
    }
}
