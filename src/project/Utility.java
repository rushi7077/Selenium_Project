
package project;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class Utility {

    static WebDriver driver;

    static ExtentHtmlReporter htmlReporter;
    static ExtentReports report;

    ExtentTest logger;

    String timeStamp = new SimpleDateFormat(
            "yyyy_MM_dd_HH_mm_SS").format(new Date());

    @BeforeSuite
    public void initReport() {

        htmlReporter = new ExtentHtmlReporter(
                "D:\\SeleniumExcel\\Extend_Reports\\latestReport\\"
                + timeStamp + ".html");

        report = new ExtentReports();

        report.attachReporter(htmlReporter);
    }

    @AfterSuite
    public void endReport() {

        report.flush();
    }

    public void start_report(String testname) {

        logger = report.createTest(testname);
    }

    public void markStatus(String status, String msg) {

        if (status.equalsIgnoreCase("pass")) {
            logger.log(Status.PASS, msg);
        }
        else if (status.equalsIgnoreCase("fail")) {
            logger.log(Status.FAIL, msg);
        }
        else if (status.equalsIgnoreCase("info")) {
            logger.log(Status.INFO, msg);
        }
        else if (status.equalsIgnoreCase("fatal")) {
            logger.log(Status.FATAL, msg);
        }
    }



@BeforeTest
public void open_browser() {

    System.out.println("========== OPENING BROWSER ==========");

    driver = new FirefoxDriver();

    driver.manage().window().maximize();

    driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(8));

    open_url("https://www.saucedemo.com/");

    System.out.println("Browser Opened Successfully");
}

@AfterTest
public void close_browser() {

    System.out.println("========== CLOSING BROWSER ==========");

    if (driver != null) {
        driver.quit();
        driver = null;
    }

    System.out.println("Browser Closed Successfully");
}


  
    public void open_url(String name) {

        driver.get(name);
    }

    public void pause(int time) {

        try {
            Thread.sleep(time);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    public void screenshot(String name) {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File f1 = ts.getScreenshotAs(OutputType.FILE);

        File f2 = new File(name + ".png");

        try {
            FileHandler.copy(f1, f2);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void doClick(By obj) {

        driver.findElement(obj).click();
    }

    public void sendData(By obj, String text) {

        driver.findElement(obj).sendKeys(text);
    }

    public String fetchText(By obj) {

        return driver.findElement(obj).getText();
    }
    

    public void loginToSauceDemo() {

        SwagRepository repo = new SwagRepository();

        System.out.println("Checking current browser page...");

        if (driver.findElements(repo.emailobj).isEmpty()) {

            System.out.println("Previous session found. Logging out...");

            doClick(repo.mnubtn);

            doClick(repo.logoutbtn);

        }

        System.out.println("Entering login credentials...");

        sendData(repo.emailobj, "standard_user");

        sendData(repo.passobj, "secret_sauce");

        doClick(repo.btnobj);

        System.out.println("Login completed successfully.");

    }


    public ArrayList<String> read_excel(
            String path, String sheetname, int cellnum) {

        ArrayList<String> al = new ArrayList<String>();

        try (FileInputStream fis = new FileInputStream(path);
             XSSFWorkbook wb = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = wb.getSheet(sheetname);

            int rows = sheet.getLastRowNum();

            for (int i = 1; i <= rows; i++) {

                XSSFRow row = sheet.getRow(i);

                if (row != null && row.getCell(cellnum) != null) {
                    al.add(row.getCell(cellnum).getStringCellValue());
                }
            }

        }
        catch (IOException e) {
            e.printStackTrace();
        }

        return al;
    }
    @BeforeMethod
    public void beforeEachTest() {

        System.out.println(
            "========== STARTING TEST: "
            + Thread.currentThread().getStackTrace()[2].getMethodName()
            + " =========="
        );
    }

    @AfterMethod
    public void afterEachTest() {

        System.out.println("========== TEST COMPLETED ==========");
    }
}
