package pages.ios.dialogs;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import pages.abstracts.dialogs.LogoutDialog;

public class IOSLogoutDialog extends LogoutDialog {

    public IOSLogoutDialog(WebDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @Override
    public void clickLogoutBtn() {

    }
}
