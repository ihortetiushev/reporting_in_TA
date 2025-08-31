package com.epam.seleniumwebdriver.core.report;

import com.epam.reportportal.listeners.LogLevel;
import com.epam.reportportal.service.ReportPortal;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class ScreenshotReport {
    private static final Logger LOGGER = LoggerFactory.getLogger("binary_data_logger");
    private static final Logger LOGGER1 = LoggerFactory.getLogger(ScreenshotReport.class);
    public static void takeScreenshotForFailure(WebDriver driver, ITestResult testResult) throws IOException {
        LOGGER1.info("takeScreenshotForFailure");
        if (ITestResult.FAILURE == testResult.getStatus()) {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File source = screenshot.getScreenshotAs(OutputType.FILE);
            File destination = new File(System.getProperty("user.dir") +
                    "/screenshots/" + testResult.getName() + ".png");
            FileHandler.copy(source, destination);
            String rp_message = "Error screen attachment";
            LOGGER.info("RP_MESSAGE#FILE#{}#{}", destination.getAbsolutePath(), rp_message);
            ReportPortal.emitLog("attach", LogLevel.INFO.name(), new Date(), new File("C:\\Igor\\epam_laboratory\\codeTask\\reporting_in_TA" +
                    "\\screenshots\\buyProductByNamePositiveTest.png"));
            //LOGGER.info("RP_MESSAGE#FILE#{}#{}", source.getAbsolutePath(), rp_message);
            //LOGGER1.info("RP_MESSAGE#FILE#{}#{}", destination.getAbsolutePath(), rp_message);
            //LOGGER1.info("AAAA jik");

            //ReportPortal.emitLog("attach", LogLevel.INFO.name(), new Date(), new File("C:/Igor/epam_laboratory/codeTask/reporting_in_TA/screenshots/buyProductByNamePositiveTest.png"));
            //ReportPortalMessage message = new ReportPortalMessage(destination, rp_message);
            //LOGGER.info("{}", message);
            //LOGGER1.info("{}", message);
            //LOGGER1.info("AAAA jik");
        }
    }
}
