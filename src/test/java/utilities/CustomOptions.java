package utilities;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;

import java.util.List;

public class CustomOptions implements OptionsFactory {
    @Override
    public Options getOptions(){
        return new Options()
                .setLaunchOptions(createLauchOption()) //launch options
                .setContextOptions(createContextOptions()) //context options
                .setHeadless(false) //ver la ejecucion - renderice el browser
                .setBrowserName("chromium") //chromium o edge, firefox, webkit
                .setChannel("chrome") //especifico chrome o edge(msedge)
                .setTestIdAttribute("data-test"); //opcional se usa si la pagina tiene algun elemento dentro del DOM para identificar los locators para test
    }

    //opciones del browser
    private BrowserType.LaunchOptions createLauchOption(){
        final var arguments = List.of("--start-maximized");
        return new BrowserType
                .LaunchOptions()
                .setSlowMo(1000) //opcional
                .setArgs(arguments);
    }

    //opciones del context
    private Browser.NewContextOptions createContextOptions(){
        return new Browser
                .NewContextOptions()
                .setViewportSize(null);

    }

}
