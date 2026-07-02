package com.app.avg.utility;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Scanner;

public class SystemUtils {

	/**
	 * Coerce a native-query scalar result to {@link BigInteger}.
	 *
	 * <p>Hibernate 6 returns {@code Long} (not {@code BigInteger}) for native
	 * {@code COUNT(*)} / {@code MAX(...)} on MySQL, which broke the previous
	 * {@code (BigInteger)} casts. Routing those results through this helper keeps
	 * the callers' declared {@code BigInteger} types (and their {@code .intValue()}
	 * usage) working. Returns {@code null} for a {@code null} result.
	 */
	public static BigInteger bigInt(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof BigInteger) {
			return (BigInteger) value;
		}
		return BigInteger.valueOf(((Number) value).longValue());
	}

	/** Coerce a native-query scalar result to {@link Integer} (see {@link #bigInt}). */
	public static Integer intVal(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof Integer) {
			return (Integer) value;
		}
		return ((Number) value).intValue();
	}

	public static String hostName = "";
	public static String osName = "";
	public static String osVersion = "";
	public static String osManufacturer = "";
	public static String systemType = "";
	public static String noOfProcessors = "";
	public static String processorType = "";
	public static String biosVersion = "";
	public static float totalPhysicalMemory;

	static {
		try {
			long startTime = System.currentTimeMillis();
			long endTime = (long) 0.0;
			Process p = Runtime.getRuntime().exec("systeminfo");
			Scanner scan = new Scanner(p.getInputStream());
			float availablePhysicalMemory = 0;
			while (scan.hasNext()) {
				String temp = scan.nextLine();
				if (temp.startsWith("Total Physical Memory:")) {
					totalPhysicalMemory = Float.parseFloat(temp.split(":")[1].trim().split("\\s")[0].replaceAll(",", "")) / 1024;
				}
				if (temp.startsWith("Available Physical Memory:")) {
					availablePhysicalMemory = Float.parseFloat(temp.split(":")[1].trim().split("\\s")[0].replaceAll(",", "")) / 1024;
				}
				if (temp.startsWith("Host Name:")) {
					hostName = temp.split(":")[1].trim().split("\\s")[0].replaceAll(",", "");
				}
				if (temp.startsWith("OS Name:")) {
					osName = temp.split(":")[1].trim();
				}
				if (temp.startsWith("OS Version:")) {
					osVersion = temp.split(":")[1].trim();
				}
				if (temp.startsWith("OS Manufacturer:")) {
					osManufacturer = temp.split(":")[1].trim();
				}
				if (temp.startsWith("System Type:")) {
					systemType = temp.split(":")[1].trim();
				}
				if (temp.startsWith("Processor(s):")) {
					noOfProcessors = temp.split(":")[1].trim();
				}
				if (temp.startsWith("BIOS Version:")) {
					biosVersion = temp.split(":")[1].trim();
				}
				if (temp.contains("[01]:")) {
					processorType = temp.split(":")[1].trim();
				}
			} /*
				 * +(totalPhysicalMemory-availablePhysicalMemory));
				 */
			endTime = System.currentTimeMillis();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void main(String[] args) throws IOException {
		new SystemUtils();
		/*
		long startTime = System.currentTimeMillis();
		long endTime = (long) 0.0;
		Process p = Runtime.getRuntime().exec("systeminfo");
		Scanner scan = new Scanner(p.getInputStream());
		
		float totalPhysicalMemory = 0;
		float availablePhysicalMemory = 0;
		while (scan.hasNext()) {
			String temp = scan.nextLine();
			if (temp.startsWith("Total Physical Memory:")) {
				totalPhysicalMemory = Float.parseFloat(temp.split(":")[1].trim().split("\\s")[0].replaceAll(",", ""))
						/ 1024;
			}
			if (temp.startsWith("Available Physical Memory:")) {
				availablePhysicalMemory = Float
						.parseFloat(temp.split(":")[1].trim().split("\\s")[0].replaceAll(",", "")) / 1024;
			}
			if (temp.startsWith("Host Name:")) {
				hostName = temp.split(":")[1].trim().split("\\s")[0].replaceAll(",", "");
			}
			if (temp.startsWith("OS Name:")) {
				osName = temp.split(":")[1].trim();
			}
			if (temp.startsWith("OS Version:")) {
				osVersion = temp.split(":")[1].trim();
			}
			if (temp.startsWith("OS Manufacturer:")) {
				osManufacturer = temp.split(":")[1].trim();
			}
			if (temp.startsWith("System Type:")) {
				systemType = temp.split(":")[1].trim();
			}
			if (temp.startsWith("Processor(s):")) {
				noOfProcessors = temp.split(":")[1].trim();
			}
			if (temp.startsWith("BIOS Version:")) {
				biosVersion = temp.split(":")[1].trim();
			}
			if (temp.contains("[01]:")) {
				processorType = temp.split(":")[1].trim();
			}
		} 
			 
		endTime = System.currentTimeMillis();
		*/}
}
