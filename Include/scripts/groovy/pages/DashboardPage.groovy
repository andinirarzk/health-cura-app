package pages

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

public class DashboardPage {

	void selectFacility() {
		WebUI.selectOptionByValue(findTestObject('Object Repository/SELECT_FACILITY'), "Hongkong CURA Healthcare Center", false)
	}

	void checkboxApply() {
		WebUI.click(findTestObject('Object Repository/CHECKBOX_APPLY'), FailureHandling.STOP_ON_FAILURE)
	}

	void clickHealthcareProgram() {
		WebUI.click(findTestObject('Object Repository/RADIO_BUTTON_HEALTHCARE_PROGRAM'), FailureHandling.STOP_ON_FAILURE)
	}

	void inputVisitDate(String pathData, int dataRow) {
		String visitDate = findTestData(pathData).getValue("VISIT_DATE", dataRow)
		WebUI.click(findTestObject('Object Repository/INPUT_VISIT_DATE'), FailureHandling.STOP_ON_FAILURE)
		WebUI.sendKeys(findTestObject('Object Repository/INPUT_VISIT_DATE'), visitDate)
	}

	void inputComment(String pathData, int dataRow) {
		String comment = findTestData(pathData).getValue("COMMENT", dataRow)
		WebUI.click(findTestObject('Object Repository/TEXT_AREA_COMMENT'), FailureHandling.STOP_ON_FAILURE)
		WebUI.setText(findTestObject('Object Repository/TEXT_AREA_COMMENT'), comment)
	}

	void clickBookAppointment() {
		WebUI.click(findTestObject('Object Repository/BUTTON_BOOK_APPOINTMENT'), FailureHandling.STOP_ON_FAILURE)
	}
}
