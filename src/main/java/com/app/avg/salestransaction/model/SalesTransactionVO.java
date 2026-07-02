package com.app.avg.salestransaction.model;

import java.util.ArrayList;
import java.util.List;

import com.app.avg.entity.CustomerDetails;
import com.app.avg.entity.Inventory;
import com.app.avg.entity.SalesTransactionDetails;
import com.app.avg.entity.SalesTransactionHeader;

public class SalesTransactionVO {

	private Boolean valid;
	private String errorMsg;
	
	private List<SalesTransactionVO> storeCompanyDetails ;
	private List<SalesTransactionVO> customerProductsDescriptionList ;
	private List<SalesTransactionVO> salesTransactionMetadataList ;
	private List<SalesTransactionDetails> saveSalesTransactionDetailsData ;
	private List<SalesTransactionHeader> saveSalesTransactionHeaderData ;
	private List<CustomerDetails> saveCustomerDeatils ;
	
	private List<SalesTransactionHeader> salesDetails ;
	private List<SalesTransactionHeader> salesHeaderDetails ;
	private List<SalesTransactionDetails> salesTransactionDetails ;
	private List<Inventory> reorderLevelDetails ;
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
	public List<SalesTransactionVO> getStoreCompanyDetails() {
		return storeCompanyDetails;
	}

	/**
	 * @param storeCompanyDetails the storeCompanyDetails to set
	 */
	public void setStoreCompanyDetails(List<SalesTransactionVO> storeCompanyDetails) {
		this.storeCompanyDetails = storeCompanyDetails;
	}

	/**
	 * @return the customerProductsDescriptionList
	 */
	public List<SalesTransactionVO> getCustomerProductsDescriptionList() {
		return customerProductsDescriptionList;
	}

	/**
	 * @param customerProductsDescriptionList the customerProductsDescriptionList to set
	 */
	public void setCustomerProductsDescriptionList(List<SalesTransactionVO> customerProductsDescriptionList) {
		this.customerProductsDescriptionList = customerProductsDescriptionList;
	}

	/**
	 * @return the salesTransactionMetadataList
	 */
	public List<SalesTransactionVO> getSalesTransactionMetadataList() {
		return salesTransactionMetadataList;
	}

	/**
	 * @param salesTransactionMetadataList the salesTransactionMetadataList to set
	 */
	public void setSalesTransactionMetadataList(List<SalesTransactionVO> salesTransactionMetadataList) {
		this.salesTransactionMetadataList = salesTransactionMetadataList;
	}

	/**
	 * @return the saveSalesTransactionDetailsData
	 */
	public List<SalesTransactionDetails> getSaveSalesTransactionDetailsData() {
		return saveSalesTransactionDetailsData;
	}

	/**
	 * @param saveSalesTransactionDetailsData the saveSalesTransactionDetailsData to set
	 */
	public void setSaveSalesTransactionDetailsData(List<SalesTransactionDetails> saveSalesTransactionDetailsData) {
		this.saveSalesTransactionDetailsData = saveSalesTransactionDetailsData;
	}

	/**
	 * @return the saveSalesTransactionHeaderData
	 */
	public List<SalesTransactionHeader> getSaveSalesTransactionHeaderData() {
		return saveSalesTransactionHeaderData;
	}

	/**
	 * @param saveSalesTransactionHeaderData the saveSalesTransactionHeaderData to set
	 */
	public void setSaveSalesTransactionHeaderData(List<SalesTransactionHeader> saveSalesTransactionHeaderData) {
		this.saveSalesTransactionHeaderData = saveSalesTransactionHeaderData;
	}

	/**
	 * @return the salesDetails
	 */
	public List<SalesTransactionHeader> getSalesDetails() {
		return salesDetails;
	}

	/**
	 * @param salesDetails the salesDetails to set
	 */
	public void setSalesDetails(List<SalesTransactionHeader> salesDetails) {
		this.salesDetails = salesDetails;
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
	 * @return the salesHeaderDetails
	 */
	public List<SalesTransactionHeader> getSalesHeaderDetails() {
		return salesHeaderDetails;
	}

	/**
	 * @param salesHeaderDetails the salesHeaderDetails to set
	 */
	public void setSalesHeaderDetails(List<SalesTransactionHeader> salesHeaderDetails) {
		this.salesHeaderDetails = salesHeaderDetails;
	}

	/**
	 * @return the salesTransactionDetails
	 */
	public List<SalesTransactionDetails> getSalesTransactionDetails() {
		return salesTransactionDetails;
	}

	/**
	 * @param salesTransactionDetails the salesTransactionDetails to set
	 */
	public void setSalesTransactionDetails(List<SalesTransactionDetails> salesTransactionDetails) {
		this.salesTransactionDetails = salesTransactionDetails;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	/**
	 * @return the saveCustomerDeatils
	 */
	public List<CustomerDetails> getSaveCustomerDeatils() {
		return saveCustomerDeatils;
	}

	/**
	 * @param saveCustomerDeatils the saveCustomerDeatils to set
	 */
	public void setSaveCustomerDeatils(List<CustomerDetails> saveCustomerDeatils) {
		this.saveCustomerDeatils = saveCustomerDeatils;
	}

	/**
	 * @return the reorderLevelDetails
	 */
	public List<Inventory> getReorderLevelDetails() {
		return reorderLevelDetails;
	}

	/**
	 * @param reorderLevelDetails the reorderLevelDetails to set
	 */
	public void setReorderLevelDetails(List<Inventory> reorderLevelDetails) {
		this.reorderLevelDetails = reorderLevelDetails;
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
