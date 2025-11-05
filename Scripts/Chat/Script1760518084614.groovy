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

WebUI.callTestCase(findTestCase('Cascade_Creation'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Sending_chat/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Automation_div0000CascadeRowChat'))

WebUI.click(findTestObject('Sending_chat/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Speech to Text_divChatContentTextconversation'))

// Type message in chat input
WebUI.setText(findTestObject('Sending_chat/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Speech to Text_divChatContentTextconversation'), 
    'Hello! Message sent via automation')

// Click send button
WebUI.click(findTestObject('Sending_chat/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/img_Network_p0ChatContentSend'))

// Wait dynamically for the message to appear in chat history
WebUI.waitForElementVisible(findTestObject('Sending_chat/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Blocked_divChatHistory'), 
    10)

// Fetch the actual chat text from UI
String actualMessage = WebUI.getText(findTestObject('Sending_chat/Page_Aahlaad v1.9.12269.0  krishnatest.aahlaad.in/div_Blocked_divChatHistory')).trim()

println(('Actual chat text: \'' + actualMessage) + '\'')

assert actualMessage.contains('Hello! Message sent via automation')
 
