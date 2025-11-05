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

//WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/img_Krishna_imgHeaderLeftSubMenu'), 
//    0)
//clicking on dotted menu
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/img_Krishna_imgHeaderLeftSubMenu'))

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Krishna_divHeaderLeftSubMenuOptionsNewGroup'), 
    0)

//clicking on new group
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Krishna_divHeaderLeftSubMenuOptionsNewGroup'))

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Remove_inputGroupName'), 
    0)

//Group Name entry
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Remove_inputGroupName'))

WebUI.setText(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Remove_inputGroupName'), 
    'Automation Group')

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Remove_inputGroupTagline'), 
    0) 

//Group Tagline entery
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Remove_inputGroupTagline'))

WebUI.setText(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Remove_inputGroupTagline'), 
    'Welcome to the group')

//Click on Add participants
WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/img_Role_imgAddParticipants'), 
    0)

WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/img_Role_imgAddParticipants'))

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Comments_checkSelectAll'), 
    0)

//Click on Select All
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/input_Comments_checkSelectAll'))

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/span_Select All_imgSearchDoneInvite'), 
    0)

//Click on Done 
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/span_Select All_imgSearchDoneInvite'))

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/img_Database Backups_imgGroupProfileEdit'), 
    0)

//Click on browse image
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/img_Database Backups_imgGroupProfileEdit'))

//uploading file
String imagePath = 'C:\\Users\\latish\\Downloads\\HD images\\Groupimage.jpg'

WebUI.waitForElementClickable(findTestObject('Object Repository/Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Audio_divSelectorFile'), 
    0)

WebUI.uploadFile(findTestObject('Object Repository/Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Audio_divSelectorFile'), 
    imagePath)

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Browse_divSelectorURL'), 
    0)

//click on URL option
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Browse_divSelectorURL'))

WebUI.waitForElementClickable(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Welcome_divCreateGroup'), 
    0)
//Click on create button
WebUI.click(findTestObject('Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Welcome_divCreateGroup'))

//Clicking on group created
WebUI.waitForElementClickable(findTestObject('Object Repository/Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Search and add one to start a conversat_a42d94'),
	0)
WebUI.click(findTestObject('Object Repository/Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Search and add one to start a conversat_a42d94'))


//Validating by Group name on contact's row
WebUI.waitForElementVisible(findTestObject('Object Repository/Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Search and add one to start a conversat_a42d94'),10)

String actualName = WebUI.getText(findTestObject('Object Repository/Group_creation/Page_Aahlaad v1.9.12419.0  krishnatest.aahlaad.in/div_Search and add one to start a conversat_a42d94')).trim()
println("Actual name from UI: '" + actualName + "'")

assert actualName.contains('Automation Group') : "Expected text 'Automation Group' not found! Actual text: '${actualName}'"

WebUI.delay(3)

