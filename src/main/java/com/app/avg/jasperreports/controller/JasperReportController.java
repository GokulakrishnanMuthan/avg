package com.app.avg.jasperreports.controller;

import java.io.File;
import java.net.InetAddress;
import java.util.logging.Logger;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;


import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.jasperreports.service.JasperReportService;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.utility.SystemUtils;

@Controller(value="jasperReportController")
@RequestMapping(value="/jasperReports")

public class JasperReportController {

	@Autowired
	@Qualifier(value = "jasperReportService")
	private JasperReportService jasperReportService;
	private SessionFactory sessionFactory;
	private Logger logger = Logger.getLogger(getClass().getName());
	
	
	@SuppressWarnings("unused")
	@RequestMapping(value = "/viewDateWiseInvoiceReports", method = RequestMethod.GET)
	@ResponseBody
	public JasperReportVO viewDateWiseInvoiceReports(@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,@RequestParam("reportType") String reportType,HttpSession userBean,HttpServletRequest request) throws  Exception{
		File filepath = null;
		String strFilePath = null;
		boolean datastatus = true;
		String reports = "reports";
		JasperReportVO salesvo = new JasperReportVO();
		try{
			filepath = jasperReportService.viewDateWiseInvoiceReports(fromDate,toDate,reportType,userBean);
			if (filepath != null) {
				InetAddress inetAddress = InetAddress.getLocalHost();
				if (SystemUtils.hostName != null && SystemUtils.hostName.length() > 1) {
					strFilePath = "http://" + SystemUtils.hostName + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
				} else {
					strFilePath = "http://" + inetAddress.getHostAddress() + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
				}
				strFilePath += "/" +reports + "/" + filepath.getName();
				salesvo.setUrl(strFilePath);
				salesvo.setValid(true);
				salesvo.setErrorMsg("Sucessfully generated Sales details");
			}else{
				datastatus = false;
				strFilePath="";
				salesvo.setUrl(strFilePath);
				salesvo.setValid(true);
				salesvo.setErrorMsg("Error Report.");
			}
		}
		catch(Exception e){
			salesvo.setValid(false);
			logger.info("JasperReportController --> viewDateWiseInvoiceReports: "+e.getMessage());
		}
		return salesvo;
	}
	
	
	@SuppressWarnings("unused")
	@RequestMapping(value = "/viewDateWiseInvoiceExcelReports", method = RequestMethod.GET)
	@ResponseBody
	public JasperReportVO viewDateWiseInvoiceExcelReports(@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,HttpSession userBean,HttpServletRequest request) throws  Exception{

			JasperReportVO companyDetailsVo = new JasperReportVO();
			try{
				companyDetailsVo = jasperReportService.viewDateWiseInvoiceExcelReports(fromDate,toDate,userBean);
				companyDetailsVo.setValid(true);
			} catch (Exception e){
				companyDetailsVo.setValid(false);
				logger.info("salesTransactionController --> getSalesDetails: "+e.getMessage());
			}
			return companyDetailsVo;
//			File filepath = null;
//			String strFilePath = null;
//			boolean datastatus = true;
//			String reports = "reports";
//			JasperReportVO salesvo = new JasperReportVO();
//			filepath = jasperReportService.viewDateWiseInvoiceExcelReports(fromDate,toDate,userBean);
////			if (filepath != null) {
//				InetAddress inetAddress = InetAddress.getLocalHost();
//				if (SystemUtils.hostName != null && SystemUtils.hostName.length() > 1) {
//					strFilePath = "http://" + SystemUtils.hostName + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
//				} else {
//					strFilePath = "http://" + inetAddress.getHostAddress() + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
//				}
//				strFilePath += "/" +reports + "/" + filepath.getName();
//				salesvo.setUrl(strFilePath);
//				salesvo.setValid(true);
//				salesvo.setErrorMsg("Sucessfully generated Sales excel details");
////			}else{
////				datastatus = false;
////				strFilePath="";
////				salesvo.setUrl(strFilePath);
////				salesvo.setValid(true);
////				salesvo.setErrorMsg("Error Report.");
////			}
//		}
//		catch(Exception e){
//			
//			logger.info("JasperReportController --> viewDateWiseInvoiceExcelReports: "+e.getMessage());
//		}
//		return salesvo;
	}
	
	

	@RequestMapping(value = "/removeXlsxFile", method = RequestMethod.POST)
	@ResponseBody
	public JasperReportVO removeXlsxFile(@RequestParam("fileName") String fileName,@RequestParam("invoiceType") String invoiceType,HttpSession userBean) throws Exception {
		JasperReportVO fileUploadVo = new JasperReportVO();
		try{
			Properties prop = new Properties();
			InputStream input = null;
			String filename = "config.properties";
			input = JasperReportController.class.getClassLoader().getResourceAsStream(filename);
			prop.load(input);
			File fileSave = null;
			if(invoiceType.equalsIgnoreCase("Sales")){
				fileSave = new File(prop.getProperty("upload.salesRegisterExcel.path")+fileName);
			}
			if(invoiceType.equalsIgnoreCase("Purcahse")){
				fileSave = new File(prop.getProperty("upload.purchaseRegisterExcel.path")+fileName);
			}
            if(fileSave.exists()){
            	fileSave.delete();
			}
            fileUploadVo.setValid(true);
		}catch(Exception e){
			fileUploadVo.setValid(false);
			logger.info("JasperReportController --> removeXlsxFile: "+e.getMessage());
		}
		return fileUploadVo;
	}
	
	@SuppressWarnings("unused")
	@RequestMapping(value = "/getPurchaseExcelDetails", method = RequestMethod.GET)
	@ResponseBody
	public JasperReportVO getPurchaseExcelDetails(@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,HttpSession userBean,HttpServletRequest request) throws  Exception{
		JasperReportVO purchasevo = new JasperReportVO();
		try{
			purchasevo = jasperReportService.getPurchaseExcelDetails(fromDate,toDate,userBean);
			purchasevo.setValid(true);
		} catch (Exception e){
			purchasevo.setValid(false);
			logger.info("salesTransactionController --> getPurchaseExcelDetails: "+e.getMessage());
		}
		return purchasevo;
	}
	@SuppressWarnings("unused")
	@RequestMapping(value = "/viewDateWisePurchaseInvoiceReports", method = RequestMethod.GET)
	@ResponseBody
	public JasperReportVO viewDateWisePurchaseInvoiceReports(@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,@RequestParam("reportType") String reportType,HttpSession userBean,HttpServletRequest request) throws  Exception{
		File filepath = null;
		String strFilePath = null;
		boolean datastatus = true;
		String reports = "reports";
		JasperReportVO salesvo = new JasperReportVO();
		try{
			filepath = jasperReportService.viewDateWisePurchaseInvoiceReports(fromDate,toDate,reportType,userBean);
			if (filepath != null) {
				InetAddress inetAddress = InetAddress.getLocalHost();
				if (SystemUtils.hostName != null && SystemUtils.hostName.length() > 1) {
					strFilePath = "http://" + SystemUtils.hostName + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
				} else {
					strFilePath = "http://" + inetAddress.getHostAddress() + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
				}
				strFilePath += "/" +reports + "/" + filepath.getName();
				salesvo.setUrl(strFilePath);
				salesvo.setValid(true);
				salesvo.setErrorMsg("Sucessfully generated Purchase Invoice details");
			}else{
				datastatus = false;
				strFilePath="";
				salesvo.setUrl(strFilePath);
				salesvo.setValid(true);
				salesvo.setErrorMsg("Error Report.");
			}
		}
		catch(Exception e){
			salesvo.setValid(false);
			logger.info("JasperReportController --> viewDateWiseInvoiceReports: "+e.getMessage());
		}
		return salesvo;
	}
}
