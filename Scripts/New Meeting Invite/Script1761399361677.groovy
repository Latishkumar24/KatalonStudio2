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

WebUI.callTestCase(findTestCase('AddUser'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/img_Krishna_imgHeaderLeftSubMenu'))

WebUI.waitForElementClickable(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/div_Start Live Streaming_divHeaderLeftSubMe_ab3335'), 
    0)

WebUI.click(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/div_Start Live Streaming_divHeaderLeftSubMe_ab3335'))

WebUI.waitForElementClickable(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/input_Title_inputMeetingTitle'), 
    0)

WebUI.click(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/input_Title_inputMeetingTitle'))

WebUI.setText(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/input_Title_inputMeetingTitle'), 
    'Automation Meeting')

WebUI.waitForElementClickable(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/input_Time_inputMeetingTime'), 
    0)

WebUI.click(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/input_Time_inputMeetingTime'))

WebUI.setText(findTestObject('Meeting_invite/Page_Aahlaad v1.9.12470.0  krishnatest.aahlaad.in/input_Time_inputMeetingTime'), 
    '00') 

