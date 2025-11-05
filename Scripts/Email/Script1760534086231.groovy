import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


WebUI.callTestCase(findTestCase('Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/img_Share_imgHeaderLeftMenu'))

WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Contacts_navHeaderLeftMenu_email'))

WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/img_Labels_imgNewEmailCompose'))

WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/textarea_To_inputToEmail'))

WebUI.setText(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/textarea_To_inputToEmail'), 'hansraj@test.aahlaad.in')

WebUI.delay(3)
WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/input_Type 2 or more characters for results_caef73'))

WebUI.setText(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/input_Type 2 or more characters for results_caef73'), 
    'Sending via Automation')
WebUI.delay(3)

WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Style_divEmailMessageBody'))


WebUI.setText(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Style_divEmailMessageBody'), 'Hello! this will be be a reminder to apply for reverification')

WebUI.delay(3) 
WebUI.click(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/img_test_imgEmailRowSent'))



// Fetch the actual text from UI
String actualMessage = WebUI.getText(findTestObject('Email/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_x_divMessagebox_1')).trim()
println("Actual chat text: '" + actualMessage + "'")


// Remove extra whitespaces and newlines for safer comparison
actualMessage = actualMessage.trim()
// Check if it contains expected text
if (actualMessage.contains("Email Sent")) {
	println("Validation passed: Email sent message displayed.")
} else {
	KeywordUtil.markFailed("Expected message not found! Actual text: '${actualMessage}'")
}

