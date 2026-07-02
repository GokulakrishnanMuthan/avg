package com.app.avg.utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class SystemProperties {
	
	private static final String baseDirPropName = "install.dir.path";
	
	private static final String contextPathPropName = "context.path";
	
	private static final String uploadDirPropName = "upload.dir.path";
	
	private static final String serverTimeZone = "server.timezone";
	
	private static String upload = null;
		
	private Properties props = null;
	
	public String SystemPropertie(String propsFilePath) {
		
		try {
			props = new Properties();
			File propsFile = new File(propsFilePath);
			
			if(!propsFile.isFile()) {
				throw new Exception("Property file not found.");
			}
			props.load(new FileInputStream(propsFile));
			
			IConstants.APP_BASE_DIR = getVal(baseDirPropName);
			
			upload = IConstants.APP_BASE_DIR + getVal(uploadDirPropName);
			
			File file = new File(getUploadFilePath());
			if(!file.isDirectory()){
				file.mkdir();
			}
			file = null;
			
			/*file = new File(getUploadFilePath());
			if(!file.isDirectory()){
				file.mkdir();
			}*/
			
			file = null;
			file = new File(getAbsoluteBaseDirPath());
			if(!file.isDirectory()) {
				file.mkdirs();
			}
			file = null;
			
						
		} catch (Exception e) {
			// TODO: handle exception
		}
		return propsFilePath;
	}
	
	public String getAbsoluteBaseDirPath() {
		return getVal(baseDirPropName);
	}
	
	public String getContextPath() {
		return getVal(contextPathPropName);
	}
	
	public String getFullContextUrl() {
		String url = getVal("context.protocol") + "://" + getVal("context.domain");
		if(getVal("context.port") != null && getVal("context.port").length() > 0)
			url += getVal("context.port");
		return url;
	}
	
	private String getVal(String propName) {
		String val = props.getProperty(propName);
		if(val == null)
			return val;
		val = val.trim();
		return val;
	}
	
	public static String getUploadFilePath() {
		return upload;
	}
	
	public String getServerTimeZone() {
		return getVal(serverTimeZone);
	}
	
}
