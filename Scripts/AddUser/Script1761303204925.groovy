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

WebUI.click(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/button__buttonContacts'))

WebUI.waitForElementClickable(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/input_Contacts_inputLocalContactSearch'),
	10)

//In contacts search for Auto user
WebUI.setText(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/input_Contacts_inputLocalContactSearch'),
	'AutoUser')
//clicking on contact search
WebUI.click(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img_Contacts_imgLocalContactSearch'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_Network Contacts_divContactRow_502'),
	10)
//Clicking on 1st user contcat in contact row
WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_Network Contacts_divContactRow_502'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/img_follow_imgHeaderRightSubMenu'),
	10)
//For first user clicking on dotted ellipis right hand side
WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/img_follow_imgHeaderRightSubMenu'))


WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_New Meeting Invite_divHeaderRightSubMen_0d882c'),
	10)
//for first user it will click on add user
WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_New Meeting Invite_divHeaderRightSubMen_0d882c'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_--_divContactRow_503'),
	10)

WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_--_divContactRow_503'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/img_follow_imgHeaderRightSubMenu'),
	10)

WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/img_follow_imgHeaderRightSubMenu'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_New Meeting Invite_divHeaderRightSubMen_0d882c'),
	10)

WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_New Meeting Invite_divHeaderRightSubMen_0d882c'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_--_divContactRow_504'),
	10)

WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_--_divContactRow_504'))

WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/img_follow_imgHeaderRightSubMenu'),
	10)


WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/img_follow_imgHeaderRightSubMenu'))
WebUI.waitForElementClickable(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_New Meeting Invite_divHeaderRightSubMen_0d882c'),
	10)


WebUI.click(findTestObject('AddUser/Page_Aahlaad v1.9.12340.0  krishnatest.aahlaad.in/div_New Meeting Invite_divHeaderRightSubMen_0d882c'))


