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

WebUI.openBrowser('' // Launches an empty browser
    )

WebUI.navigateToUrl('https://test.aahlaad.in:2100/' // Opens your test site
    )

WebUI.maximizeWindow( // Maximizes browser window for visibility
    )
	
// Out of loop because for 2nd iterattion this will not be available for click
WebUI.click(findTestObject('SignUp/Page_Saarathy/img_Click here to reload_imgLogo') // Clicks on the logo (if needed)
	)

// Define how many users you want to create
int numOfUsers = 5 //  change this number as needed (e.g., 10)

// Loop to repeat signup for each user
for (int i = 3; i <= numOfUsers; i++) {
    // Step 1: Generate unique user details
    String userName = 'AutoUser' + i // Creates AutoUser1, AutoUser2, etc.

    String password = '123456' // Static password (can randomize if needed)

    String tagline = 'Welcome' // Static tagline for all users

    // Step 3: Navigate to Sign-Up form 
    //WebUI.click(findTestObject('SignUp/Page_Saarathy/img_Click here to reload_imgLogo') // Clicks on the logo (if needed)
     //   )

    WebUI.click(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/div_Sign In_tabSignUp') // Opens Sign-Up tab
        )

    // Step 4: Fill out signup form fields
    // --- Name field ---
    WebUI.clearText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Name_inputContentName') // Clear any old text
        )

    WebUI.setText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Name_inputContentName'), userName // Enter generated username
        )

    // --- Password field ---
    WebUI.clearText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Password_inputContentPassword') // Clear old text
        )

    WebUI.setText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Password_inputContentPassword'), password // Enter password
        )

    // --- Confirm Password field ---
    WebUI.clearText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Confirm Password_inputContentCPassword') // Clear old text
        )

    WebUI.setText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Confirm Password_inputContentCPassword'), password // Enter password again
        )

    // --- Tagline field ---
    WebUI.clearText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Tagline_inputContentTagline') // Clear old text
        )

    WebUI.setText(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Tagline_inputContentTagline'), tagline // Enter tagline
        )

    // Step 5: Submit the form (Click on Sign-Up button)
    WebUI.click(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/input_Password Policy_imgContentLogin'))

    // Step 6: Optional - Wait and verify message
    WebUI.delay(5// Small delay to allow page to load or process signup
        )
	
	WebUI.click(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/Page_Aahlaad v1.9.12340.0/img_Name (nametest.aahlaad.in)Please enter Captcha displayed_imgCaptchaSubmit'))
	
    WebUI.verifyTextPresent('UserRegistered!', false, FailureHandling.OPTIONAL // Checks if "Sign up" text appears (you can change text to success message)
        )

    // Step 7: Print confirmation message in console
    println('Successfully created user: ' + userName)
	
	WebUI.waitForElementVisible(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/div_Sign In_tabSignUp'), 10)
	WebUI.click(findTestObject('SignUp/Page_Aahlaad v1.9.12340.0/div_Sign In_tabSignUp'))
	WebUI.delay(2)
}

    // close browser after all the iterations execution
WebUI.closeBrowser()


