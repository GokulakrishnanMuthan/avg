package com.app.avg.purchase.service.impl;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.logging.Logger;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.app.avg.common.EmailConfig;
import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.purchase.dao.PurchaseDao;
import com.app.avg.purchase.model.PurchaseVO;
import com.app.avg.purchase.service.PurchaseService;

@Service("purchaseService")
public class PurchaseServiceImpl implements PurchaseService {

	@Autowired
	@Qualifier(value = "purchaseDao")
	private PurchaseDao purchaseDao;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	
	@Autowired
	private SessionFactory sessionFactory;

	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	public PurchaseVO getPurchaseDetails(HttpSession userBean) throws Exception {
		PurchaseVO companyDetailsVo = new PurchaseVO();
		try {
			companyDetailsVo = purchaseDao.getPurchaseDetails(userBean) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> getPurchaseDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	/**
	 * @param saveSalesTransactionDataVo
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 4:01:55 PM
	 */
	public PurchaseVO savePurchaseDetails(PurchaseVO savePurchaseDetailsVo,HttpServletRequest request,HttpSession userBean) throws Exception {
		PurchaseVO saveStVo = new PurchaseVO();
		try {
			saveStVo = purchaseDao.savePurchaseDetails(savePurchaseDetailsVo,request,userBean) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> savePurchaseDetails: "+e.getMessage());
		}
		return saveStVo;
	}

	@Override
	public File viewTransactionReport(PurchaseVO savePurchaseHeaderDetails, HttpSession userBean,HttpServletRequest request) throws Exception {
		File purchasevo = null;
		Boolean mailSuccess=false;
		Session session = sessionFactory.openSession();
		try{
			purchasevo = purchaseDao.viewTransactionReport(savePurchaseHeaderDetails,userBean,request);
			if(savePurchaseHeaderDetails.getReportType().equalsIgnoreCase("email")){
				mailSuccess = EmailConfig.sendEmailPurchaseApproved(savePurchaseHeaderDetails,request,userBean,"email");
				if(mailSuccess){
					String billingStatus = (String) session.createNativeQuery("select pt.PurchaseBillingStatus from purchase_transaction_header as pt where pt.Invoice_Number=:invoiceNumber")
							.setParameter("invoiceNumber", savePurchaseHeaderDetails.getSavePurchaseHeaderDetails().get(0).getInvoiceNumber()).uniqueResult();
					if(billingStatus.equalsIgnoreCase("Approved")){
						billingStatus = "Sent";
					}
					session.createNativeQuery("update purchase_transaction_header pt set pt.PurchaseBillingStatus=:approvedStatus,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Invoice_Number=:invoiceNumber")
					.setParameter("invoiceNumber", savePurchaseHeaderDetails.getSavePurchaseHeaderDetails().get(0).getInvoiceNumber()).setParameter("approvedStatus", billingStatus).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					savePurchaseHeaderDetails.setValid(true);
				} else {
					savePurchaseHeaderDetails.setValid(false);
				}
			}
		}
		catch(Exception e){
			logger.info("purchaseTransactionServiceImpl viewTransactionReport Exception:-->  "+e.getMessage());
		}
		return purchasevo;
	}
	
	public PurchaseVO getPurchaseProductDetails(HttpSession userBean) throws Exception {
		PurchaseVO purchaseVo = new PurchaseVO();
		try {
			purchaseVo = purchaseDao.getPurchaseProductDetails(userBean) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> getPurchaseProductDetails: "+e.getMessage());
		}
		return purchaseVo;
	}
	
	@SuppressWarnings("unused")
	public PurchaseVO getPurchaseProductList(String uniqueId,String idType,HttpSession userBean) throws Exception {
		PurchaseVO purchaseVo = new PurchaseVO();
		try {
			purchaseVo = purchaseDao.getPurchaseProductList(uniqueId,idType,userBean) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> getPurchaseProductList: "+e.getMessage());
		}
		return purchaseVo;
	}
	
	public JasperReportVO getPurchaseReportDetails(String fromDate,String toDate,HttpSession userBean) throws Exception {
		JasperReportVO companyDetailsVo = new JasperReportVO();
		try {
			companyDetailsVo = purchaseDao.getPurchaseReportDetails(fromDate,toDate,userBean) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> getPurchaseReportDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@Override
	public File emailTransactionReport(PurchaseVO savePurchaseHeaderDetails, HttpSession userBean)
			throws Exception {
		File emailTransactionVo = null;
		try{
			emailTransactionVo = purchaseDao.emailTransactionReport(savePurchaseHeaderDetails,userBean);
		}catch (Exception e) {
			logger.info("PurchaseServiceImpl --> emailTransactionReport: "+e.getMessage());
		}
		return emailTransactionVo;
	}
	
	public PurchaseVO getPurchaseApprovedDetails(HttpSession userBean) throws Exception {
		PurchaseVO companyDetailsVo = new PurchaseVO();
		try {
			companyDetailsVo = purchaseDao.getPurchaseApprovedDetails(userBean) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> getPurchaseApprovedDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@SuppressWarnings("unused")
	public PurchaseVO purchaseProductAppStatus(String purchaseID,String approvedStatus,String reason,HttpSession userBean,HttpServletRequest request) throws Exception {
		PurchaseVO purchaseVo = new PurchaseVO();
		try {
			purchaseVo = purchaseDao.purchaseProductAppStatus(purchaseID,approvedStatus,reason,userBean,request) ;
		} catch (Exception e){
			logger.info("PurchaseServiceImpl --> purchaseProductAppStatus: "+e.getMessage());
		}
		return purchaseVo;
	}
	
	
	@Override
	public File viewPurchaseDetailsReport(String uniqueId, HttpSession userBean, HttpServletRequest request) {
		File purchasevo = null;
		try{
			purchasevo = purchaseDao.viewPurchaseDetailsReport(uniqueId,userBean,request);
		}
		catch(Exception e){
			logger.info("purchaseTransactionServiceImpl viewTransactionReport Exception:-->  "+e.getMessage());
		}
		return purchasevo;
	}
	
}
