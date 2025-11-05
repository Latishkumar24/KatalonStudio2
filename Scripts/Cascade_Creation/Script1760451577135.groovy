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

WebUI.callTestCase(findTestCase('Network Search'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/div_Network Contacts_divContactRowCenter_14'))

WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img__imgCascadeCreate'))

WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/input_Read More_inputCascadeName'))

WebUI.setText(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/input_Read More_inputCascadeName'), 
    'Automation')

WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img_Read More_imgCascadeCreateDone'))

WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/div_Speech to Text_divChatContentTextconversation'))

WebUI.setText(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/div_Speech to Text_divChatContentTextconversation'),'Hello!')


 
WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img_Network_p0ChatContentSend'))

WebUI.delay(3)

WebUI.click(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img_Reconnect_imgHeaderRightBack'))

WebUI.verifyElementText(findTestObject('Cascade_Create/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/label_Blocked_label0CascadeRowSubject'), 
    'Automation')
WebUI.delay(3)

