package com.katalon.testcloud

import com.kms.katalon.core.annotation.Keyword


public class CameraImageInjectionExecutor {
	/**
	 * Injects an image from "Data Files/TestCloud" into the camera for testing purposes.
	 *
	 * @param fileName The name of the file to inject.
	 * @return true if the injection was successful, false if there was an error.
	 */
	@Keyword
	def injectImage(String fileName) {}
}
