import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.mycompany.utilities.FileUtility
import com.kms.katalon.core.model.FailureHandling as FailureHandling
//import com.katalon.testcloud.CameraImageInjectionExecutor
//
//
//CameraImageInjectionExecutor imageInjection = new CameraImageInjectionExecutor()
//imageInjection.injectImage('penguin.jpeg')


CustomKeywords.'com.katalon.testcloud.CameraImageInjectionExecutor.injectImage'('penguin.jpeg')

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Capture'), 0)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Allow'), 5, FailureHandling.OPTIONAL)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/PhotoCapture'), 0)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Use Photo'), 0)

Mobile.takeScreenshot()

CustomKeywords.'com.katalon.testcloud.CameraImageInjectionExecutor.injectImage'('astronaut.png')

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Capture'), 0)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Allow'), 3, FailureHandling.OPTIONAL)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/PhotoCapture'), 0)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Use Photo'), 0)

Mobile.takeScreenshot()

CustomKeywords.'com.katalon.testcloud.CameraImageInjectionExecutor.injectImage'('puppy.png')

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Capture'), 0)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Allow'), 3, FailureHandling.OPTIONAL)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/PhotoCapture'), 0)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Use Photo'), 0)

Mobile.takeScreenshot()



@com.kms.katalon.core.annotation.SetUp
def setup() {
//	String app = FileUtility.getAbsolutePath("App/SampleCameraAppLT.ipa")
	String app = System.getProperty("user.dir") + File.separator + 'App/SampleCameraAppLT.ipa'
	Mobile.startApplication(app, false)
}

@com.kms.katalon.core.annotation.TearDown
def tearDown() {
	Mobile.closeApplication()
}

