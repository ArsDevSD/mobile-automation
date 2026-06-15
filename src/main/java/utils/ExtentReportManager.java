package utils;

import com.aventstack.extentreports.*;

public class ExtentReportManager {

    public static ExtentReports extent = new ExtentReports();
    public static ExtentTest test;

    public static void init() {
        ExtentSparkReporter reporter =
                new ExtentSparkReporter("target/extent-reports/report.html");
        extent.attachReporter(reporter);
    }
}