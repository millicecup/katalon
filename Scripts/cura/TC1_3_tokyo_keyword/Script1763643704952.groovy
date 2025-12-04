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
import java.time.LocalDate
import java.time.format.DateTimeFormatter

WebUI.openBrowser('')

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

// calculate date + 3 days
int offsetDays = 3
LocalDate dateValue = LocalDate.now().plusDays(offsetDays)
String dayValue = dateValue.format(DateTimeFormatter.ofPattern("d"))

// login 
CustomKeywords.'helper.AppointmentHelper.login'('John Doe', 'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

// appointment 1
CustomKeywords.'helper.AppointmentHelper.makeAppointment'('medicaid', 'tokyo medicaid', dayValue)

// calculate date + 5 days
LocalDate dateValue2 = LocalDate.now().plusDays(5)
String dayValue2 = dateValue2.format(DateTimeFormatter.ofPattern("d"))

// appointment 2
CustomKeywords.'helper.AppointmentHelper.makeAppointment'('none', 'tokyo none', dayValue2)

// calculate date + 10 days
LocalDate dateValue3 = LocalDate.now().plusDays(10)
String dayValue3 = dateValue3.format(DateTimeFormatter.ofPattern("d"))

// appointment 3
CustomKeywords.'helper.AppointmentHelper.makeAppointment'('medicare', 'tokyo medicare', dayValue3)

WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a_menu-toggle'))

WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a_History'))

WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a_menu-toggle'))

WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a_Logout'))