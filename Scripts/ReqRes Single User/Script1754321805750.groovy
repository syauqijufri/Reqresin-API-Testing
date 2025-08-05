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
import groovy.json.JsonSlurper as JsonSlurper
import org.openqa.selenium.Keys as Keys

def response = WS.sendRequest(findTestObject('Reqres Single User'))

// Validasi status code 200
WS.verifyResponseStatusCode(response, 200)

def json = new JsonSlurper().parseText(response.getResponseText())

assert json.data.containsKey('id')

assert json.data.containsKey('email')

assert json.data.containsKey('first_name')

assert json.data.containsKey('last_name')

assert json.data.containsKey('avatar')

WS.verifyElementPropertyValue(response, 'data.id', 1)

WS.verifyElementPropertyValue(response, 'data.email', 'george.bluth@reqres.in')

WS.verifyElementPropertyValue(response, 'data.first_name', 'George')

WS.verifyElementPropertyValue(response, 'data.last_name', 'Bluth')

assert json.support.containsKey('url')

assert json.support.text.contains('Content Caddy')

