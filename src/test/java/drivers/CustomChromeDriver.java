package drivers;

import net.serenitybdd.core.webdriver.driverproviders.ChromeDriverCapabilities;
import net.thucydides.model.util.EnvironmentVariables;

import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

public class CustomChromeDriver extends ChromeDriverCapabilities {

    public CustomChromeDriver(EnvironmentVariables environmentVariables, String driverOptions) {
		super(environmentVariables, driverOptions);
		// TODO Auto-generated constructor stub
	}

	@Override
    public ChromeOptions getCapabilities() {
        ChromeOptions options = (ChromeOptions) super.getCapabilities();

        // Deshabilitar el administrador de contraseñas y el popup
        options.setExperimentalOption("prefs", Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false
        ));

        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-save-password-bubble");

        return options;
    }
}