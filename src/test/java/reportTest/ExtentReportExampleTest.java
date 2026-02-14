package reportTest;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportExampleTest {
	
	ExtentSparkReporter reporter;
	
	@BeforeTest
	public void config() {
		String path = System.getProperty("user.dir")+"\\reports\\index.html;";
		reporter= new ExtentSparkReporter(path);
		reporter.config().setReportName("Tester: TESTERABC");
		reporter.config().setDocumentTitle("Tests on 9th Oct");
	}
	
	@Test
	public void test(){
		ExtentReports extent= new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Selenium Driver", "4");
		extent.setSystemInfo("JDK", "15");
		ExtentTest test =extent.createTest("Blogging sites");
		test.pass("Geeks for Geeks passed");
		test.pass("Tutorialspoint passed");
		test.pass("JavaPoint passed");
		test.fail("Amazon failed");
		extent.flush();
	}

}
