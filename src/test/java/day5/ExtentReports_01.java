package day5;

import javax.naming.ldap.ExtendedRequest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReports_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExtentReports extent = new ExtentReports();
		ExtentSparkReporter spark = new ExtentSparkReporter("Students.html");
		spark.config().setTheme(Theme.DARK);
		spark.config().setDocumentTitle("Excelr");
		extent.attachReporter(spark);
		
		ExtendedRequest test = extent.createTest("Login Test");
		test.pass("Login successful");
		test.fail("Login Unsuccessful");
		extent.flush();
		
				
		
		

	}

}
