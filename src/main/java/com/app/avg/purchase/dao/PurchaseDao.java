package com.app.avg.purchase.dao;

import java.io.File;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.purchase.model.PurchaseVO;

public interface PurchaseDao {

	public PurchaseVO getPurchaseDetails(HttpSession userBean) throws Exception;

	public PurchaseVO savePurchaseDetails(PurchaseVO savePurchaseDetailsVo, HttpServletRequest request,
			HttpSession userBean) throws Exception;

	public PurchaseVO getPurchaseProductDetails(HttpSession userBean) throws Exception;

	public PurchaseVO getPurchaseProductList(String uniqueId, String idType, HttpSession userBean) throws Exception;

	public File viewTransactionReport(PurchaseVO savePurchaseHeaderDetails, HttpSession userBean,
			HttpServletRequest request) throws Exception;

	public JasperReportVO getPurchaseReportDetails(String fromDate, String toDate, HttpSession userBean)
			throws Exception;

	public File emailTransactionReport(PurchaseVO savePurchaseHeaderDetails, HttpSession userBean) throws Exception;

	public PurchaseVO getPurchaseApprovedDetails(HttpSession userBean) throws Exception;

	public PurchaseVO purchaseProductAppStatus(String purchaseID, String approvedStatus, String reason,
			HttpSession userBean, HttpServletRequest request) throws Exception;

	public File viewPurchaseDetailsReport(String uniqueId, HttpSession userBean, HttpServletRequest request);
}
