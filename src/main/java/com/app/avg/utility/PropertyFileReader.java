/**
 * This class provides access to the configuration file defined for maintaining sql queries.
 * <p>
 * The configuration file is <code>sqlQueries.properties</code> and should be located in the classpath,accessible through <code>getResourceAsStream</code>, of the application.
 * <p>
 * If the file <code>sqlQueries.properties</code> is not found the an empty properties object is returned.
 * <p>
 * This class is a singleton
 */
package com.app.avg.utility;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Category;
import org.apache.log4j.Logger;

//import com.hul.rsunify.exception.RsUnifyException;

public class PropertyFileReader extends Properties {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * Name of the configuration file to load. This is fixed as &quot; <code>sqlQueries.properties</code>&quot;.
	 */
	public static final String CONFIG_FILE = "sqlQueries.properties";
	private static Category logger = null;
	static {
		logger = Logger.getLogger(PropertyFileReader.class.getName());
	}
	private static PropertyFileReader props = new PropertyFileReader();

	/**
	 * Constructs a new PropertyFileReader object.
	 * This constructor tries to load the file <code>sqlQueries.properties</code>. 
	 * It assumes that the properties file is located in the folder "config",accessible through
	 * <code>getResourceAsStream</code>, of the application.
	 * 
	 * @see #CONFIG_FILE
	 */
	private PropertyFileReader() {
		logger.info("Enter PropertyFileReader()");
		try {
			this.load(PropertyFileReader.CONFIG_FILE);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		logger.info("Exit PropertyFileReader()");
	} /* end constructor */

	/**
	 * Creator Method
	 * @return String the property
	 * @param String key
	 */
	public String getProperty(String key) {
		return super.getProperty(key);
	}

	/**
	 * Returns an instance of the PropertyFileReader
	 * 
	 * @return PropertyFileReader instance
	 */
	public static PropertyFileReader getInstance() {
		return props;
	}

	/**
	 * Loads the specified properties file.
	 * This method uses the <code>getClass().getResourceAsStream()</code> to load the file.
	 * @param fileName a string containing the propeties file name.
	 * @exception RsUnifyException in case of errors during loading the specified fileName.
	 */
	private void load(String fileName) throws Exception {
		logger.debug("Parameter filname ="+fileName);
		try {
			super.load(PropertyFileReader.class.getResourceAsStream("/" + fileName));
		} catch (IOException io) {
			logger.error("Failed loading the " + fileName + " file", io);
			throw new Exception(io);
		} // end try-catch
	} // end load
} // end PropertyFileReader

