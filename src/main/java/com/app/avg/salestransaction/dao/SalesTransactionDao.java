package com.app.avg.salestransaction.dao;

import jakarta.servlet.http.HttpSession;

import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import java.io.File;

public interface SalesTransactionDao {

	public SalesTransactionVO getStoreCompanyDetails(HttpSession userBean) throws Exception;

	public SalesTransactionVO saveSalesTrasantionDetails(SalesTransactionVO saveSalesTransactionDataVo,
			HttpSession userBean) throws Exception;

	public SalesTransactionVO getSalesDetails(HttpSession userBean) throws Exception;

	public File viewSalesReport(SalesTransactionVO saveSalesTransactionHeaderData, HttpSession userBean) throws Exception;
	
	public SalesTransactionVO getCustomerSalesDetails(String uniqueId,String idType,HttpSession userBean) throws Exception;
	
	public JasperReportVO getSalesregisterReportDetails(String fromDate,String toDate,HttpSession userBean) throws Exception;
}
