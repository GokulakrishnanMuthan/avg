package com.app.avg.inventory.model;

import java.util.ArrayList;
import java.util.List;

import com.app.avg.entity.CustomerDetails;
import com.app.avg.entity.Inventory;
import com.app.avg.entity.Metadata;
import com.app.avg.entity.Publisher;
import com.app.avg.entity.SalesTransactionDetails;
import com.app.avg.entity.SalesTransactionHeader;

public class InventoryVO {

	private Boolean valid;
	private String errorMsg;
	private String responseMsg;
	
	private List<Inventory> inventoryDetails ;
	private List<Inventory> saveInventoryDetails ;
	private List<Inventory> publisherDetails ;
	private List<Metadata> itemTypeList ;
	private List<Metadata> UOMList ;
	private List<Metadata> languageList ;
	/*	private List<InventoryVO> customerProductsDescriptionList ;
	private List<InventoryVO> salesTransactionMetadataList ;
	private List<SalesTransactionDetails> saveSalesTransactionDetailsData ;
	private List<SalesTransactionHeader> saveSalesTransactionHeaderData ;
	private List<CustomerDetails> saveCustomerDeatils ;
	
	private List<SalesTransactionHeader> salesDetails ;
	private List<SalesTransactionHeader> salesHeaderDetails ;
	private List<SalesTransactionDetails> salesTransactionDetails ;*/
	
	/*closing stock*/
	private List<InventoryVO> inventoryClosingStockDataList = new ArrayList<InventoryVO>();
	private List<Inventory> inventoryClosingStockSaveData = new ArrayList<Inventory>();
	
	private List<Publisher> vendorDetails ;
	private List<Publisher> saveVendorDetails ;
	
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
	 * @return the inventoryDetails
	 */
	public List<Inventory> getInventoryDetails() {
		return inventoryDetails;
	}
	/**
	 * @param inventoryDetails the inventoryDetails to set
	 */
	public void setInventoryDetails(List<Inventory> inventoryDetails) {
		this.inventoryDetails = inventoryDetails;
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
	 * @return the publisherDetails
	 */
	public List<Inventory> getPublisherDetails() {
		return publisherDetails;
	}
	/**
	 * @param publisherDetails the publisherDetails to set
	 */
	public void setPublisherDetails(List<Inventory> publisherDetails) {
		this.publisherDetails = publisherDetails;
	}
	/**
	 * @return the responseMsg
	 */
	public String getResponseMsg() {
		return responseMsg;
	}
	/**
	 * @param responseMsg the responseMsg to set
	 */
	public void setResponseMsg(String responseMsg) {
		this.responseMsg = responseMsg;
	}
	/**
	 * @return the itemTypeList
	 */
	public List<Metadata> getItemTypeList() {
		return itemTypeList;
	}
	/**
	 * @param itemTypeList the itemTypeList to set
	 */
	public void setItemTypeList(List<Metadata> itemTypeList) {
		this.itemTypeList = itemTypeList;
	}
	/**
	 * @return the uOMList
	 */
	public List<Metadata> getUOMList() {
		return UOMList;
	}
	/**
	 * @param uOMList the uOMList to set
	 */
	public void setUOMList(List<Metadata> uOMList) {
		UOMList = uOMList;
	}
	/**
	 * @return the languageList
	 */
	public List<Metadata> getLanguageList() {
		return languageList;
	}
	/**
	 * @param languageList the languageList to set
	 */
	public void setLanguageList(List<Metadata> languageList) {
		this.languageList = languageList;
	}
	/**
	 * @return the inventoryClosingStockDataList
	 */
	public List<InventoryVO> getInventoryClosingStockDataList() {
		return inventoryClosingStockDataList;
	}
	/**
	 * @param inventoryClosingStockDataList the inventoryClosingStockDataList to set
	 */
	public void setInventoryClosingStockDataList(List<InventoryVO> inventoryClosingStockDataList) {
		this.inventoryClosingStockDataList = inventoryClosingStockDataList;
	}
	/**
	 * @return the inventoryClosingStockSaveData
	 */
	public List<Inventory> getInventoryClosingStockSaveData() {
		return inventoryClosingStockSaveData;
	}
	/**
	 * @param inventoryClosingStockSaveData the inventoryClosingStockSaveData to set
	 */
	public void setInventoryClosingStockSaveData(List<Inventory> inventoryClosingStockSaveData) {
		this.inventoryClosingStockSaveData = inventoryClosingStockSaveData;
	}
	/**
	 * @return the vendorDetails
	 */
	public List<Publisher> getVendorDetails() {
		return vendorDetails;
	}
	/**
	 * @param vendorDetails the vendorDetails to set
	 */
	public void setVendorDetails(List<Publisher> vendorDetails) {
		this.vendorDetails = vendorDetails;
	}
	/**
	 * @return the saveVendorDetails
	 */
	public List<Publisher> getSaveVendorDetails() {
		return saveVendorDetails;
	}
	/**
	 * @param saveVendorDetails the saveVendorDetails to set
	 */
	public void setSaveVendorDetails(List<Publisher> saveVendorDetails) {
		this.saveVendorDetails = saveVendorDetails;
	}

}
