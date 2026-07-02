package com.app.avg.salestransaction.dao.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.net.URL;
import java.net.URLDecoder;

import jakarta.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.app.avg.common.EmailConfig;
import com.app.avg.entity.CompanyDetails;
import com.app.avg.entity.CustomerDetails;
import com.app.avg.entity.Inventory;
import com.app.avg.entity.Metadata;
import com.app.avg.entity.SalesTransactionDetails;
import com.app.avg.entity.SalesTransactionHeader;
import com.app.avg.jasperreports.dao.constant.JasperReportConstant;
import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.salestransaction.dao.SalesTransactionDao;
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
import org.apache.commons.io.output.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

@Repository("salesTransactionDao")
@Transactional
public class SalesTransactionDaoImpl implements SalesTransactionDao {

	private Logger logger = Logger.getLogger(SalesTransactionDaoImpl.class);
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
	public SalesTransactionVO getStoreCompanyDetails(HttpSession userBean) throws Exception {
		logger.info("inside get company and product description list function");
		Session session = sessionFactory.openSession();
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		List<SalesTransactionVO> storeCompanyDetails = new ArrayList<SalesTransactionVO>();
		List<SalesTransactionVO> customerProductsDescriptionList = new ArrayList<SalesTransactionVO>();
		List<SalesTransactionVO> salesTransactionMetadataList = new ArrayList<SalesTransactionVO>();
		try {
			/*company Details - For Header details*/
			storeCompanyDetails = session.createNativeQuery(SalesTransactionConstant.GET_COMPANY_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CompanyDetails.class)).list();
			companyDetailsVo.setStoreCompanyDetails(storeCompanyDetails);
			storeCompanyDetails = null;
			/*Sales Transactions - Product List*/
			customerProductsDescriptionList = session.createNativeQuery(SalesTransactionConstant.GET_PRODUCTS_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
			companyDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
			customerProductsDescriptionList = null;
			/*Metadata - PaymentMode,DeliveryMode,CardType*/
			salesTransactionMetadataList = session.createNativeQuery(SalesTransactionConstant.GET_SALES_TRANSACTIONS_METADATA)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).list();
			companyDetailsVo.setSalesTransactionMetadataList(salesTransactionMetadataList);
			salesTransactionMetadataList = null;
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
	@SuppressWarnings("unchecked")
	@Override
	public SalesTransactionVO saveSalesTrasantionDetails(SalesTransactionVO saveSalesTransactionDataVo,HttpSession userBean) throws Exception {
		logger.info("inside save sales transaction");
		Session session = sessionFactory.openSession(); 
		SalesTransactionVO saveStVo = new SalesTransactionVO();
		Transaction tx = session.beginTransaction();
		List<Inventory> reorderLevelDetails = new ArrayList<Inventory>();
		try {
			String invoiceNumber = "";
			String saveInvoiceNumber = "";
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
			String lastInvoiceNo = (String) session.createNativeQuery("select ifnull(max(hc.Invoice_Number),0) from Sales_Transaction_Header as hc where hc.Is_deleted<>'Y'")
					.uniqueResult();
			if(lastInvoiceNo.equalsIgnoreCase("0")){
				lastInvoiceNo = "AVG/"+invoiceNumber+"/00000";
			}
			System.out.println("lastInvoiceNo-->"+lastInvoiceNo);
			System.out.println("invoiceNumber-->"+invoiceNumber);
			String[] splitInvoiceNo = lastInvoiceNo.toString().split(invoiceNumber+"/"); 
			System.out.println("splitInvoiceNo-->"+splitInvoiceNo);
			System.out.println("splitInvoiceNo-1->"+splitInvoiceNo[1]);
			System.out.println("splitInvoiceNo-+1->"+Integer.parseInt(splitInvoiceNo[1])+1);
			
			int length = String.valueOf(Integer.parseInt(splitInvoiceNo[1])+1).length();
			if(length == 1){
				saveInvoiceNumber = "AVG/"+invoiceNumber+"/0000"+(Integer.parseInt(splitInvoiceNo[1])+1);
			}else if(length == 2){
				saveInvoiceNumber = "AVG/"+invoiceNumber+"/000"+(Integer.parseInt(splitInvoiceNo[1])+1);
			}else if(length == 3){
				saveInvoiceNumber = "AVG/"+invoiceNumber+"/00"+(Integer.parseInt(splitInvoiceNo[1])+1);
			}else if(length == 4){
				saveInvoiceNumber = "AVG/"+invoiceNumber+"/0"+(Integer.parseInt(splitInvoiceNo[1])+1);
			}else{
				saveInvoiceNumber = "AVG/"+invoiceNumber+"/"+(Integer.parseInt(splitInvoiceNo[1])+1);
			}
			if(saveSalesTransactionDataVo.getSaveSalesTransactionHeaderData().size() > 0){
				Date transactionDate = null;
				Date chequeDate = null;
				Date receiptDate = null;
				SalesTransactionHeader saveTransHeaderDetails = saveSalesTransactionDataVo.getSaveSalesTransactionHeaderData().get(0);
				CustomerDetails saveCustomerDetails = saveSalesTransactionDataVo.getSaveCustomerDeatils().get(0);
				
					if(!saveTransHeaderDetails.getTransactionDateStr().equalsIgnoreCase("") && !saveTransHeaderDetails.getTransactionDateStr().equalsIgnoreCase(null)){
						transactionDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveTransHeaderDetails.getTransactionDateStr());
					}
					if(!saveTransHeaderDetails.getChequeDateStr().equalsIgnoreCase("") && !saveTransHeaderDetails.getChequeDateStr().equalsIgnoreCase(null)){
						chequeDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveTransHeaderDetails.getChequeDateStr());
					}
					if(!saveTransHeaderDetails.getReceiptDateStr().equalsIgnoreCase("") && !saveTransHeaderDetails.getReceiptDateStr().equalsIgnoreCase(null)){
						receiptDate = new SimpleDateFormat("MM/dd/yyyy").parse(saveTransHeaderDetails.getReceiptDateStr());
					}
					if(saveTransHeaderDetails.getInvoiceNumber().equalsIgnoreCase("")){
						saveTransHeaderDetails.setIsdeleted("N");
						saveTransHeaderDetails.setInvoiceNumber(saveInvoiceNumber);
						saveStVo.setUrl(saveInvoiceNumber);
						saveTransHeaderDetails.setTransactionDate(transactionDate);
						saveTransHeaderDetails.setChequeDate(chequeDate);
						saveTransHeaderDetails.setReceiptDate(receiptDate);
						saveTransHeaderDetails.setLastModifiedDate(new Date());
						session.save(saveTransHeaderDetails);
						session.flush();
					}else{
						saveInvoiceNumber = saveTransHeaderDetails.getInvoiceNumber();
						saveStVo.setUrl(saveInvoiceNumber);
						session.createNativeQuery("update sales_transaction_header th set th.Transaction_Date=:transactionDate,th.OrderNumber=:orderNumber,th.Transaction_Reference_Number=:transactionReferenceNumber,th.ShippTo_Name=:shippToName,th.ShippTo_Address=:shippToAddress,th.ShippTo_Phone=:shippToPhone,th.ShippTo_City=:shippToCity,th.ShippTo_State=:shippToState,th.ShippTo_Country=:shippToCountry,"
												+"th.ShippTo_ZipCode=:shippToZipCode,th.Transaction_Gross_Value=:transactionGrossValue,th.Transaction_Total_Discount=:transactionTotalDiscount,th.Transaction_Delivery_Mode=:transactionDeliveryMode,th.Transaction_Delivery_Charges=:transactionDeliveryCharges,th.Transaction_Net_Amount=:transactionNetAmount,th.Transaction_Payment_Mode=:transactionPaymentMode,"
												+"th.Transaction_Card_Holder_Name=:transactionCardHolderName,th.Transaction_Card_Type=:transactionCardType,th.Transaction_Card_Last_digits=:transactionCardLastdigits,th.Transaction_Card_Expiry=:transactionCardExpiry,th.Transaction_Bank=:transactionBank,th.Transaction_Bank_Reference_Number=:chequeDDNumber,th.Transaction_Bank_Reference_Date=:chequeDate,"
												+"th.Receipt_Number=:receiptNumber,th.Receipt_Date=:receiptDate,th.SalesInvoice_BillingStatus=:salesInvoiceBillingStatus,th.Last_Modified_By=:userName,th.Last_Modified_Date=now() where th.Invoice_Number=:invoiceNo")
						.setParameter("invoiceNo", saveTransHeaderDetails.getInvoiceNumber()).setParameter("transactionDate", transactionDate).setParameter("orderNumber", saveTransHeaderDetails.getOrderNumber()).setParameter("transactionReferenceNumber", saveTransHeaderDetails.getTransactionReferenceNumber()).setParameter("shippToName", saveTransHeaderDetails.getShippToName()).setParameter("shippToAddress", saveTransHeaderDetails.getShippToAddress())
						.setParameter("shippToPhone", saveTransHeaderDetails.getShippToPhone()).setParameter("shippToCity", saveTransHeaderDetails.getShippToCity()).setParameter("shippToState", saveTransHeaderDetails.getShippToState()).setParameter("shippToCountry", saveTransHeaderDetails.getShippToCountry()).setParameter("shippToZipCode", saveTransHeaderDetails.getShippToZipCode()).setParameter("transactionGrossValue", saveTransHeaderDetails.getTransactionGrossValue())
						.setParameter("transactionTotalDiscount", saveTransHeaderDetails.getTransactionTotalDiscount()).setParameter("transactionDeliveryMode", saveTransHeaderDetails.getTransactionDeliveryMode()).setParameter("transactionDeliveryCharges", saveTransHeaderDetails.getTransactionDeliveryCharges()).setParameter("transactionNetAmount", saveTransHeaderDetails.getTransactionNetAmount())
						.setParameter("transactionPaymentMode", saveTransHeaderDetails.getTransactionPaymentMode()).setParameter("transactionCardHolderName", saveTransHeaderDetails.getTransactionCardHolderName()).setParameter("transactionCardType", saveTransHeaderDetails.getTransactionCardType()).setParameter("transactionCardLastdigits", saveTransHeaderDetails.getTransactionCardLastdigits())
						.setParameter("transactionCardExpiry", saveTransHeaderDetails.getTransactionCardExpiry()).setParameter("transactionBank", saveTransHeaderDetails.getTransactionBank()).setParameter("chequeDDNumber", saveTransHeaderDetails.getChequeDDNumber()).setParameter("chequeDate", chequeDate).setParameter("receiptNumber", saveTransHeaderDetails.getReceiptNumber()).setParameter("receiptDate", receiptDate)
						.setParameter("salesInvoiceBillingStatus", saveTransHeaderDetails.getSalesInvoiceBillingStatus()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					}
					
					BigInteger phoneNo = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from SalesTransaction_CustomerDetails cd where cd.Customer_Phone=:phoneNo")
							.setParameter("phoneNo", saveCustomerDetails.getCustomerPhone()).uniqueResult());
					
					if(phoneNo.intValue() == 0){
						saveCustomerDetails.setIsdeleted("N");
						saveCustomerDetails.setLastTransactionDate(transactionDate);
						saveCustomerDetails.setLastModifiedDate(new Date());
						session.save(saveCustomerDetails);
						session.flush();
					}else{
						session.createNativeQuery("insert into salestransaction_customerdetails_history select * from salestransaction_customerdetails sc where sc.Customer_Phone=:phone and sc.Is_deleted<>'Y'")
						.setParameter("phone",saveCustomerDetails.getCustomerPhone()).executeUpdate();
						
						session.createNativeQuery("update SalesTransaction_CustomerDetails cd set cd.Customer_Name=:customerName,cd.Customer_Address=:cusAddress,cd.Customer_City=:cusCity,cd.Customer_State=:cusState,cd.Customer_Country=:cusCountry,cd.Customer_ZipCode=:cusZipCode,cd.Customer_EMail=:cusEmail,cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Customer_Phone=:phoneNo")
						.setParameter("customerName", saveCustomerDetails.getCustomerName()).setParameter("cusAddress", saveCustomerDetails.getCustomerAddress()).setParameter("cusCity", saveCustomerDetails.getCustomerCity())
						.setParameter("cusState", saveCustomerDetails.getCustomerState()).setParameter("cusZipCode", saveCustomerDetails.getCustomerZipCode()).setParameter("cusEmail", saveCustomerDetails.getCustomerEMail())
						.setParameter("cusCountry", saveCustomerDetails.getCustomerCountry()).setParameter("phoneNo", saveCustomerDetails.getCustomerPhone()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					}
					
			}
			BigInteger transactionId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select ifnull(max(hc.Transaction_ID),0) from Sales_Transaction_Header as hc where hc.Is_deleted<>'Y'")
					.uniqueResult());
			String reorderLevelItemID = "";
			if(saveSalesTransactionDataVo.getSaveSalesTransactionDetailsData().size() > 0){
				BigInteger transactionUniqueId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select ifnull(max(hc.TransactionDetailsId),0) from Sales_Transaction_Details as hc where hc.Is_deleted<>'Y'")
						.uniqueResult());
				BigInteger invoiceNumberCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from sales_transaction_details td where td.Invoice_Number=:saveInvoiceNumber")
						.setParameter("saveInvoiceNumber", saveInvoiceNumber).uniqueResult());
				int transID = transactionUniqueId.intValue(); 
				if(invoiceNumberCount.intValue() > 0){
					session.createNativeQuery("DELETE FROM sales_transaction_details WHERE Invoice_Number=:saveInvoiceNumber")
					.setParameter("saveInvoiceNumber",saveInvoiceNumber).executeUpdate();
				}
				for(SalesTransactionDetails saveSalesTransaction : saveSalesTransactionDataVo.getSaveSalesTransactionDetailsData()){  
					transID++;
					saveSalesTransaction.setTransactionDetailsId(transID);
					saveSalesTransaction.setTransactionID(transactionId.intValue());
					saveSalesTransaction.setInvoiceNumber(saveInvoiceNumber);
					saveSalesTransaction.setIsdeleted("N");
					saveSalesTransaction.setLastModifiedDate(new Date());
					session.save(saveSalesTransaction);
					
					session.createNativeQuery("insert into inventory_history select * from Inventory as inv where inv.Item_ID=:itemID")
					.setParameter("itemID",saveSalesTransaction.getInventoryItemID()).executeUpdate();
					
					session.createNativeQuery("update Inventory it set it.Item_Available_Quantity=:availableQty,it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.Item_ID=:itemID")
					.setParameter("availableQty", saveSalesTransaction.getAvailableQty()).setParameter("itemID", saveSalesTransaction.getInventoryItemID())
					.setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					
					reorderLevelItemID = reorderLevelItemID + saveSalesTransaction.getItemID()+',';
				}
			}
			tx.commit();
			if (reorderLevelItemID != null && reorderLevelItemID.length() > 0 && reorderLevelItemID.charAt(reorderLevelItemID.length() - 1) == ',') {
				reorderLevelItemID = reorderLevelItemID.substring(0, reorderLevelItemID.length() - 1);
		    }
			
			reorderLevelDetails = session.createNativeQuery("select i.Item_ID as itemID,i.Item_Code as itemCode,i.Item_Description as itemDescription,i.Item_Reorder_Level as itemReorderLevel,i.Item_Available_Quantity as itemAvailableQuantity from inventory as i where i.Company_Code='001' and i.Item_ID in ("+reorderLevelItemID.trim()+") and i.Item_Available_Quantity < ifnull(i.Item_Reorder_Level,'0') and i.Item_Reorder_Level <>'' ")
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
			saveStVo.setReorderLevelDetails(reorderLevelDetails);
			reorderLevelDetails = null;
			saveStVo.setValid(true);
			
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
	public SalesTransactionVO getSalesDetails(HttpSession userBean) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		SalesTransactionVO salesDetailsVo = new SalesTransactionVO();
		List<SalesTransactionHeader> salesDetails = new ArrayList<SalesTransactionHeader>();
		try {
			salesDetails = session.createNativeQuery(SalesTransactionConstant.GET_SALES_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionHeader.class)).list();
			
			salesDetailsVo.setSalesDetails(salesDetails);
			salesDetails = null;
			salesDetailsVo.setValid(true);
		} catch (Exception e){
			salesDetailsVo.setValid(false);
			salesDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Sales details : \n" + e.getMessage());
		}
		return salesDetailsVo;
	}

	@Override
	public File viewSalesReport(SalesTransactionVO saveSalesTransactionHeaderData, HttpSession userBean) throws Exception {
		JASPER_TEMPLATE_REPORT = "//jasper//donationReceipt.jasper"; 
		String reportPath = ""; 
		SalesTransactionVO salesvo = new SalesTransactionVO();
		FileOutputStream output = null; File file = null; 
		String reportType = saveSalesTransactionHeaderData.getReportType();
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
				for(SalesTransactionHeader listFee : saveSalesTransactionHeaderData.getSaveSalesTransactionHeaderData()) {
					if(flag == 0) {
						feeAmt = listFee.getTransactionNetAmount();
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
					listFee.setRupees(netAmountWord2);
					
					String tarr[]=listFee.getTransactionDateStr().split("/");
					String newdate=tarr[1]+"/"+tarr[0]+"/"+tarr[2];
					listFee.setTransactionDateStr(newdate);
				}
				JasperPrint jp = JasperFillManager.fillReport(fileName,params, new JRBeanCollectionDataSource(saveSalesTransactionHeaderData.getSaveSalesTransactionHeaderData()));
				// 6. Create an output byte stream where data will be written
				ByteArrayOutputStream baos = new ByteArrayOutputStream();
				// 7. Export report
				Date curDate = new Date();
				String dateString = curDate.getDate() + "" + (curDate.getMonth() + 1) + "" + (curDate.getYear() + 1900) + "_" + curDate.getTime();
				String fName = "Sales_Details" + dateString + "." + "pdf";
				String relativeWebPath = "/" + REPORT_FOLDERNAME;
				FILE_TEMPDOWNLOAD_PATH = userBean.getServletContext().getRealPath(relativeWebPath) + File.separator;
				File rptdir = new File(FILE_TEMPDOWNLOAD_PATH);
				if (!rptdir.exists()) {
					rptdir.mkdir();
				}
				reportPath = FILE_TEMPDOWNLOAD_PATH + fName;		
				file = new File(reportPath);
//				if (reportType.equals("pdf")) {
					output = new FileOutputStream(file);
					JasperExportManager.exportReportToPdfStream(jp, output);
				/*}else {
					output = new FileOutputStream(file);
					JRTextExporter exporter = new JRTextExporter();
					exporter.setParameter(JRTextExporterParameter.JASPER_PRINT, jp);
					exporter.setParameter(JRTextExporterParameter.OUTPUT_FILE, file);
					exporter.setParameter(JRTextExporterParameter.OUTPUT_STREAM, output);

					exporter.setParameter(JRTextExporterParameter.LINE_SEPARATOR, "\r\n");
					exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Float(5.55));
					exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Float(11.9));
					exporter.setParameter(JRTextExporterParameter.BETWEEN_PAGES_TEXT, String.valueOf((char)12));
					exporter.exportReport();
					output.flush();
					file = removeEmptyLines(file);
					salesvo.setErrorMsg("Sales Invoice Report Generated Successfully");
				}*/
				salesvo.setValid(true);
				saveSalesTransactionHeaderData.setUrl(reportPath);
				saveSalesTransactionHeaderData.setFileName(fName);
				salesvo.setReportType(reportType);
				/*if (reportType.equals("email")) {
					saveSalesTransactionHeaderData.setUrl(reportPath);
					mailSuccess = EmailConfig.getEmailConfigTransactionInvoice(saveSalesTransactionHeaderData);
					if(mailSuccess){
						salesvo.setValid(true);
						salesvo.setUrl("");
					} else {
						salesvo.setValid(false);
					}
				}*/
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
	
	@Override
	@SuppressWarnings("unchecked")
	public SalesTransactionVO getCustomerSalesDetails(String uniqueId,String idType,HttpSession userBean) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		SalesTransactionVO salesDetailsVo = new SalesTransactionVO();
		List<SalesTransactionHeader> salesHeaderDetails = new ArrayList<SalesTransactionHeader>();
		List<SalesTransactionDetails> salesTransactionDetails = new ArrayList<SalesTransactionDetails>();
		try {
			if(idType.equalsIgnoreCase("transactionId")){
				salesHeaderDetails = session.createNativeQuery(SalesTransactionConstant.GET_SALES_HEADER_DETAILS)
						.setParameter("transactionId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionHeader.class)).list();
				
				salesTransactionDetails = session.createNativeQuery(SalesTransactionConstant.GET_SALES_TRANSACTION_DETAILS)
						.setParameter("transactionId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionDetails.class)).list();
			}
			if(idType.equalsIgnoreCase("phoneNo")){
				salesHeaderDetails = session.createNativeQuery(SalesTransactionConstant.GET_CUSTOMER_DETAILS)
						.setParameter("phoneNo",uniqueId).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CustomerDetails.class)).list();
			}
			salesDetailsVo.setSalesHeaderDetails(salesHeaderDetails);
			salesDetailsVo.setSalesTransactionDetails(salesTransactionDetails);
			salesHeaderDetails = null;
			salesTransactionDetails = null;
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
	public JasperReportVO getSalesregisterReportDetails(String fromDate,String toDate,HttpSession userBean) throws Exception {
		logger.info("inside get Sales list");
		Session session = sessionFactory.openSession();
		JasperReportVO jasperReportVo = new JasperReportVO();
		List<JasperReportVO> transactionList = new ArrayList<JasperReportVO>();
		List<SalesTransactionDetails> salesTransactionDetails = new ArrayList<SalesTransactionDetails>();
		try {
			System.out.println("getSalesregisterReportDetails fromDate-->"+fromDate);
		//	System.out.println("toDate-->"+toDate);
			String[] farr=fromDate.split("/");
			String fdate=farr[2]+"-"+farr[0]+"-"+farr[1];
			
			String[] tarr=toDate.split("/");
			String tdate=tarr[2]+"-"+tarr[0]+"-"+tarr[1];
					
			//System.out.println("fdate-->"+fdate);
			//System.out.println("tdate-->"+tdate);
			
			transactionList = session.createNativeQuery(SalesTransactionConstant.GET_SALESREGISTER_DETAILS)
					.setParameter("fromDate", fdate).setParameter("toDate", tdate)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.class)).list();
			
			jasperReportVo.setSalesRegisterList(transactionList);
			transactionList = null;
			jasperReportVo.setValid(true);
		} catch (Exception e){
			jasperReportVo.setValid(false);
			jasperReportVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Sales details : \n" + e.getMessage());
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
}
