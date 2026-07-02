package com.app.avg.jasperreports.dao.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Session;
import org.hibernate.SessionFactory;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.app.avg.entity.SalesTransactionHeader;
import com.app.avg.jasperreports.dao.JasperReportDao;
import com.app.avg.jasperreports.dao.constant.JasperReportConstant;
import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.purchase.model.PurchaseVO;
import com.app.avg.salestransaction.dao.constant.SalesTransactionConstant;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.utility.DigitToWordUtil;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRPrintPage;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleWriterExporterOutput;
import net.sf.jasperreports.export.SimpleTextReportConfiguration;
import net.sf.jasperreports.export.SimpleTextExporterConfiguration;

@Repository("jasperReportDao")
@Transactional
public class JasperReportDaoImpl implements JasperReportDao {

	private Logger logger = Logger.getLogger(JasperReportDaoImpl.class);
	public static final String REPORT_FOLDERNAME = "reports";
	private static String FILE_TEMPDOWNLOAD_PATH = "";
	public static String JASPER_TEMPLATE_REPORT = "";
	
	@Autowired
	private SessionFactory sessionFactory;
	
	/**
	 * Get Hibernate Session Factory
	 * 
	 * @return SessionFactory - Hibernate Session Factory
	 */
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	@SuppressWarnings("unchecked")
	@Override
	public File viewDateWiseInvoiceReports(String fromDate,String toDate,String reportType,HttpSession userBean) throws Exception {

		JASPER_TEMPLATE_REPORT = "//jasper//Invoice_Reports2.jasper"; 
		String reportPath = ""; 
		SalesTransactionVO salesvo = new SalesTransactionVO();
		FileOutputStream output = null; File file = null; 
//		String reportType = "pdf";
		Session session = sessionFactory.openSession(); 
		try {
			
			String fdate[]=fromDate.split("/");
			String fdateval=fdate[1]+"/"+fdate[0]+"/"+fdate[2];
			
			String tdate[]=toDate.split("/");
			String tdateval=tdate[1]+"/"+tdate[0]+"/"+tdate[2];
			
			
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("fromDate", fdateval);
			params.put("toDate", tdateval);
			List<JasperReportVO> transactionList = new ArrayList<>(); 
			List<JasperReportVO> transactionSummary = new ArrayList<>(); 

			URL japerFileURL = this.getClass().getClassLoader().getResource(JASPER_TEMPLATE_REPORT);
			String fileName = "";
			transactionList = session.createNativeQuery(JasperReportConstant.GET_DATEWISE_INVOICE_LIST)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
		
			System.out.println("transactionList---"+transactionList.size());
			transactionSummary = session.createNativeQuery(JasperReportConstant.GET_DATEWWISE_INVOICE_SUMMARYlIST)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			for(JasperReportVO tt : transactionSummary){
				tt.setSummaryList(transactionSummary);
				transactionList.add(tt);
			}
			try {
				fileName = URLDecoder.decode(japerFileURL.getFile(), "UTF-8");
			} catch (UnsupportedEncodingException e) {
			}
			
			System.out.println("transactionList- 1111111--"+transactionList.size());
			JasperPrint jp = JasperFillManager.fillReport(fileName, params, new JRBeanCollectionDataSource(transactionList));
			// 6. Create an output byte stream where data will be written
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			// 7. Export report
			Date curDate = new Date();
			String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
			String fName = "Sales_Register_" + dateString + "." + reportType;
			String relativeWebPath = "/" + REPORT_FOLDERNAME;
			FILE_TEMPDOWNLOAD_PATH = userBean.getServletContext().getRealPath(relativeWebPath) + File.separator;
			File rptdir = new File(FILE_TEMPDOWNLOAD_PATH);
			if (!rptdir.exists()) {
				rptdir.mkdir();
			}
			reportPath = FILE_TEMPDOWNLOAD_PATH + fName;		
			file = new File(reportPath);
			if (reportType.equals("pdf")) {
				output = new FileOutputStream(file);
				JasperExportManager.exportReportToPdfStream(jp, output);
			} else if (reportType.equals("xlsx")) {
				output = new FileOutputStream(file);
				// JasperReports 6 exporter API (replaces the removed JRTextExporterParameter).
				JRTextExporter exporter = new JRTextExporter();
				exporter.setExporterInput(new SimpleExporterInput(jp));
				exporter.setExporterOutput(new SimpleWriterExporterOutput(output));
				// Report-level settings (char grid): SimpleTextReportConfiguration
				SimpleTextReportConfiguration reportConfig = new SimpleTextReportConfiguration();
				reportConfig.setCharWidth(5.55f);
				reportConfig.setCharHeight(11.9f);
				exporter.setConfiguration(reportConfig);
				// Exporter-level settings (separators): SimpleTextExporterConfiguration
				SimpleTextExporterConfiguration exporterConfig = new SimpleTextExporterConfiguration();
				exporterConfig.setPageSeparator(String.valueOf((char) 12));
				exporterConfig.setLineSeparator("\r\n");
				exporter.setConfiguration(exporterConfig);
				exporter.exportReport();
				output.flush();
				file = removeEmptyLines(file);
			}
			salesvo.setValid(true);
			salesvo.setErrorMsg("Sucessfully generated Sales details");

			// 8. Write to reponse stream
		} catch (JRException jre) {
			System.out.println(jre.getMessage());
			salesvo.setErrorMsg(jre.getMessage());
				logger.info("Unable to process download (JRException) "); throw new
				Exception("Unable to process download (JRException) :: " + jre.getMessage());
			} 
		catch (Exception e) { 
			System.out.println(e.getMessage());
			salesvo.setErrorMsg(e.getMessage());
			logger.info("Unable to process download"); 
			throw new Exception("Unable to process download :: " + e.getMessage()); 
			} finally {
				if(output != null){ 
					output.close(); 
					} 
				}
		return file;
		}
	
	private File removeEmptyLines(File file) throws FileNotFoundException {
		Scanner sf = new Scanner(file);
		File mfile = new File(file.getAbsolutePath().replaceAll(".txt", "1.txt"));
		PrintStream write = new PrintStream(mfile);
		while (sf.hasNextLine()) {
			String line = sf.nextLine();
			if(line.contains("--------------------------------------------------"))
				line = line.replaceAll(" ", "-").substring(0, line.length());
			if (line.contains(String.valueOf((char)12)) || line.trim().length() > 0)
				write.println(line);
		}
		sf.close();
		write.close();
		file.delete();
		return mfile;
	}

	@SuppressWarnings("unchecked")
	@Override
	public JasperReportVO viewDateWiseInvoiceExcelReports(String fromDate, String toDate, HttpSession userBean) throws Exception {
		logger.info("inside get Sales invoice excel list");
		Session session = sessionFactory.openSession();
		JasperReportVO salesExcelDetailsVo = new JasperReportVO();
		List<JasperReportVO> transactionExcelList = new ArrayList<>(); 
		List<JasperReportVO> companyDetailsList = new ArrayList<>(); 
		int i = 0;
		try {
			transactionExcelList = session.createNativeQuery(JasperReportConstant.GET_SALES_EXCEL_DETAILS)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			
			companyDetailsList = session.createNativeQuery(JasperReportConstant.GET_COMPANY_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			//			  // Create a Workbook
			Workbook workbook = new XSSFWorkbook(); // new HSSFWorkbook() for generating `.xls` file

			/* CreationHelper helps us create instances of various things like DataFormat, 
		           Hyperlink, RichTextString etc, in a format (HSSF, XSSF) independent way */
			CreationHelper createHelper = workbook.getCreationHelper();

			// Create a Sheet
			Sheet sheet = workbook.createSheet("SalesRegister");
			// Create a Row
			Row companyDetailsRow = sheet.createRow(0);
			for(JasperReportVO ch:companyDetailsList) {
				Row row = sheet.createRow(0);
				row.createCell(0).setCellValue(ch.getCompanyDetails());
			}
			
			Row headerRow = sheet.createRow(1);
			XSSFRow rowhead = (XSSFRow) sheet.createRow((short)1);
			rowhead.createCell(0).setCellValue("Date");
			rowhead.createCell(1).setCellValue("Receipt No");
			rowhead.createCell(2).setCellValue("Total Amount");
			rowhead.createCell(3).setCellValue("Cash");
			rowhead.createCell(4).setCellValue("Card");
			rowhead.createCell(5).setCellValue("Cheque");
			rowhead.createCell(6).setCellValue("NEFT");
			rowhead.createCell(7).setCellValue("Books");
			rowhead.createCell(8).setCellValue("Photos");
			rowhead.createCell(9).setCellValue("CDs");
			rowhead.createCell(10).setCellValue("Beeds");
			rowhead.createCell(11).setCellValue("Bags");
			rowhead.createCell(12).setCellValue("Miscellaneous");
			int rowNum = 2;

			for(JasperReportVO rh:transactionExcelList) {
				Row row = sheet.createRow(rowNum++);
				row.createCell(0).setCellValue(rh.getTransactionDate());
				row.createCell(1).setCellValue(rh.getInvoiceNo());
				row.createCell(2).setCellValue(rh.getTotalAmount());
				row.createCell(3).setCellValue(rh.getCashAmt());
				row.createCell(4).setCellValue(rh.getCardAmt());
				row.createCell(5).setCellValue(rh.getChequeAmt());
				row.createCell(6).setCellValue(rh.getNeftAmt());
				row.createCell(7).setCellValue(rh.getBooks_Total());
				row.createCell(8).setCellValue(rh.getPhotos_Total());
				row.createCell(9).setCellValue(rh.getCd_Total());
				row.createCell(10).setCellValue(rh.getBeeds());
				row.createCell(11).setCellValue(rh.getBags());
				row.createCell(12).setCellValue(rh.getPkgfwdcharges());
			}
			Properties prop = new Properties();
			InputStream input = null;
			String filename = "config.properties";

			input = JasperReportDaoImpl.class.getClassLoader().getResourceAsStream(filename);
			if(input==null){
			}
			//load a properties file from class path, inside static method
			prop.load(input);

			//get the property value and print it out
			File file = new File(prop.getProperty("upload.salesRegisterExcel.path"));
			FileOutputStream output = null;
			Date curDate = new Date();
			String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
			String fName = "SalesRegisterExcel" + dateString + ".xlsx";
			// Write the output to a file
			FileOutputStream fileOut = new FileOutputStream(file +"/"+fName);
			
			/*FacesContext fc = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) fc.getExternalContext().getResponse();
			response.reset();
			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition","attachment;filename="+fName);*/
			
			workbook.write(fileOut);
			fileOut.close();
//			userBean.setHeader("Content-disposition", "attachment;filename=" + fileName);
//			userBean.setHeader("charset", "iso-8859-1");
//			userBean.setContentType(contentType);
//			userBean.setContentLength(file.length);
//			userBean.setStatus(HttpServletResponse.SC_OK);
	        
			salesExcelDetailsVo.setValid(true);
			salesExcelDetailsVo.setUrl(fName);
		
		} catch (Exception e){
			salesExcelDetailsVo.setValid(false);
			salesExcelDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Sales excel details : \n" + e.getMessage());
		}
		return salesExcelDetailsVo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public JasperReportVO getPurchaseExcelDetails(String fromDate, String toDate, HttpSession userBean)
			throws Exception {
		logger.info("inside get Purchase invoice excel list");
		Session session = sessionFactory.openSession();
		JasperReportVO purchaseInvExcelDetailsVo = new JasperReportVO();
		List<JasperReportVO> transactionExcelList = new ArrayList<>(); 
		List<JasperReportVO> companyDetailsList = new ArrayList<>(); 
		int i = 0;
		try {
			transactionExcelList = session.createNativeQuery(JasperReportConstant.GET_PURCHASE_EXCEL_DETAILS)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			
			companyDetailsList = session.createNativeQuery(JasperReportConstant.GET_COMPANY_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			// Create a Workbook
			Workbook workbook = new XSSFWorkbook(); // new HSSFWorkbook() for generating `.xls` file

			/* CreationHelper helps us create instances of various things like DataFormat, 
		           Hyperlink, RichTextString etc, in a format (HSSF, XSSF) independent way */
			CreationHelper createHelper = workbook.getCreationHelper();

			// Create a Sheet
			Sheet sheet = workbook.createSheet("PurchaseOrder");
			// Create a Row
			Row companyDetailsRow = sheet.createRow(0);
			for(JasperReportVO ch:companyDetailsList) {
				Row row = sheet.createRow(0);
				row.createCell(0).setCellValue(ch.getCompanyDetails());
			}
			
			Row headerRow = sheet.createRow(1);
			XSSFRow rowhead = (XSSFRow) sheet.createRow((short)1);
			rowhead.createCell(0).setCellValue("Order Date");
			rowhead.createCell(1).setCellValue("Order No");
			rowhead.createCell(2).setCellValue("Total Amount");
			rowhead.createCell(3).setCellValue("Cash");
			rowhead.createCell(4).setCellValue("Card");
			rowhead.createCell(5).setCellValue("Cheque");
			rowhead.createCell(6).setCellValue("NEFT");
			rowhead.createCell(7).setCellValue("Books");
			rowhead.createCell(8).setCellValue("Photos");
			rowhead.createCell(9).setCellValue("CDs");
			rowhead.createCell(10).setCellValue("Beeds");
			rowhead.createCell(11).setCellValue("Bags");
//			rowhead.createCell(12).setCellValue("Miscellaneous");
			int rowNum = 2;

			for(JasperReportVO rh:transactionExcelList) {
				Row row = sheet.createRow(rowNum++);
				row.createCell(0).setCellValue(rh.getTransactionDate());
				row.createCell(1).setCellValue(rh.getInvoiceNo());
				row.createCell(2).setCellValue(rh.getTotalAmount());
				row.createCell(3).setCellValue(rh.getCashAmt());
				row.createCell(4).setCellValue(rh.getCardAmt());
				row.createCell(5).setCellValue(rh.getChequeAmt());
				row.createCell(6).setCellValue(rh.getNeftAmt());
				row.createCell(7).setCellValue(rh.getBooks_Total());
				row.createCell(8).setCellValue(rh.getPhotos_Total());
				row.createCell(9).setCellValue(rh.getCd_Total());
				row.createCell(10).setCellValue(rh.getBeeds());
				row.createCell(11).setCellValue(rh.getBags());
//				row.createCell(12).setCellValue(rh.getPkgfwdcharges());
			}
			Properties prop = new Properties();
			InputStream input = null;
			String filename = "config.properties";

			input = JasperReportDaoImpl.class.getClassLoader().getResourceAsStream(filename);
			if(input==null){
			}
			//load a properties file from class path, inside static method
			prop.load(input);

			//get the property value and print it out
			File file = new File(prop.getProperty("upload.purchaseRegisterExcel.path"));
			FileOutputStream output = null;
			Date curDate = new Date();
			String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
			String fName = "PurchaseOrderExcel" + dateString + ".xlsx";
			// Write the output to a file
			FileOutputStream fileOut = new FileOutputStream(file +"/"+fName);
			
			workbook.write(fileOut);
			fileOut.close();
	        
			purchaseInvExcelDetailsVo.setValid(true);
			purchaseInvExcelDetailsVo.setUrl(fName);
		
		} catch (Exception e){
			purchaseInvExcelDetailsVo.setValid(false);
			purchaseInvExcelDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Purchase Order excel details : \n" + e.getMessage());
		}
		return purchaseInvExcelDetailsVo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public File viewDateWisePurchaseInvoiceReports(String fromDate, String toDate, String reportType,
			HttpSession userBean) throws Exception {

		JASPER_TEMPLATE_REPORT = "//jasper//Purchase_Order_Reports.jasper"; 
		String reportPath = ""; 
		PurchaseVO purchaseInvVO = new PurchaseVO();
		FileOutputStream output = null; File file = null; 
//		String reportType = "pdf";
		Session session = sessionFactory.openSession(); 
		try {
			
			
			String fdate[]=fromDate.split("/");
			String fdateval=fdate[1]+"/"+fdate[0]+"/"+fdate[2];
			
			String tdate[]=toDate.split("/");
			String tdateval=tdate[1]+"/"+tdate[0]+"/"+tdate[2];
			
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("fromDate", fdateval);
			params.put("toDate", tdateval);
			List<JasperReportVO> transactionList = new ArrayList<>(); 
			List<JasperReportVO> transactionSummary = new ArrayList<>(); 

			URL japerFileURL = this.getClass().getClassLoader().getResource(JASPER_TEMPLATE_REPORT);
			String fileName = "";
			transactionList = session.createNativeQuery(JasperReportConstant.GET_DATEWISE_PURCHASE_ORDER_LIST)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			transactionSummary = session.createNativeQuery(JasperReportConstant.GET_DATEWWISE_PURCHASE_ORDER_SUMMARYlIST)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			for(JasperReportVO tti : transactionSummary){
				tti.setSummaryList(transactionSummary);
				transactionList.add(tti);
			}
			try {
				fileName = URLDecoder.decode(japerFileURL.getFile(), "UTF-8");
			} catch (UnsupportedEncodingException e) {
			}

			JasperPrint jp = JasperFillManager.fillReport(fileName, params, new JRBeanCollectionDataSource(transactionList));
			// 6. Create an output byte stream where data will be written
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			// 7. Export report
			Date curDate = new Date();
			String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
			String fName = "Purchase_Order_Register_" + dateString + "." + reportType;
			String relativeWebPath = "/" + REPORT_FOLDERNAME;
			FILE_TEMPDOWNLOAD_PATH = userBean.getServletContext().getRealPath(relativeWebPath) + File.separator;
			File rptdir = new File(FILE_TEMPDOWNLOAD_PATH);
			if (!rptdir.exists()) {
				rptdir.mkdir();
			}
			reportPath = FILE_TEMPDOWNLOAD_PATH + fName;		
			file = new File(reportPath);
			if (reportType.equals("pdf")) {
				output = new FileOutputStream(file);
				JasperExportManager.exportReportToPdfStream(jp, output);
			}
			purchaseInvVO.setValid(true);
			purchaseInvVO.setErrorMsg("Sucessfully generated Purchase Order details");
//			purchaseInvVO.setUrl(fName);
			
			// 8. Write to reponse stream
		} catch (JRException jre) {
			purchaseInvVO.setErrorMsg(jre.getMessage());
				logger.info("Unable to process download (JRException) "); throw new
				Exception("Unable to process download (JRException) :: " + jre.getMessage());
			} 
		catch (Exception e) { 
			purchaseInvVO.setErrorMsg(e.getMessage());
			logger.info("Unable to process download"); 
			throw new Exception("Unable to process download :: " + e.getMessage()); 
			} finally {
				if(output != null){ 
					output.close(); 
					} 
				}
		return file;
		}
	
	/*public static double decimalAmt(double amt, int decimalCount) {
		double decimalAmt = 0.0f;
		if (decimalCount == 2) {
			decimalAmt = (double) (Math.round(amt * 100.0) / 100.0);
		} else if (decimalCount == 3) {
			decimalAmt = (double) (Math.round(amt * 1000.0) / 1000.0);
		} else if (decimalCount == 4) {
			decimalAmt = (double) (Math.round(amt * 10000.0) / 10000.0);
		} else if (decimalCount == 5) {
			decimalAmt = (double) (Math.round(amt * 100000.0) / 100000.0);
		} else if (decimalCount == 6) {
			decimalAmt = (double) (Math.round(amt * 1000000.0) / 1000000.0);
		} else if (decimalCount == 7) {
			decimalAmt = (double) (Math.round(amt * 10000000.0) / 10000000.0);
		}
		return decimalAmt;
	}*/
}
