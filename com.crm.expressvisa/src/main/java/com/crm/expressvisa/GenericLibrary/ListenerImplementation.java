package com.crm.expressvisa.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener {
public ExtentReports report;
	public ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		test = report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS,methodname+"====>"+"Passed");
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String methodname = result.getName();
		String name = result.getName();
		TakesScreenshot t = (TakesScreenshot) driver;
		File sr = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshot/"+name+".png");
	    try {
			Files.copy(sr, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    test.log(Status.FAIL,methodname+"====>"+"Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getName();
		//test = report.createTest(methodname);
		test.log(Status.SKIP,methodname+"====>"+"Skipped");
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		JavaUtility jutil = new JavaUtility();
		String Tstamp = jutil.DateAndTime("dd-MM-yyyy  hh:mm:ss");
		System.out.println(Tstamp);
		ExtentSparkReporter reporter = new ExtentSparkReporter("./ExtentReports/report"+Tstamp+".html");
		reporter.config().setDocumentTitle("ExpressVisa Report");
		reporter.config().setReportName("ExpressVisa  Execution Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		 report = new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("URL", "http://localhost:8888");
		report.setSystemInfo("OS", "Windows");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("TestEngineer", "Guru");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

	
	
}
