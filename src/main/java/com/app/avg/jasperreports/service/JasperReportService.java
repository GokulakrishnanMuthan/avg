package com.app.avg.jasperreports.service;

import java.io.File;

import jakarta.servlet.http.HttpSession;

import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.salestransaction.model.SalesTransactionVO;

public interface JasperReportService {

	public File viewDateWiseInvoiceReports(String fromDate, String toDate, String reportType, HttpSession userBean)throws Exception;

	public JasperReportVO viewDateWiseInvoiceExcelReports(String fromDate, String toDate, HttpSession userBean)throws Exception;

	public JasperReportVO getPurchaseExcelDetails(String fromDate, String toDate, HttpSession userBean)throws Exception;

	public File viewDateWisePurchaseInvoiceReports(String fromDate, String toDate, String reportType,
			HttpSession userBean)throws Exception;

}
