package StepDef;

import Helper.Config;
import io.cucumber.java.After;

public class Hooks {
    @After
    public void tearDown() {
        Config.quitDriver();
    }
}
