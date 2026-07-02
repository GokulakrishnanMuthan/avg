package com.app.avg.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@SuppressWarnings("serial")
@Entity
@Table(name="purchase_transaction_details")
public class PurchaseTransactionDetails  implements Serializable, Cloneable {

	public static String TYPE = PurchaseTransactionDetails.class.getName();
	
	@Id
	@Column(name = "PurchaseDetails_ID")
	private int purchaseDetailsID = 0;
	
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Column(name = "Purchase_ID")
	private int purchaseID = 0;
	
	@Column(name = "Transaction_Reference_Number")
	private String transactionReferenceNumber = "";
	
	@Column(name = "Item_ID")
	private String itemID = "";
	
	@Column(name = "InvoiceNumber")
	private String invoiceNumber = "";
	
	@Column(name = "Item_Code")
	private String itemCode = "";
	
	@Column(name = "Item_ISBNCode")
	private String itemISBNCode = "";
	
	@Column(name = "Available_Quantity")
	private int availableQuantity = 0;
	
	@Column(name = "Purchase_Quantity")
	private int purchaseQuantity = 0;
	
	@Column(name = "ReceivingQuantity")
	private int receivingQuantity = 0;
	
	@Column(name = "ReceivingQuantityDate")
	private Date receivingQuantityDate = null;
	
	@Column(name = "ProductCostPrice")
	private Double productCostPrice ;
	
	@Column(name = "Purchase_Amount")
	private Double purchaseAmount ;
	
	@Column(name = "Is_deleted")
	private String isdeleted = "N";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate ;
	
	@Transient
	private String itemDescription ;
	
	@Transient
	private Double receivingQty;
	
	@Transient
	private int inventoryAvailableQty;

	/**
	 * @return the tYPE
	 */
	public static String getTYPE() {
		return TYPE;
	}

	/**
	 * @param tYPE the tYPE to set
	 */
	public static void setTYPE(String tYPE) {
		TYPE = tYPE;
	}

	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}

	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	/**
	 * @return the purchaseDetails_ID
	 */
	public int getPurchaseDetails_ID() {
		return purchaseDetailsID;
	}

	/**
	 * @param purchaseDetails_ID the purchaseDetails_ID to set
	 */
	public void setPurchaseDetails_ID(int purchaseDetailsID) {
		this.purchaseDetailsID = purchaseDetailsID;
	}

	/**
	 * @return the purchaseID
	 */
	public int getPurchaseID() {
		return purchaseID;
	}

	/**
	 * @param purchaseID the purchaseID to set
	 */
	public void setPurchaseID(int purchaseID) {
		this.purchaseID = purchaseID;
	}

	/**
	 * @return the transactionReferenceNumber
	 */
	public String getTransactionReferenceNumber() {
		return transactionReferenceNumber;
	}

	/**
	 * @param transactionReferenceNumber the transactionReferenceNumber to set
	 */
	public void setTransactionReferenceNumber(String transactionReferenceNumber) {
		this.transactionReferenceNumber = transactionReferenceNumber;
	}

	/**
	 * @return the itemCode
	 */
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * @param itemCode the itemCode to set
	 */
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	/**
	 * @return the itemISBNCode
	 */
	public String getItemISBNCode() {
		return itemISBNCode;
	}

	/**
	 * @param itemISBNCode the itemISBNCode to set
	 */
	public void setItemISBNCode(String itemISBNCode) {
		this.itemISBNCode = itemISBNCode;
	}

	/**
	 * @return the availableQuantity
	 */
	public int getAvailableQuantity() {
		return availableQuantity;
	}

	/**
	 * @param availableQuantity the availableQuantity to set
	 */
	public void setAvailableQuantity(int availableQuantity) {
		this.availableQuantity = availableQuantity;
	}

	/**
	 * @return the purchaseQuantity
	 */
	public int getPurchaseQuantity() {
		return purchaseQuantity;
	}

	/**
	 * @param purchaseQuantity the purchaseQuantity to set
	 */
	public void setPurchaseQuantity(int purchaseQuantity) {
		this.purchaseQuantity = purchaseQuantity;
	}

	/**
	 * @return the productCostPrice
	 */
	public Double getProductCostPrice() {
		return productCostPrice;
	}

	/**
	 * @param productCostPrice the productCostPrice to set
	 */
	public void setProductCostPrice(Double productCostPrice) {
		this.productCostPrice = productCostPrice;
	}

	/**
	 * @return the purchaseAmount
	 */
	public Double getPurchaseAmount() {
		return purchaseAmount;
	}

	/**
	 * @param purchaseAmount the purchaseAmount to set
	 */
	public void setPurchaseAmount(Double purchaseAmount) {
		this.purchaseAmount = purchaseAmount;
	}

	/**
	 * @return the isdeleted
	 */
	public String getIsdeleted() {
		return isdeleted;
	}

	/**
	 * @param isdeleted the isdeleted to set
	 */
	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

	/**
	 * @return the lastModifiedBy
	 */
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	/**
	 * @param lastModifiedBy the lastModifiedBy to set
	 */
	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	/**
	 * @return the lastModifiedDate
	 */
	public Date getLastModifiedDate() {
		return lastModifiedDate;
	}

	/**
	 * @param lastModifiedDate the lastModifiedDate to set
	 */
	public void setLastModifiedDate(Date lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}

	/**
	 * @return the purchaseDetailsID
	 */
	public int getPurchaseDetailsID() {
		return purchaseDetailsID;
	}

	/**
	 * @param purchaseDetailsID the purchaseDetailsID to set
	 */
	public void setPurchaseDetailsID(int purchaseDetailsID) {
		this.purchaseDetailsID = purchaseDetailsID;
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
	 * @return the itemDescription
	 */
	public String getItemDescription() {
		return itemDescription;
	}

	/**
	 * @param itemDescription the itemDescription to set
	 */
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}

	/**
	 * @return the itemID
	 */
	public String getItemID() {
		return itemID;
	}

	/**
	 * @param itemID the itemID to set
	 */
	public void setItemID(String itemID) {
		this.itemID = itemID;
	}

	/**
	 * @return the receivingQuantity
	 */
	public int getReceivingQuantity() {
		return receivingQuantity;
	}

	/**
	 * @param receivingQuantity the receivingQuantity to set
	 */
	public void setReceivingQuantity(int receivingQuantity) {
		this.receivingQuantity = receivingQuantity;
	}

	/**
	 * @return the receivingQuantityDate
	 */
	public Date getReceivingQuantityDate() {
		return receivingQuantityDate;
	}

	/**
	 * @param receivingQuantityDate the receivingQuantityDate to set
	 */
	public void setReceivingQuantityDate(Date receivingQuantityDate) {
		this.receivingQuantityDate = receivingQuantityDate;
	}

	/**
	 * @return the receivingQty
	 */
	public Double getReceivingQty() {
		return receivingQty;
	}

	/**
	 * @param receivingQty the receivingQty to set
	 */
	public void setReceivingQty(Double receivingQty) {
		this.receivingQty = receivingQty;
	}

	/**
	 * @return the inventoryAvailableQty
	 */
	public int getInventoryAvailableQty() {
		return inventoryAvailableQty;
	}

	/**
	 * @param inventoryAvailableQty the inventoryAvailableQty to set
	 */
	public void setInventoryAvailableQty(int inventoryAvailableQty) {
		this.inventoryAvailableQty = inventoryAvailableQty;
	}

}