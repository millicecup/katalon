package helper

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject


public class AppointmentHelper {

	@Keyword
	def login(String username, String passwordEncrypted) {
		// login reusable keyword
		WebUI.click(findTestObject('Page_CURA Healthcare Service/a_btn-make-appointment'))
		WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Username_1'), username)
		WebUI.setEncryptedText(findTestObject('Page_CURA Healthcare Service/input_Password_1'), passwordEncrypted)
		WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-login'))
	}

	@Keyword
	def selectProgram(String program) {
		// choose program type
		switch(program.toLowerCase()) {
			case 'medicaid':
				WebUI.click(findTestObject('Page_CURA Healthcare Service/input_radio_program_medicaid'))
				break
			case 'medicare':
				WebUI.click(findTestObject('Page_CURA Healthcare Service/input_radio_program_medicare'))
				break
			default:
				WebUI.click(findTestObject('Page_CURA Healthcare Service/input_radio_program_none'))
				break
		}
	}

	@Keyword
	def pickDate(String dayValue) {
		TestObject dynamicDay = new TestObject('dynamicDay')
		dynamicDay.addProperty("xpath", ConditionType.EQUALS, "//td[.='${dayValue}']")

		WebUI.click(findTestObject('Page_CURA Healthcare Service/span_glyphicon glyphicon-calendar'))

		WebUI.waitForElementClickable(dynamicDay, 10)
		WebUI.click(dynamicDay)
	}

	@Keyword
	def makeAppointment(String program, String comment, String dayValue) {
		// full appointment flow
		WebUI.click(findTestObject('Page_CURA Healthcare Service/a_btn-make-appointment_1'))
		selectProgram(program)
		WebUI.click(findTestObject('Page_CURA Healthcare Service/label_Apply for hospital readmission'))
		pickDate(dayValue)
		WebUI.setText(findTestObject('Page_CURA Healthcare Service/textarea_Comment'), comment)
		WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-book-appointment'))
		WebUI.click(findTestObject('Page_CURA Healthcare Service/a_Go to Homepage'))
	}
}