package pages.abstracts.dialogs;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public abstract class LogoutDialog extends BasePage {

    public LogoutDialog(WebDriver driver) {
        super(driver);
    }

    public abstract void clickLogoutBtn();
}
