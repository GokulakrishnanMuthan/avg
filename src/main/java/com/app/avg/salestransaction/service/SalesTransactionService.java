package com.app.avg.salestransaction.service;

import java.io.File;

import jakarta.servlet.http.HttpSession;

import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.salestransaction.model.SalesTransactionVO;

public interface SalesTransactionService {

	public SalesTransactionVO getStoreCompanyDetails(HttpSession userBean) throws Exception;

	public SalesTransactionVO saveSalesTrasantionDetails(SalesTransactionVO saveSalesTransactionDataVo,
			HttpSession userBean) throws Exception;

	public SalesTransactionVO getSalesDetails(HttpSession userBean) throws Exception;
	
	public File viewSalesReport(SalesTransactionVO saveSalesTransactionHeaderData, HttpSession userBean)throws Exception;
	
	public SalesTransactionVO getCustomerSalesDetails(String uniqueId,String idType,HttpSession userBean) throws Exception;

	public JasperReportVO getSalesregisterReportDetails(String fromDate,String toDate,HttpSession userBean) throws Exception;
}
