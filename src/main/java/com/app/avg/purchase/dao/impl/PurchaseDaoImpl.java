package com.app.avg.purchase.dao.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLDecoder;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.app.avg.common.EmailConfig;
import com.app.avg.entity.AVG_GRN;
import com.app.avg.entity.CompanyDetails;
import com.app.avg.entity.EmailNotification;
import com.app.avg.entity.Inventory;
import com.app.avg.entity.Metadata;
import com.app.avg.entity.Publisher;
import com.app.avg.entity.PurchaseTransactionDetails;
import com.app.avg.entity.PurchaseTransactionHeader;
import com.app.avg.entity.PurchaseTransactionVendorDetails;
import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.purchase.dao.PurchaseDao;
import com.app.avg.purchase.dao.constant.PurchaseConstant;
import com.app.avg.purchase.model.PurchaseVO;
import com.app.avg.utility.DigitToWordUtil;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Repository("purchaseDao")
@Transactional
public class PurchaseDaoImpl implements PurchaseDao {

	private Logger logger = Logger.getLogger(PurchaseDaoImpl.class);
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

	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	@Override
	@SuppressWarnings("unchecked")
	public PurchaseVO getPurchaseDetails(HttpSession userBean) throws Exception {
		logger.info("inside get company and product description list function");
		Session session = sessionFactory.openSession();
		PurchaseVO companyDetailsVo = new PurchaseVO();
		List<PurchaseVO> storeCompanyDetails = new ArrayList<PurchaseVO>();
		List<PurchaseVO> customerProductsDescriptionList = new ArrayList<PurchaseVO>();
		List<PurchaseVO> salesTransactionMetadataList = new ArrayList<PurchaseVO>();
		List<PurchaseVO> publisherDetails = new ArrayList<PurchaseVO>();
		try {
			/*company Details - For Header details*/
			storeCompanyDetails = session.createNativeQuery(PurchaseConstant.GET_COMPANY_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CompanyDetails.class)).list();
			companyDetailsVo.setStoreCompanyDetails(storeCompanyDetails);
			storeCompanyDetails = null;
			/*Sales Transactions - Product List*/
			/*customerProductsDescriptionList = session.createNativeQuery(PurchaseConstant.GET_PRODUCTS_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
			companyDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
			customerProductsDescriptionList = null;*/
			/*Metadata - PaymentMode,DeliveryMode,CardType*/
			salesTransactionMetadataList = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_TRANSACTIONS_METADATA)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).list();
			companyDetailsVo.setSalesTransactionMetadataList(salesTransactionMetadataList);
			salesTransactionMetadataList = null;
			
			publisherDetails = session.createNativeQuery(PurchaseConstant.GET_PUBLISHER_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Publisher.class)).list();
			companyDetailsVo.setPublisherDetails(publisherDetails);
			publisherDetails = null;
			
			companyDetailsVo.setValid(true);
		} catch (Exception e){
			companyDetailsVo.setValid(false);
			companyDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get company details and product descriptions list : \n" + e.getMessage());
		}
		return companyDetailsVo;
	}
	
	/**
	 * @param saveSalesTransactionDataVo
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 4:03:06 PM
	 */
	@Override
	public PurchaseVO savePurchaseDetails(PurchaseVO savePurchaseDetailsVo,HttpServletRequest request,HttpSession userBean) throws Exception {
		logger.info("inside save sales transaction");
		Session session = sessionFactory.openSession(); 
		PurchaseVO saveStVo = new PurchaseVO();
		Transaction tx = session.beginTransaction();
		Boolean mailSuccess ;
		BigInteger purcId = null;
		try {
			String invoiceNumber = "";
			String saveInvoiceNumber = "";
			String changeInvoiceStatus = "";
			String billingStatus = "";
			if(savePurchaseDetailsVo.getSavePurchaseHeaderDetails().size() > 0){
				
				int year = Calendar.getInstance().get(Calendar.YEAR);
			    int month = Calendar.getInstance().get(Calendar.MONTH) + 1;
			    Calendar c = Calendar.getInstance();
			    DateFormat df = new SimpleDateFormat("yy");
			    String formattedDate = df.format(Calendar.getInstance().getTime());
			    if (month <= 3) {
			        formattedDate = df.format(Calendar.getInstance().getTime());
			        invoiceNumber = (year - 1) + "-" + formattedDate;
			    } else {
			    	c.add(Calendar.YEAR, 1);
			        formattedDate = df.format(c.getTime());
			        invoiceNumber = (year) + "-" + formattedDate;
			    }
				String lastInvoiceNo = (String) session.createNativeQuery("select ifnull(max(hc.Invoice_Number),0) from purchase_transaction_header as hc where hc.Is_deleted<>'Y'")
						.uniqueResult();
				if(lastInvoiceNo.equalsIgnoreCase("0")){
					lastInvoiceNo = "AVG/"+invoiceNumber+"/P00000";
				}
				String[] splitInvoiceNo = lastInvoiceNo.toString().split(invoiceNumber+"/P"); 
				int length = String.valueOf(Integer.parseInt(splitInvoiceNo[1])+1).length();
				if(length == 1){
					saveInvoiceNumber = "AVG/"+invoiceNumber+"/P0000"+(Integer.parseInt(splitInvoiceNo[1])+1);
				}else if(length == 2){
					saveInvoiceNumber = "AVG/"+invoiceNumber+"/P000"+(Integer.parseInt(splitInvoiceNo[1])+1);
				}else if(length == 3){
					saveInvoiceNumber = "AVG/"+invoiceNumber+"/P00"+(Integer.parseInt(splitInvoiceNo[1])+1);
				}else if(length == 4){
					saveInvoiceNumber = "AVG/"+invoiceNumber+"/P0"+(Integer.parseInt(splitInvoiceNo[1])+1);
				}else{
					saveInvoiceNumber = "AVG/"+invoiceNumber+"/P"+(Integer.parseInt(splitInvoiceNo[1])+1);
				}
				
				Date transactionDate = null;
				Date chequeDate = null;
				PurchaseTransactionHeader saveTransHeaderDetails = savePurchaseDetailsVo.getSavePurchaseHeaderDetails().get(0);
				PurchaseTransactionVendorDetails saveVenderDetails = savePurchaseDetailsVo.getSaveVenderDeatils().get(0);
				List<EmailNotification> purchaseApprovedMail = new ArrayList<EmailNotification>();
				List<PurchaseTransactionHeader> purchaseApprovedDetails = new ArrayList<PurchaseTransactionHeader>();
				
					if(!saveTransHeaderDetails.getPurchaseDateStr().equalsIgnoreCase("") && !saveTransHeaderDetails.getPurchaseDateStr().equalsIgnoreCase(null)){
						transactionDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveTransHeaderDetails.getPurchaseDateStr());
					}
					if(!saveTransHeaderDetails.getPurchaseDateStr().equalsIgnoreCase("") && !saveTransHeaderDetails.getPurchaseDateStr().equalsIgnoreCase(null)){
						chequeDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveTransHeaderDetails.getPurchaseDateStr());
					}
					billingStatus = saveTransHeaderDetails.getPurchaseBillingStatus();
					if(saveTransHeaderDetails.getInvoiceNumber() == ""){
						saveTransHeaderDetails.setCompanyCode("001");
						saveTransHeaderDetails.setIsdeleted("N");
						saveTransHeaderDetails.setInvoiceNumber(saveInvoiceNumber);
						saveStVo.setUrl(saveInvoiceNumber);
						saveTransHeaderDetails.setTransactionDate(transactionDate);
						saveTransHeaderDetails.setChequeDate(chequeDate);
						saveTransHeaderDetails.setLastModifiedDate(new Date());
						saveTransHeaderDetails.setPurchasePersonMail((String) userBean.getAttribute("loginUserEmail"));
						session.save(saveTransHeaderDetails);
						session.flush();
						changeInvoiceStatus = saveInvoiceNumber;
						purcId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select ifnull(max(hc.Purchase_ID),0) from purchase_transaction_header as hc where hc.Is_deleted<>'Y'")
								.uniqueResult());
					}else{
				/*		session.createNativeQuery("insert into purchase_transaction_header_history select * from purchase_transaction_header sc where sc.Purchase_ID=:purchaseId and sc.Is_deleted<>'Y'")
						.setParameter("purchaseId",saveTransHeaderDetails.getPurchaseID()).executeUpdate();*/
						
//						session.createNativeQuery("update purchase_transaction_header cd set cd.Vendor_Name=:venderName,cd.Vendor_Phone=:phoneNo,cd.Vendor_Address=:venderAddress,cd.Vendor_City=:venderCity,cd.Vendor_State=:venderState,cd.Vendor_ZipCode=:venderZipCode,cd.Vendor_EMail=:venderEmail,cd.Transaction_Date=:purchaseDate,cd.Transaction_Net_Amount=:purchaseAmt,cd.Transaction_Payment_Mode=:paymentMode,cd.Transaction_Card_Holder_Name=:cardHolderName,cd.Transaction_Card_Type=:cardType,cd.Transaction_Card_Last_digits=:cardLastDigits,cd.Transaction_Card_Expiry=:cardExpiry,cd.Transaction_Bank=:transactionBank,cd.Transaction_Bank_Reference_Number=:referenceNumber,cd.Transaction_Bank_Reference_Date=:referenceDate,cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Purchase_ID=:purchaseId")
						session.createNativeQuery("update purchase_transaction_header cd set cd.Transaction_Net_Amount=:purchaseAmt,cd.Transaction_Payment_Mode=:paymentMode,cd.Transaction_Card_Holder_Name=:cardHolderName,cd.Transaction_Card_Type=:cardType,cd.Transaction_Card_Last_digits=:cardLastDigits,cd.Transaction_Card_Expiry=:cardExpiry,cd.Transaction_Bank=:transactionBank,cd.Transaction_Bank_Reference_Number=:referenceNumber,cd.Transaction_Bank_Reference_Date=:referenceDate,cd.PurchaseBillingStatus='"+billingStatus+"',cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Invoice_Number=:orderNumber")
//						.setParameter("orderNumber", saveTransHeaderDetails.getInvoiceNumber()).setParameter("venderName", saveTransHeaderDetails.getVendorName()).setParameter("phoneNo", saveTransHeaderDetails.getVendorPhone()).setParameter("venderAddress", saveTransHeaderDetails.getVendorAddress())
//						.setParameter("venderCity", saveTransHeaderDetails.getVendorCity()).setParameter("venderState", saveTransHeaderDetails.getVendorState()).setParameter("venderZipCode", saveTransHeaderDetails.getVendorZipCode()).setParameter("venderEmail", saveTransHeaderDetails.getVendorEMail()).setParameter("purchaseDate", transactionDate)
						.setParameter("orderNumber", saveTransHeaderDetails.getInvoiceNumber()).setParameter("purchaseAmt", saveTransHeaderDetails.getPurchaseAmount()).setParameter("cardType", saveTransHeaderDetails.getTransactionCardType()).setParameter("cardLastDigits", saveTransHeaderDetails.getTransactionCardLastdigits()).setParameter("cardExpiry", saveTransHeaderDetails.getTransactionCardExpiry())
						.setParameter("transactionBank", saveTransHeaderDetails.getTransactionBank()).setParameter("referenceNumber", saveTransHeaderDetails.getTransactionReferenceNumber()).setParameter("referenceDate", chequeDate).setParameter("paymentMode", saveTransHeaderDetails.getTransactionPaymentMode())
						.setParameter("cardHolderName", saveTransHeaderDetails.getTransactionCardHolderName()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
						saveStVo.setValid(true);
						changeInvoiceStatus = saveTransHeaderDetails.getInvoiceNumber();
						saveInvoiceNumber  = saveTransHeaderDetails.getInvoiceNumber();
						purcId = BigInteger.valueOf(saveTransHeaderDetails.getPurchaseID());
						
					}
					if(billingStatus.equalsIgnoreCase("Prepared") || billingStatus.equalsIgnoreCase("Not Approved")){
						if(savePurchaseDetailsVo.getSavePurchaseHeaderDetails().size() > 0){
							purchaseApprovedMail = session.createNativeQuery("select en.Recipient_Email_Address as recipientEmailAddress,en.Recipient_Name as recipientName from email_notification as en where en.Recipient_Type='purchaseApprover' and en.Is_Deleted<>'Y'")
									.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(EmailNotification.class)).list();
							saveStVo.setMailReceiverDetails(purchaseApprovedMail);
							
							purchaseApprovedDetails = session.createNativeQuery("select pt.Invoice_Number as invoiceNumber,pt.PurchasePersonMail as purchasePersonMail from purchase_transaction_header as pt where pt.PurchaseBillingStatus='Prepared' and pt.Is_deleted<>'Y'")
									.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
							saveStVo.setPurchaseHeaderDetails(purchaseApprovedDetails);
							
							mailSuccess = EmailConfig.sendEmailPurchaseApproved(saveStVo,request,userBean,"Prepared");
							if(mailSuccess){
								saveStVo.setValid(true);
							} else {
								saveStVo.setValid(false);
							}					
						}
					}
					
					BigInteger phoneNo = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from purchasetransaction_vendordetails cd where cd.Vendor_Phone=:phoneNo")
							.setParameter("phoneNo", saveVenderDetails.getVendorPhone()).uniqueResult());
					
					if(phoneNo.intValue() == 0){
						saveVenderDetails.setIsdeleted("N");
						saveVenderDetails.setLastPurchaseDate(transactionDate);
						saveVenderDetails.setLastModifiedDate(new Date());
						session.save(saveVenderDetails);
						session.flush();
					}else{
						session.createNativeQuery("insert into purchasetransaction_vendordetails_history select * from purchasetransaction_vendordetails sc where sc.Vendor_Phone=:phone and sc.Is_deleted<>'Y'")
						.setParameter("phone",saveVenderDetails.getVendorPhone()).executeUpdate();
						
						session.createNativeQuery("update purchasetransaction_vendordetails cd set cd.Vendor_Name=:venderName,cd.Vendor_Address=:venderAddress,cd.Vendor_City=:venderCity,cd.Vendor_State=:venderState,cd.Vendor_Zipcode=:venderZipCode,cd.Vendor_Email=:venderEmail,cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Vendor_Phone=:phoneNo")
						.setParameter("venderName", saveVenderDetails.getVendorName()).setParameter("venderAddress", saveVenderDetails.getVendorAddress()).setParameter("venderCity", saveVenderDetails.getVendorCity())
						.setParameter("venderState", saveVenderDetails.getVendorState()).setParameter("venderZipCode", saveVenderDetails.getVendorZipCode()).setParameter("venderEmail", saveVenderDetails.getVendorEMail())
						.setParameter("phoneNo", saveVenderDetails.getVendorPhone()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					}
					
			}
			if(savePurchaseDetailsVo.getSavePurchaseDetails().size() > 0){
				BigInteger invoiceNumberCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from purchase_transaction_details pt where pt.InvoiceNumber=:purchaseInvoiceNumber")
						.setParameter("purchaseInvoiceNumber", saveInvoiceNumber).uniqueResult());
				if(invoiceNumberCount.intValue() > 0){
					session.createNativeQuery("DELETE FROM purchase_transaction_details WHERE InvoiceNumber=:purchaseInvoiceNumber")
					.setParameter("purchaseInvoiceNumber",saveInvoiceNumber).executeUpdate();
					session.flush();
				}
				
				BigInteger purchaseUniqueId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select ifnull(max(hc.PurchaseDetails_ID),0) from purchase_transaction_details as hc where hc.Is_deleted<>'Y'")
						.uniqueResult());
				int purchaseID = purchaseUniqueId.intValue();
				
				/*BigInteger purchaseProductCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from purchase_transaction_details cd where cd.Purchase_ID=:purchaseID")
						.setParameter("purchaseID", purchaseId.intValue()).uniqueResult());*/
				
				/*if(purchaseProductCount.intValue() > 0){
					session.createNativeQuery("insert into purchase_transaction_details_history select * from purchase_transaction_details sc where sc.Purchase_ID=:purchaseId and sc.Is_deleted<>'Y'")
					.setParameter("purchaseId",purchaseId.intValue()).executeUpdate();
					
					session.createNativeQuery("DELETE FROM purchase_transaction_details WHERE Purchase_ID=:purchaseId")
					.setParameter("purchaseId",purchaseId.intValue()).executeUpdate();
					
					for(PurchaseTransactionDetails savePurchase : savePurchaseDetailsVo.getSavePurchaseDetails()){  
						purchaseID++;
						savePurchase.setPurchaseDetails_ID(purchaseID);
						savePurchase.setCompanyCode("001");
						savePurchase.setPurchaseID(purchaseId.intValue());
//						savePurchase.setInvoiceNumber(saveInvoiceNumber);
						savePurchase.setIsdeleted("N");
						savePurchase.setLastModifiedDate(new Date());
						session.save(savePurchase);
					}
				}else{*/
					for(PurchaseTransactionDetails savePurchase : savePurchaseDetailsVo.getSavePurchaseDetails()){  
						purchaseID++;
						savePurchase.setPurchaseDetails_ID(purchaseID);
						savePurchase.setCompanyCode("001");
						savePurchase.setPurchaseID(purcId.intValue());
						savePurchase.setInvoiceNumber(saveInvoiceNumber);
						savePurchase.setIsdeleted("N");
						savePurchase.setLastModifiedDate(new Date());
						session.save(savePurchase);
						session.flush();
					}
//				}
			}
			
			if(savePurchaseDetailsVo.getSaveGRN_Details().size() > 0){
				Date grnDate = null;
				BigInteger avgGrnID = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select ifnull(max(hc.GRN_Id),0) from avg_grn as hc")
						.uniqueResult());
				int grnID = avgGrnID.intValue(); 
//				AVG_GRN saveGRN_Details = savePurchaseDetailsVo.getSaveGRN_Details().get(0);
				for(AVG_GRN saveGRN_Details : savePurchaseDetailsVo.getSaveGRN_Details()){  
					if(!saveGRN_Details.getGrnDateString().equalsIgnoreCase("") && !saveGRN_Details.getGrnDateString().equalsIgnoreCase(null)){
						grnDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveGRN_Details.getGrnDateString());
					}
					grnID++;
					saveGRN_Details.setCompanyCode("001");
					saveGRN_Details.setGrnId(grnID);
					saveGRN_Details.setGrnDate(grnDate);
					saveGRN_Details.setLastModifiedBy((String) userBean.getAttribute("userName"));
					saveGRN_Details.setLastModifiedDate(new Date());
					session.save(saveGRN_Details);
					session.flush();
				}
				saveStVo.setValid(true);
			}
			
			if(savePurchaseDetailsVo.getSaveInventoryDetails().size() > 0){
//				 Date grnDate = null;
				for(Inventory saveInventory : savePurchaseDetailsVo.getSaveInventoryDetails()){  
					/*if(!saveInventory.getGrnDateStr().equalsIgnoreCase("") && !saveInventory.getGrnDateStr().equalsIgnoreCase(null)){
						grnDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveInventory.getGrnDateStr());
					}*/
					String  availableQty = String.valueOf(saveInventory.getItemAvailableQuantity() + saveInventory.getReceivingQty());
//					String  orderQty = String.valueOf(saveInventory.getReceivingQty() + saveInventory.getOrderQty());
					session.createNativeQuery("insert into inventory_history select * from Inventory as inv where inv.Item_ID=:itemID")
					.setParameter("itemID",saveInventory.getItemID()).executeUpdate();
					
					session.createNativeQuery("update Inventory it set it.Item_Available_Quantity=:availableQty,it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.Item_ID=:itemID")
					.setParameter("availableQty", availableQty).setParameter("itemID", saveInventory.getItemID())
					.setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					
					/*session.createNativeQuery("update purchase_transaction_details it set it.ReceivingQuantity=:receivingQty,it.ReceivingQuantityDate=now(),it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.PurchaseDetails_ID=:purchaseId")
					.setParameter("receivingQty", saveInventory.getReceivingQty()).setParameter("purchaseId", saveInventory.getPuchaseId()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();*/
					
				}
				saveStVo.setValid(true);
			}
			
			if(changeInvoiceStatus.equalsIgnoreCase("")){
				if(!billingStatus.equalsIgnoreCase("Prepared") && !billingStatus.equalsIgnoreCase("Not Approved")){
					billingStatus = (String) session.createNativeQuery("select case when MIN(case when p.Purchase_Quantity > (select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '0' else case when p.Purchase_Quantity=(select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '1' else case when p.Purchase_Quantity < (select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '1' end end end ) = '0' then 'Received (Partially)' else 'Received (Fully)' end as purchasestatus from purchase_transaction_details p left join avg_grn as av on p.Item_ID=av.Item_ID and av.InvoiceNumber=p.InvoiceNumber where p.InvoiceNumber=:invoiceNumber group by p.InvoiceNumber")
							.setParameter("invoiceNumber", savePurchaseDetailsVo.getSaveGRN_Details().get(0).getInvoiceNumber()).uniqueResult();
				}
				session.createNativeQuery("update purchase_transaction_header cd set cd.PurchaseBillingStatus=:billingStatus where cd.Invoice_Number=:orderNumber")
				.setParameter("orderNumber", savePurchaseDetailsVo.getSaveGRN_Details().get(0).getInvoiceNumber()).setParameter("billingStatus", billingStatus).executeUpdate();
			}
			
			tx.commit();
//			saveStVo.setValid(true);
			
		} catch (Exception e){
			e.printStackTrace();
			tx.rollback();
			saveStVo.setValid(false);
			saveStVo.setErrorMsg(e.getMessage());
			logger.error("Could not save sales transaction data : \n" + e.getMessage());
		}
		return saveStVo;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public PurchaseVO getPurchaseProductDetails(HttpSession userBean) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		PurchaseVO salesDetailsVo = new PurchaseVO();
		List<PurchaseTransactionHeader> purchaseProductDetails = new ArrayList<PurchaseTransactionHeader>();
		try {
			purchaseProductDetails = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_PRODUCT_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
			
			salesDetailsVo.setPurchaseProductDetails(purchaseProductDetails);
			purchaseProductDetails = null;
			salesDetailsVo.setValid(true);
		} catch (Exception e){
			salesDetailsVo.setValid(false);
			salesDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Sales details : \n" + e.getMessage());
		}
		return salesDetailsVo;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public PurchaseVO getPurchaseProductList(String uniqueId,String idType,HttpSession userBean) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		PurchaseVO purchaseDetailsVo = new PurchaseVO();
		List<PurchaseTransactionHeader> purchaseHeaderDetails = new ArrayList<PurchaseTransactionHeader>();
		List<PurchaseTransactionDetails> purchaseProductList = new ArrayList<PurchaseTransactionDetails>();
		List<PurchaseTransactionVendorDetails> venderDetails = new ArrayList<PurchaseTransactionVendorDetails>();
		List<PurchaseVO> customerProductsDescriptionList = new ArrayList<PurchaseVO>();
		try {
			if(idType.equalsIgnoreCase("purchaseId")){
				purchaseHeaderDetails = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_HEADER_DETAILS)
						.setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
				
				purchaseProductList = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_PRUDUCT_LIST)
						.setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionDetails.class)).list();
			}
			if(idType.equalsIgnoreCase("publisherProductDetails")){
				/*venderDetails = session.createNativeQuery(PurchaseConstant.GET_VENDER_DETAILS)
						.setParameter("phoneNo",uniqueId).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionVendorDetails.class)).list();*/
				customerProductsDescriptionList = session.createNativeQuery(PurchaseConstant.GET_PRODUCTS_DETAILS)
						.setParameter("pubisherId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
				purchaseDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
				customerProductsDescriptionList = null;
			}
			purchaseDetailsVo.setPurchaseHeaderDetails(purchaseHeaderDetails);
			purchaseDetailsVo.setPurchaseProductList(purchaseProductList);
			purchaseDetailsVo.setVenderDetails(venderDetails);
			purchaseHeaderDetails = null;
			purchaseProductList = null;
			venderDetails = null;
			purchaseDetailsVo.setValid(true);
		} catch (Exception e){
			purchaseDetailsVo.setValid(false);
			purchaseDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Sales details : \n" + e.getMessage());
		}
		return purchaseDetailsVo;
	}
	
	@Override
	public File viewTransactionReport(PurchaseVO savePurchaseHeaderDetails, HttpSession userBean,HttpServletRequest request) throws Exception {
		JASPER_TEMPLATE_REPORT = "//jasper//purchaseOrder.jasper"; 
		String reportPath = ""; 
		PurchaseVO purchasevo = new PurchaseVO();
		FileOutputStream output = null; File file = null; String reportType = savePurchaseHeaderDetails.getReportType();
		Session session = sessionFactory.openSession(); 
		String clientCode = (String)userBean.getAttribute("clientCode"); 
		DigitToWordUtil digitToWord = new DigitToWordUtil();
		Boolean mailSuccess=false;
		try {
				// 1. Add report parameters
				HashMap<String, Object> params = new HashMap<String, Object>();
				params.put("CONTEXT",userBean.getServletContext().getRealPath("/"));
				URL japerFileURL = this.getClass().getClassLoader().getResource(JASPER_TEMPLATE_REPORT);
				String fileName = "";
				try {
					fileName = URLDecoder.decode(japerFileURL.getFile(), "UTF-8");
				} catch (UnsupportedEncodingException e) {
				}
				Double feeAmt ;
				int feeTotal1 = 0;
				int flag = 0 ;
				String netAmountWord2 = "";
				for(PurchaseTransactionHeader listPurchaseInvoice : savePurchaseHeaderDetails.getSavePurchaseHeaderDetails()) {
					if(flag == 0) {
						feeAmt = listPurchaseInvoice.getPurchaseNetAmount();
						feeTotal1 = (int) Math.round(feeAmt);
						Double dValue = new Double(decimalAmt(feeTotal1,2));
						int amtWords = dValue.intValue();
						String netAmountWord = digitToWord.convert(feeTotal1) + " Rupees ";
						String netAmountWord1 = "";
						DecimalFormat df = new DecimalFormat("#.00");
						String amt = df.format(dValue);
						int paise = Integer.parseInt(((String) amt.toString()).split("\\.")[1]);
						if (paise != 0) {
							netAmountWord1 += " And ";
							netAmountWord1 += digitToWord.convert(paise);
							netAmountWord1 += " Paise";
						}
						 netAmountWord2 = netAmountWord + netAmountWord1 + " Only"; 
						flag = 1;
					}
					listPurchaseInvoice.setRupees(netAmountWord2);
				}
				JasperPrint jp = JasperFillManager.fillReport(fileName,params, new JRBeanCollectionDataSource(savePurchaseHeaderDetails.getSavePurchaseHeaderDetails()));
				// 6. Create an output byte stream where data will be written
				ByteArrayOutputStream baos = new ByteArrayOutputStream();
				// 7. Export report
				Date curDate = new Date();
				String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
				String fName = "Purchase_Order_Details_" + dateString + "." + "pdf";
				String relativeWebPath = "/" + REPORT_FOLDERNAME;
				FILE_TEMPDOWNLOAD_PATH = userBean.getServletContext().getRealPath(relativeWebPath) + File.separator;
				File rptdir = new File(FILE_TEMPDOWNLOAD_PATH);
				if (!rptdir.exists()) {
					rptdir.mkdir();
				}
				reportPath = FILE_TEMPDOWNLOAD_PATH + fName;		
				file = new File(reportPath);
				
				output = new FileOutputStream(file);
				JasperExportManager.exportReportToPdfStream(jp, output);
				
				savePurchaseHeaderDetails.setUrl(reportPath);
				savePurchaseHeaderDetails.setFileName(fName);
				savePurchaseHeaderDetails.setReportType(reportType);
				purchasevo.setReportType(reportType);
				purchasevo.setValid(true);
			} catch (JRException jre) {
				logger.info("Unable to process download (JRException) "); throw new
				Exception("Unable to process download (JRException) :: " + jre.getMessage());
			} 
			catch (Exception e) { 
			logger.info("Unable to process download"); 
			throw new Exception("Unable to process download :: " + e.getMessage()); 
			} finally {
				if(output != null){ 
					output.close(); 
					} 
			}
	return file;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public JasperReportVO getPurchaseReportDetails(String fromDate,String toDate,HttpSession userBean) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		JasperReportVO jasperReportVo = new JasperReportVO();
		List<JasperReportVO> transactionList = new ArrayList<JasperReportVO>();
		try {
			transactionList = session.createNativeQuery(PurchaseConstant.GET_PURCHASEREGISTER_DETAILS)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			
			jasperReportVo.setSalesRegisterList(transactionList);
			transactionList = null;
			jasperReportVo.setValid(true);
		} catch (Exception e){
			jasperReportVo.setValid(false);
			jasperReportVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Purchase details : \n" + e.getMessage());
		}
		return jasperReportVo;
	}
	
	public static double decimalAmt(double amt, int decimalCount) {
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
	}

	@Override
	public File emailTransactionReport(PurchaseVO savePurchaseHeaderDetails, HttpSession userBean)
			throws Exception {
		JASPER_TEMPLATE_REPORT = "//jasper//purchaseOrder.jasper"; 
		String reportPath = ""; 
		PurchaseVO purchasevo = new PurchaseVO();
		FileOutputStream output = null; File file = null; String reportType = "pdf";
		Session session = sessionFactory.openSession(); 
		String clientCode = (String)userBean.getAttribute("clientCode"); 
		DigitToWordUtil digitToWord = new DigitToWordUtil();
		try {
				// 1. Add report parameters
				HashMap<String, Object> params = new HashMap<String, Object>();
				params.put("CONTEXT",userBean.getServletContext().getRealPath("/"));
				URL japerFileURL = this.getClass().getClassLoader().getResource(JASPER_TEMPLATE_REPORT);
				String fileName = "";
				try {
					fileName = URLDecoder.decode(japerFileURL.getFile(), "UTF-8");
				} catch (UnsupportedEncodingException e) {
				}
				Double feeAmt ;
				int feeTotal1 = 0;
				int flag = 0 ;
				String netAmountWord2 = "";
				for(PurchaseTransactionHeader listPurchaseInvoice : savePurchaseHeaderDetails.getSavePurchaseHeaderDetails()) {
					if(flag == 0) {
						feeAmt = listPurchaseInvoice.getPurchaseNetAmount();
						feeTotal1 = (int) Math.round(feeAmt);
						Double dValue = new Double(decimalAmt(feeTotal1,2));
						int amtWords = dValue.intValue();
						String netAmountWord = digitToWord.convert(feeTotal1) + " Rupees ";
						String netAmountWord1 = "";
						DecimalFormat df = new DecimalFormat("#.00");
						String amt = df.format(dValue);
						int paise = Integer.parseInt(((String) amt.toString()).split("\\.")[1]);
						if (paise != 0) {
							netAmountWord1 += " And ";
							netAmountWord1 += digitToWord.convert(paise);
							netAmountWord1 += " Paise";
						}
						 netAmountWord2 = netAmountWord + netAmountWord1 + " Only"; 
						flag = 1;
					}
					listPurchaseInvoice.setRupees(netAmountWord2);
				}
				JasperPrint jp = JasperFillManager.fillReport(fileName,params, new JRBeanCollectionDataSource(savePurchaseHeaderDetails.getSavePurchaseHeaderDetails()));
				// 6. Create an output byte stream where data will be written
				ByteArrayOutputStream baos = new ByteArrayOutputStream();
				// 7. Export report
				Date curDate = new Date();
				String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
				String fName = "Purchase_Order_Details_" + dateString + "." + reportType;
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
				purchasevo.setValid(true);
			} catch (JRException jre) {
				logger.info("Unable to process download (JRException) "); throw new
				Exception("Unable to process download (JRException) :: " + jre.getMessage());
			} 
			catch (Exception e) { 
			logger.info("Unable to process download"); 
			throw new Exception("Unable to process download :: " + e.getMessage()); 
			} finally {
				if(output != null){ 
					output.close(); 
					} 
			}
	return file;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public PurchaseVO getPurchaseApprovedDetails(HttpSession userBean) throws Exception {
		logger.info("inside get company and product description list function");
		Session session = sessionFactory.openSession();
		PurchaseVO approvedDetailsVo = new PurchaseVO();
		List<PurchaseTransactionHeader> purchaseApprovedDetails = new ArrayList<PurchaseTransactionHeader>();
		try {
			purchaseApprovedDetails = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_APPROVED_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
			approvedDetailsVo.setPurchaseApprovedDetails(purchaseApprovedDetails);
			purchaseApprovedDetails = null;
			approvedDetailsVo.setValid(true);
		} catch (Exception e){
			approvedDetailsVo.setValid(false);
			approvedDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get company details and product descriptions list : \n" + e.getMessage());
		}
		return approvedDetailsVo;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public PurchaseVO purchaseProductAppStatus(String purchaseID,String approvedStatus,String reason,HttpSession userBean,HttpServletRequest request) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		PurchaseVO purchaseDetailsVo = new PurchaseVO();
		List<PurchaseTransactionHeader> purchaseApprovedMail = new ArrayList<PurchaseTransactionHeader>();
		Boolean mailSuccess;
		
		try {
			purchaseApprovedMail = session.createNativeQuery("select pt.PurchasePersonMail as purchasePersonMail,pt.Invoice_Number as invoiceNumber from purchase_transaction_header as pt where pt.Purchase_ID=:purchaseID")
					.setParameter("purchaseID", purchaseID).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
			purchaseDetailsVo.setPurchaseHeaderDetails(purchaseApprovedMail);
			
			if(approvedStatus.equalsIgnoreCase("Approved")){
				mailSuccess = EmailConfig.sendEmailPurchaseApproved(purchaseDetailsVo,request,userBean,approvedStatus);
				if(mailSuccess){
					session.createNativeQuery("update purchase_transaction_header pt set pt.PurchaseBillingStatus=:approvedStatus,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Purchase_ID=:purchaseID")
					.setParameter("purchaseID", purchaseID).setParameter("approvedStatus", approvedStatus).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					purchaseDetailsVo.setValid(true);
				} else {
					purchaseDetailsVo.setValid(false);
					purchaseDetailsVo.setErrorMsg("Email Not Sent");
				}
			}else{
				session.createNativeQuery("update purchase_transaction_header pt set pt.PurchaseBillingStatus=:approvedStatus,pt.ReasonForNotApproved=:reason,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Purchase_ID=:purchaseID")
				.setParameter("purchaseID", purchaseID).setParameter("approvedStatus", approvedStatus).setParameter("reason", reason).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
				purchaseDetailsVo.setValid(true);
			}
		} catch (Exception e){
			purchaseDetailsVo.setValid(false);
			purchaseDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Sales details : \n" + e.getMessage());
		}
		return purchaseDetailsVo;
	}

	@Override
	public File viewPurchaseDetailsReport(String uniqueId, HttpSession userBean, HttpServletRequest request) {

	
		JASPER_TEMPLATE_REPORT = "//jasper//purchaseInvoiceNew.jasper"; 
		String reportPath = ""; 
		PurchaseVO purchasevo = new PurchaseVO();
		FileOutputStream output = null; File file = null; String reportType = "pdf";
		Session session = sessionFactory.openSession(); 
		String clientCode = (String)userBean.getAttribute("clientCode"); 
		DigitToWordUtil digitToWord = new DigitToWordUtil();
		List<PurchaseTransactionHeader> purchaseHeaderDetails = new ArrayList<PurchaseTransactionHeader>();
		List<PurchaseTransactionDetails> purchaseProductList = new ArrayList<PurchaseTransactionDetails>();
		try {
			
			// 1. Add report parameters
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("CONTEXT",userBean.getServletContext().getRealPath("/"));
			URL japerFileURL = this.getClass().getClassLoader().getResource(JASPER_TEMPLATE_REPORT);
			String fileName = "";
			try {
				fileName = URLDecoder.decode(japerFileURL.getFile(), "UTF-8");
			} catch (UnsupportedEncodingException e) {}
			
			purchaseHeaderDetails = session.createNativeQuery(PurchaseConstant.VIEW_PURCHASE_HEADER_DETAILS)
					.setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
			//System.out.println("--purchaseHeaderDetails--"+purchaseHeaderDetails.size());
			Double feeAmt ;
			int feeTotal1 = 0;
			int flag = 0 ;
			String netAmountWord2 = "";
			for(PurchaseTransactionHeader listPurchaseInvoice : purchaseHeaderDetails) {
					feeAmt = listPurchaseInvoice.getNetAmount();
					feeTotal1 = (int) Math.round(feeAmt);
					Double dValue = new Double(decimalAmt(feeTotal1,2));
					int amtWords = dValue.intValue();
					String netAmountWord = digitToWord.convert(feeTotal1) + " Rupees ";
					String netAmountWord1 = "";
					DecimalFormat df = new DecimalFormat("#.00");
					String amt = df.format(dValue);
					int paise = Integer.parseInt(((String) amt.toString()).split("\\.")[1]);
					if (paise != 0) {
						netAmountWord1 += " And ";
						netAmountWord1 += digitToWord.convert(paise);
						netAmountWord1 += " Paise";
					}
					 netAmountWord2 = netAmountWord + netAmountWord1 + " Only"; 
				listPurchaseInvoice.setRupees(netAmountWord2);
				
				String[] temparray=listPurchaseInvoice.getCompanyName().split(",");
				listPurchaseInvoice.setCompanyName(temparray[0]);
				listPurchaseInvoice.setTrustName(temparray[1]);
				listPurchaseInvoice.setDeptName(temparray[2]);
				
			}
			
			purchaseProductList = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_PRUDUCT_LIST)
						.setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionDetails.class)).list();
			
			JasperPrint jp = JasperFillManager.fillReport(fileName,params, new JRBeanCollectionDataSource(purchaseHeaderDetails));
			// 6. Create an output byte stream where data will be written
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			// 7. Export report
			Date curDate = new Date();
			String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
			String fName = "Purchase_Order_Details_" + dateString + "." + reportType;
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
			//System.out.println("file-->"+file);
			
			purchaseHeaderDetails = null;
			purchaseProductList = null;
		} catch (Exception e){
			System.out.println(e.getMessage());
			logger.error("Could not get Sales details : \n" + e.getMessage());
		}
		return file;
			
	}
}
