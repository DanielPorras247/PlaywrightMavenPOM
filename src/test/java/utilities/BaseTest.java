package utilities;

import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

@UsePlaywright(CustomOptions.class)
public class BaseTest {
    @BeforeEach
    public void setUpMaster(){
        Logs.info("setup master");
    }

    @AfterEach
    public  void tearDownMaster(){
        Logs.info("tearDown Master");
    }
}
