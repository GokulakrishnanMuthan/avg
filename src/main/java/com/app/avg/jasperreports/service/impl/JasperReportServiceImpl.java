package com.app.avg.jasperreports.service.impl;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.logging.Logger;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.app.avg.jasperreports.dao.JasperReportDao;
import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.jasperreports.service.JasperReportService;
import com.app.avg.salestransaction.model.SalesTransactionVO;

@Service("jasperReportService")
public class JasperReportServiceImpl implements JasperReportService {

	@Autowired
	@Qualifier(value = "jasperReportDao")
	private JasperReportDao jasperReportDao;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	
	public File viewDateWiseInvoiceReports(String fromDate,String toDate,String reportType,HttpSession userBean) throws Exception {
		File salesvo = null;
		try{
			salesvo = jasperReportDao.viewDateWiseInvoiceReports(fromDate,toDate,reportType,userBean);
		}
		catch(Exception e){
			logger.info("JasperReportServiceImpl viewDateWiseInvoiceReports Exception:-->  "+e.getMessage());
		}
		return salesvo;
	}
	
	public JasperReportVO viewDateWiseInvoiceExcelReports(String fromDate,String toDate,HttpSession userBean) throws Exception {
		JasperReportVO salesvo = new JasperReportVO();
		try{
			salesvo = jasperReportDao.viewDateWiseInvoiceExcelReports(fromDate,toDate,userBean);
		}
		catch(Exception e){
			logger.info("JasperReportServiceImpl viewDateWiseInvoiceExcelReports Exception:-->  "+e.getMessage());
		}
		return salesvo;
	}

	@Override
	public JasperReportVO getPurchaseExcelDetails(String fromDate, String toDate, HttpSession userBean)
			throws Exception {
		JasperReportVO purchasevo = new JasperReportVO();
		try{
			purchasevo = jasperReportDao.getPurchaseExcelDetails(fromDate,toDate,userBean);
		}
		catch(Exception e){
			logger.info("JasperReportServiceImpl getPurchaseExcelDetails Exception:-->  "+e.getMessage());
		}
		return purchasevo;
	}

	@Override
	public File viewDateWisePurchaseInvoiceReports(String fromDate, String toDate, String reportType,
			HttpSession userBean) throws Exception {
		File purchasevo = null;
		try{
			purchasevo = jasperReportDao.viewDateWisePurchaseInvoiceReports(fromDate,toDate,reportType,userBean);
		}
		catch(Exception e){
			logger.info("JasperReportServiceImpl viewDateWisePurchaseInvoiceReports Exception:-->  "+e.getMessage());
		}
		return purchasevo;
	}
	

}
