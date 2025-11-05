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
import org.openqa.selenium.chrome.ChromeOptions as ChromeOptions
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory

// --- ChromeOptions setup ---
ChromeOptions options = new ChromeOptions()

Map<String, Object> prefs = new HashMap() 

prefs.put('profile.default_content_setting_values.media_stream_camera', 1)

prefs.put('profile.default_content_setting_values.media_stream_mic', 1)

prefs.put('profile.default_content_setting_values.geolocation', 1)

prefs.put('profile.default_content_setting_values.notifications', 1)

prefs.put('profile.default_content_setting_values.clipboard', 1)

prefs.put('profile.default_content_setting_values.automatic_downloads', 1)

options.setExperimentalOption('prefs', prefs) 

// Launch Chrome with custom settings
DriverFactory.changeWebDriver(new org.openqa.selenium.chrome.ChromeDriver(options))

// Continue with your flow
WebUI.navigateToUrl('https://test.aahlaad.in:2100/')

WebUI.maximizeWindow() 

WebUI.click(findTestObject('Object Repository/Page_Saarathy/img_Click here to reload_imgLogo'))

WebUI.setText(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/input_Username_inputContentUsername'), 'a')

WebUI.click(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/img_Username_spanClearUserName'))

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/input_Password_inputContentPassword'), 
    'J7R4ejOak4Y=')

WebUI.click(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/img_Password_spanClearPassword'))

WebUI.setText(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/input_Username_inputContentUsername'), 'Krishna')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/input_Password_inputContentPassword'), 
    'HCROUhTHeo8=')

WebUI.click(findTestObject('Object Repository/Page_Aahlaad v1.9c.12235.0/input_Policy URL_imgContentLogin'))

WebUI.click(findTestObject('Captcha_input/Page_Aahlaad v1.9.12470.0/input_(krishnatest.aahlaad.in)Please enter Captcha displayed_inputCaptchaText'))

WebUI.setText(findTestObject('Captcha_input/Page_Aahlaad v1.9.12470.0/input_(krishnatest.aahlaad.in)Please enter Captcha displayed_inputCaptchaText'), 
    '9191')

WebUI.delay(10)

WebUI.click(findTestObject('Page_Aahlaad v1.9c.12235.0/img_(krishnatest.aahlaad.in)Please enter Captcha displayed_imgCaptchaSubmit'))

//WebUI.waitForElementVisible(findTestObject('Object Repository/Sign-in sucessful message/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_x_divMessagebox'), 10)
//String actualMessage = WebUI.getText(findTestObject('Object Repository/Sign-in sucessful message/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_x_divMessagebox'))
//WebUI.comment("Message displayed: " + actualMessage)
//if (actualMessage.contains('How are you')) {
//	WebUI.comment('✅ Login successful message validated.')
//} else if (actualMessage.contains('Invalid username or password')) {
//	WebUI.comment('❌ Invalid credentials message validated.')
//} else {
//	WebUI.comment('⚠️ Unexpected message: ' + actualMessage)
//}
WebUI.verifyElementText(findTestObject('Object Repository/Sign-in sucessful message/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_x_divMessagebox'), 
    'To install Saarathy App, choose "Install App" from help menu\nx')

String actual = WebUI.getText(findTestObject('Object Repository/Sign-in sucessful message/Page_Aahlaad v1.9c.12235.0  krishnatest.aahlaad.in/div_x_divMessagebox'))

WebUI.verifyMatch(actual, '.*To install Saarathy App, choose "Install App" from help menu\nx.*', true // regex match, ignore case
    )

