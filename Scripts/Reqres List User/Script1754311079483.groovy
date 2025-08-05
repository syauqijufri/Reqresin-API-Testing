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
import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

def response = WS.sendRequest(findTestObject('Reqres List User'))

// Validasi status code 200
WS.verifyResponseStatusCode(response, 200)

// Validasi isi response 
WS.verifyElementPropertyValue(response, 'page', 1)

WS.verifyElementPropertyValue(response, 'per_page', 6)

WS.verifyElementPropertyValue(response, 'total', 12)

WS.verifyElementPropertyValue(response, 'total_pages', 2)

// Parse response jadi JSON
def json = new JsonSlurper().parseText(response.getResponseText())

// Loop setiap elemen di dalam array 'data'
json.data.eachWithIndex { item, index ->
    assert item.containsKey('id') : "Item ke-${index} tidak memiliki properti 'id'"
    assert item.containsKey('email') : "Item ke-${index} tidak memiliki properti 'name'"
	assert item.containsKey('first_name') : "Item ke-${index} tidak memiliki properti 'first_name'"
	assert item.containsKey('last_name') : "Item ke-${index} tidak memiliki properti 'last_name'"
	assert item.containsKey('avatar') : "Item ke-${index} tidak memiliki properti 'avatar'"
}

