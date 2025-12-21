package utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            // Base project path
            String basePath = System.getProperty("user.dir");

            // Report path (CI + local safe)
            String reportPath = basePath + "/selenium-framework/test-output/index.html";

            // ⭐ LAYER 2 FIX: ensure folder exists
            File reportFile = new File(reportPath);
            reportFile.getParentFile().mkdirs();

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setReportName("Automation Test Report");
            sparkReporter.config().setDocumentTitle("Selenium Test Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

        }

        return extent;
    }
}
