package feature

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import java.time.LocalDate
import java.time.format.DateTimeFormatter

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.builtin.VerifyElementPresentKeyword
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import pages.DashboardPage
import pages.HomePage


// Main class untuk fitur Make Appointment
public class MakeAppointmen {

	// Deklarasi variabel untuk akses halaman dashboard dan homepage
	DashboardPage dashboard
	HomePage home
	String pathData
	int dataRow

	/* 
	 * Constructor kelas ini: ketika class MakeAppointmen dibuat, 
	 * otomatis bikin objek dari DashboardPage & HomePage 
	 */
	public MakeAppointmen() {
		this.dashboard = new DashboardPage()
		this.home = new HomePage()
		this.pathData = pathData
		this.dataRow = dataRow
	}

	// Fungsi utama untuk mem-booking appointment (pakai data dari file/path tertentu dan baris data tertentu)
	void bookAppointment(String pathData, int dataRow) {

		// Pertama login dulu ke aplikasi (mengambil dari private void)
		this.loginCura(pathData, dataRow)

		dashboard.selectFacility()
		dashboard.checkboxApply()
		dashboard.clickHealthcareProgram()

		// date picker
		this.datePicker(pathData, dataRow)

		dashboard.inputComment(pathData, dataRow)

		WebUI.delay(5)
		dashboard.clickBookAppointment()

		// Verifikasi: pastikan halaman yang muncul setelah booking punya elemen tertentu (misal header)
		boolean verifyBookAppointment = WebUI.verifyElementPresent(findTestObject('Object Repository/TEXT_HEADER'), dataRow)
	}

	// Fungsi login privat (cuma bisa diakses dari dalam class ini)
	private void loginCura(String pathData, int dataRow) {
		home.loginPage(pathData, dataRow)

		boolean verifyText = WebUI.verifyElementPresent(findTestObject('Object Repository/TEXT_VERIFY'), 2)
	}

	private void datePicker(String pathData, int dataRow) {
		// Ambil string tanggal dari test data
		String date = findTestData(pathData).getValue('VISIT_DATE', dataRow)  // misalnya: "31/07/2025"

		// Konversi string ke LocalDate (format sesuai Excel)
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
		LocalDate visitDate = LocalDate.parse(date, formatter)

		// Ambil hanya "day"-nya (tanpa nol depan)
		String day = visitDate.format(DateTimeFormatter.ofPattern("d"))

		// Klik
		WebUI.click(findTestObject('Object Repository/INPUT_VISIT_DATE'), FailureHandling.STOP_ON_FAILURE)
		WebUI.delay(5)

		// Buat dan klik tanggal sesuai
		TestObject dynamicDate = new TestObject()
		dynamicDate.addProperty("xpath", ConditionType.EQUALS, "//td[contains(@class, 'day') and text()='${day}']")

		WebUI.click(dynamicDate)
	}
}
