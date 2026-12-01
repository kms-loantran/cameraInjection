package com.mycompany.utilities

import java.nio.charset.StandardCharsets

import org.apache.commons.io.FileUtils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration


public class FileUtility {
	@Keyword
	public static String getAbsolutePath(String partialFilePath) {
		return new File(RunConfiguration.getProjectDir() + '/' + partialFilePath).getCanonicalPath()
	}



	private String readFile(String path) {
		try {
			return FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
}
