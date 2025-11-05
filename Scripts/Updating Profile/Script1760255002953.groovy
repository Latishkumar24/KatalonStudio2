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

WebUI.callTestCase(findTestCase('Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/span_concat(To install Saarathy App, choose , , Install App, ,  from help menu)_spanClearMessage'))

WebUI.click(findTestObject('Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/span_Share_span0ChatTitleName'))

WebUI.click(findTestObject('Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/img_Please Enter Secondary Email or Mobile No_img00Options'))

// Path to your profile image
//String imagePath = 'C:\\Users\\Latish\\Pictures\\profile.jpg'
//String imagePath = 'C:\\Users\\latish\\Downloads\\HD images\\Backright - Copy.jpg'
// TestObject for the browse button
///TestObject browseButton = findTestObject('Object Repository/div_Audio_divSelectorFile')
///String imagePath = 'C:\\Users\\latish\\Downloads\\HD images\\Backright - Copy.jpg'
// Upload the file
///WebUI.uploadFile(browseButton, imagePath)
String imagePath = 'C:\\Users\\latish\\Downloads\\HD images\\Backright - Copy.jpg'

// Wait until the file input is visible
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_Audio_divSelectorFile'), 
    10)
 
// Upload the file
WebUI.uploadFile(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_Audio_divSelectorFile'), 
    imagePath)

TestObject profileImg = findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/img_Please Enter Secondary Email or Mobile No_img00User')

// Hover over the image to display the file name tooltip
WebUI.mouseOver(profileImg)

String fileName = WebUI.getAttribute(profileImg, 'title')

assert fileName.contains('Backright - Copy.jpg')

WebUI.click(findTestObject('Out of Browse dialog/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_Browse_divSelectorURL'))

WebUI.click(findTestObject('Profile/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/img_Reconnect_imgHeaderRightSave'))

WebUI.delay(2)

TestObject TaglineinputField = findTestObject('Object Repository/Profile/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/textarea_Copy Email_input0TaglineContainer')

WebUI.clearText(TaglineinputField)

WebUI.setText(TaglineinputField, 'Hello! This is type by Automation')

WebUI.click(findTestObject('Profile/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/img_Reconnect_imgHeaderRightSave'))

WebUI.delay(10)
WebUI.verifyElementText(findTestObject('Object Repository/Sign-in sucessful message/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_x_divMessagebox'), 'Updated Successfullyx')

String actual = WebUI.getText(findTestObject('Object Repository/Sign-in sucessful message/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_x_divMessagebox'))
WebUI.verifyMatch(actual, '.*Updated successfullyx.*', true) // regex match, ignore case




