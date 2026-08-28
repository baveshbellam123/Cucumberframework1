package Hooks;

import Driverfractory.DriverFactory;
import Utils.ConfigReader;


public class Hooks {

    @Before
    public void setup() {

        ConfigReader.loadConfig();

        DriverFactory.initializeDriver();
    }

    @After
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}
