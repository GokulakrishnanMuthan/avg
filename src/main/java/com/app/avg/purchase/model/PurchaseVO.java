package com.app.avg.purchase.model;

import java.util.ArrayList;
import java.util.List;

import com.app.avg.entity.AVG_GRN;
import com.app.avg.entity.CustomerDetails;
import com.app.avg.entity.EmailNotification;
import com.app.avg.entity.Inventory;
import com.app.avg.entity.PurchaseTransactionDetails;
import com.app.avg.entity.PurchaseTransactionHeader;
import com.app.avg.entity.PurchaseTransactionVendorDetails;
import com.app.avg.entity.SalesTransactionDetails;
import com.app.avg.entity.SalesTransactionHeader;

public class PurchaseVO {

	private Boolean valid;
	private String errorMsg;
	
	private List<PurchaseVO> storeCompanyDetails ;
	private List<PurchaseVO> customerProductsDescriptionList ;
	private List<PurchaseVO> salesTransactionMetadataList ;
	private List<PurchaseTransactionDetails> savePurchaseDetails ;
	private List<PurchaseTransactionHeader> savePurchaseHeaderDetails ;
	private List<PurchaseTransactionVendorDetails> saveVenderDeatils ;
	private List<Inventory> saveInventoryDetails ;
	private List<AVG_GRN> saveGRN_Details ;
	
	private List<PurchaseTransactionHeader> purchaseProductDetails ;
	private List<PurchaseTransactionHeader> purchaseHeaderDetails ;
	private List<PurchaseTransactionDetails> purchaseProductList ;
	
	private List<PurchaseTransactionVendorDetails> venderDetails ;
	private List<PurchaseTransactionHeader>emailTransactionReportList;
	private List<PurchaseVO> publisherDetails ;
	private List<PurchaseTransactionHeader> purchaseApprovedDetails ;
	private List<EmailNotification> mailReceiverDetails ;

	private String url;
	private String invoiceNumber;
	private String reportType;
	private String fileName;
	
	
	/**
	 * @return the valid
	 */
	public Boolean getValid() {
		return valid;
	}

	/**
	 * @param valid the valid to set
	 */
	public void setValid(Boolean valid) {
		this.valid = valid;
	}

	/**
	 * @return the errorMsg
	 */
	public String getErrorMsg() {
		return errorMsg;
	}

	/**
	 * @param errorMsg the errorMsg to set
	 */
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	/**
	 * @return the storeCompanyDetails
	 */
	public List<PurchaseVO> getStoreCompanyDetails() {
		return storeCompanyDetails;
	}

	/**
	 * @param storeCompanyDetails the storeCompanyDetails to set
	 */
	public void setStoreCompanyDetails(List<PurchaseVO> storeCompanyDetails) {
		this.storeCompanyDetails = storeCompanyDetails;
	}

	/**
	 * @return the customerProductsDescriptionList
	 */
	public List<PurchaseVO> getCustomerProductsDescriptionList() {
		return customerProductsDescriptionList;
	}

	/**
	 * @param customerProductsDescriptionList the customerProductsDescriptionList to set
	 */
	public void setCustomerProductsDescriptionList(List<PurchaseVO> customerProductsDescriptionList) {
		this.customerProductsDescriptionList = customerProductsDescriptionList;
	}

	/**
	 * @return the salesTransactionMetadataList
	 */
	public List<PurchaseVO> getSalesTransactionMetadataList() {
		return salesTransactionMetadataList;
	}

	/**
	 * @param salesTransactionMetadataList the salesTransactionMetadataList to set
	 */
	public void setSalesTransactionMetadataList(List<PurchaseVO> salesTransactionMetadataList) {
		this.salesTransactionMetadataList = salesTransactionMetadataList;
	}


	/**
	 * @return the savePurchaseDetails
	 */
	public List<PurchaseTransactionDetails> getSavePurchaseDetails() {
		return savePurchaseDetails;
	}

	/**
	 * @param savePurchaseDetails the savePurchaseDetails to set
	 */
	public void setSavePurchaseDetails(List<PurchaseTransactionDetails> savePurchaseDetails) {
		this.savePurchaseDetails = savePurchaseDetails;
	}

	/**
	 * @return the savePurchaseHeaderDetails
	 */
	public List<PurchaseTransactionHeader> getSavePurchaseHeaderDetails() {
		return savePurchaseHeaderDetails;
	}

	/**
	 * @param savePurchaseHeaderDetails the savePurchaseHeaderDetails to set
	 */
	public void setSavePurchaseHeaderDetails(List<PurchaseTransactionHeader> savePurchaseHeaderDetails) {
		this.savePurchaseHeaderDetails = savePurchaseHeaderDetails;
	}


	/**
	 * @return the saveVenderDeatils
	 */
	public List<PurchaseTransactionVendorDetails> getSaveVenderDeatils() {
		return saveVenderDeatils;
	}

	/**
	 * @param saveVenderDeatils the saveVenderDeatils to set
	 */
	public void setSaveVenderDeatils(List<PurchaseTransactionVendorDetails> saveVenderDeatils) {
		this.saveVenderDeatils = saveVenderDeatils;
	}

	/**
	 * @return the purchaseProductDetails
	 */
	public List<PurchaseTransactionHeader> getPurchaseProductDetails() {
		return purchaseProductDetails;
	}

	/**
	 * @param purchaseProductDetails the purchaseProductDetails to set
	 */
	public void setPurchaseProductDetails(List<PurchaseTransactionHeader> purchaseProductDetails) {
		this.purchaseProductDetails = purchaseProductDetails;
	}

	/**
	 * @return the purchaseHeaderDetails
	 */
	public List<PurchaseTransactionHeader> getPurchaseHeaderDetails() {
		return purchaseHeaderDetails;
	}

	/**
	 * @param purchaseHeaderDetails the purchaseHeaderDetails to set
	 */
	public void setPurchaseHeaderDetails(List<PurchaseTransactionHeader> purchaseHeaderDetails) {
		this.purchaseHeaderDetails = purchaseHeaderDetails;
	}

	/**
	 * @return the purchaseProductList
	 */
	public List<PurchaseTransactionDetails> getPurchaseProductList() {
		return purchaseProductList;
	}

	/**
	 * @param purchaseProductList the purchaseProductList to set
	 */
	public void setPurchaseProductList(List<PurchaseTransactionDetails> purchaseProductList) {
		this.purchaseProductList = purchaseProductList;
	}

	/**
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}

	/**
	 * @param url the url to set
	 */
	public void setUrl(String url) {
		this.url = url;
	}

	/**
	 * @return the invoiceNumber
	 */
	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	/**
	 * @param invoiceNumber the invoiceNumber to set
	 */
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	/**
	 * @return the venderDetails
	 */
	public List<PurchaseTransactionVendorDetails> getVenderDetails() {
		return venderDetails;
	}

	/**
	 * @param venderDetails the venderDetails to set
	 */
	public void setVenderDetails(List<PurchaseTransactionVendorDetails> venderDetails) {
		this.venderDetails = venderDetails;
	}

	public List<PurchaseTransactionHeader> getEmailTransactionReportList() {
		return emailTransactionReportList;
	}

	public void setEmailTransactionReportList(List<PurchaseTransactionHeader> emailTransactionReportList) {
		this.emailTransactionReportList = emailTransactionReportList;
	}

	/**
	 * @return the saveInventoryDetails
	 */
	public List<Inventory> getSaveInventoryDetails() {
		return saveInventoryDetails;
	}

	/**
	 * @param saveInventoryDetails the saveInventoryDetails to set
	 */
	public void setSaveInventoryDetails(List<Inventory> saveInventoryDetails) {
		this.saveInventoryDetails = saveInventoryDetails;
	}

	/**
	 * @return the saveGRN_Details
	 */
	public List<AVG_GRN> getSaveGRN_Details() {
		return saveGRN_Details;
	}

	/**
	 * @param saveGRN_Details the saveGRN_Details to set
	 */
	public void setSaveGRN_Details(List<AVG_GRN> saveGRN_Details) {
		this.saveGRN_Details = saveGRN_Details;
	}

	/**
	 * @return the publisherDetails
	 */
	public List<PurchaseVO> getPublisherDetails() {
		return publisherDetails;
	}

	/**
	 * @param publisherDetails the publisherDetails to set
	 */
	public void setPublisherDetails(List<PurchaseVO> publisherDetails) {
		this.publisherDetails = publisherDetails;
	}

	/**
	 * @return the purchaseApprovedDetails
	 */
	public List<PurchaseTransactionHeader> getPurchaseApprovedDetails() {
		return purchaseApprovedDetails;
	}

	/**
	 * @param purchaseApprovedDetails the purchaseApprovedDetails to set
	 */
	public void setPurchaseApprovedDetails(List<PurchaseTransactionHeader> purchaseApprovedDetails) {
		this.purchaseApprovedDetails = purchaseApprovedDetails;
	}

	/**
	 * @return the mailReceiverDetails
	 */
	public List<EmailNotification> getMailReceiverDetails() {
		return mailReceiverDetails;
	}

	/**
	 * @param mailReceiverDetails the mailReceiverDetails to set
	 */
	public void setMailReceiverDetails(List<EmailNotification> mailReceiverDetails) {
		this.mailReceiverDetails = mailReceiverDetails;
	}

	/**
	 * @return the reportType
	 */
	public String getReportType() {
		return reportType;
	}

	/**
	 * @param reportType the reportType to set
	 */
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName the fileName to set
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
