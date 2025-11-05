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

//WebUI.setText(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/input_Contacts_inputLocalContactSearch'),'Hansraj')

//WebUI.click(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img_Contacts_imgLocalContactSearch'))

//WebUI.delay(5)

//WebUI.verifyElementText(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/div_Network Contacts_divContactRowCenter_14'),'Hansraj')
WebUI.setText(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/input_Contacts_inputLocalContactSearch'),'Hansraj')

WebUI.click(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/img_Contacts_imgLocalContactSearch'))

WebUI.waitForElementVisible(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/div_Network Contacts_divContactRowCenter_14'),10)

String actualName = WebUI.getText(findTestObject('Contact search/Page_Aahlaad v1.9c.12269.0  krishnatest.aahlaad.in/div_Network Contacts_divContactRowCenter_14')).trim()
println("Actual name from UI: '" + actualName + "'")

assert actualName.contains('Hansraj') : "Expected text 'Hansraj' not found! Actual text: '${actualName}'"

WebUI.delay(3)
 