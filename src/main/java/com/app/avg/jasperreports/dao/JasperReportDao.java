package com.app.avg.jasperreports.dao;

import java.io.File;

import jakarta.servlet.http.HttpSession;

import com.app.avg.jasperreports.model.JasperReportVO;

public interface JasperReportDao {

	public File viewDateWiseInvoiceReports(String fromDate,String toDate,String reportType,HttpSession userBean) throws Exception;

	public JasperReportVO viewDateWiseInvoiceExcelReports(String fromDate, String toDate, HttpSession userBean)throws Exception;

	public JasperReportVO getPurchaseExcelDetails(String fromDate, String toDate, HttpSession userBean)throws Exception;

	public File viewDateWisePurchaseInvoiceReports(String fromDate, String toDate, String reportType,
			HttpSession userBean)throws Exception;
	
}
