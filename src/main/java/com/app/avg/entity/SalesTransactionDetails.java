package com.app.avg.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@SuppressWarnings("serial")
@Entity
@Table(name="Sales_Transaction_Details")
public class SalesTransactionDetails  implements Serializable, Cloneable {

	public static String TYPE = SalesTransactionDetails.class.getName();
	
	@Id
	@Column(name = "TransactionDetailsId")
	private int transactionDetailsId = 0;
	
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Column(name = "Transaction_ID")
	private int transactionID = 0;
	
	@Column(name = "Item_ID")
	private String itemID = "";
	
	@Column(name = "Invoice_Number")
	private String invoiceNumber = "";
	
	@Column(name = "Transaction_Date")
	private Date transactionDate ;
	
	@Column(name = "Transaction_Reference_Number")
	private String transactionReferenceNumber = "";
	
	@Column(name = "Item_Code")
	private String itemCode = "";
	
	@Column(name = "Item_ISBNCode")
	private String itemISBNCode = "";
	
	@Column(name = "Transaction_Quantity")
	private int transactionQuantity = 0;
	
	@Column(name = "Transaction_Rate")
	private Double transactionRate ;
	
	@Id
	@Column(name = "Transcation_Value")
	private Double transcationValue;
	
	@Column(name = "Transaction_Discount_Percentage")
	private Double transactionDiscountPercentage ;
	
	@Column(name = "Transaction_Discount_Amount")
	private Double transactionDiscountAmount ;
	
	@Column(name = "Transaction_Amount")
	private Double transactionAmount ;
	
	@Column(name = "Is_deleted")
	private String isdeleted = "N";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate ;
	
	@Transient
	private String itemDescription;
	
	@Transient
	private String availableQty;
	
	@Transient
	private int inventoryItemID;
	
	@Transient
	private String maxDiscount;
	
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
	 * @return the transactionID
	 */
	public int getTransactionID() {
		return transactionID;
	}

	/**
	 * @param transactionID the transactionID to set
	 */
	public void setTransactionID(int transactionID) {
		this.transactionID = transactionID;
	}

	/**
	 * @return the transactionDate
	 */
	public Date getTransactionDate() {
		return transactionDate;
	}

	/**
	 * @param transactionDate the transactionDate to set
	 */
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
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
	 * @return the transactionQuantity
	 */
	public int getTransactionQuantity() {
		return transactionQuantity;
	}

	/**
	 * @param transactionQuantity the transactionQuantity to set
	 */
	public void setTransactionQuantity(int transactionQuantity) {
		this.transactionQuantity = transactionQuantity;
	}

	/**
	 * @return the transactionRate
	 */
	public Double getTransactionRate() {
		return transactionRate;
	}

	/**
	 * @param transactionRate the transactionRate to set
	 */
	public void setTransactionRate(Double transactionRate) {
		this.transactionRate = transactionRate;
	}

	/**
	 * @return the transcationValue
	 */
	public Double getTranscationValue() {
		return transcationValue;
	}

	/**
	 * @param transcationValue the transcationValue to set
	 */
	public void setTranscationValue(Double transcationValue) {
		this.transcationValue = transcationValue;
	}

	/**
	 * @return the transactionDiscountPercentage
	 */
	public Double getTransactionDiscountPercentage() {
		return transactionDiscountPercentage;
	}

	/**
	 * @param transactionDiscountPercentage the transactionDiscountPercentage to set
	 */
	public void setTransactionDiscountPercentage(Double transactionDiscountPercentage) {
		this.transactionDiscountPercentage = transactionDiscountPercentage;
	}

	/**
	 * @return the transactionDiscountAmount
	 */
	public Double getTransactionDiscountAmount() {
		return transactionDiscountAmount;
	}

	/**
	 * @param transactionDiscountAmount the transactionDiscountAmount to set
	 */
	public void setTransactionDiscountAmount(Double transactionDiscountAmount) {
		this.transactionDiscountAmount = transactionDiscountAmount;
	}

	/**
	 * @return the transactionAmount
	 */
	public Double getTransactionAmount() {
		return transactionAmount;
	}

	/**
	 * @param transactionAmount the transactionAmount to set
	 */
	public void setTransactionAmount(Double transactionAmount) {
		this.transactionAmount = transactionAmount;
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
	 * @return the transactionDetailsId
	 */
	public int getTransactionDetailsId() {
		return transactionDetailsId;
	}

	/**
	 * @param transactionDetailsId the transactionDetailsId to set
	 */
	public void setTransactionDetailsId(int transactionDetailsId) {
		this.transactionDetailsId = transactionDetailsId;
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
	 * @return the availableQty
	 */
	public String getAvailableQty() {
		return availableQty;
	}

	/**
	 * @param availableQty the availableQty to set
	 */
	public void setAvailableQty(String availableQty) {
		this.availableQty = availableQty;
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
	 * @return the type
	 */
	public static String getType() {
		return TYPE;
	}

	/**
	 * @param type the type to set
	 */
	public static void setType(String type) {
		TYPE = type;
	}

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
	 * @return the inventoryItemID
	 */
	public int getInventoryItemID() {
		return inventoryItemID;
	}

	/**
	 * @param inventoryItemID the inventoryItemID to set
	 */
	public void setInventoryItemID(int inventoryItemID) {
		this.inventoryItemID = inventoryItemID;
	}

	/**
	 * @return the maxDiscount
	 */
	public String getMaxDiscount() {
		return maxDiscount;
	}

	/**
	 * @param maxDiscount the maxDiscount to set
	 */
	public void setMaxDiscount(String maxDiscount) {
		this.maxDiscount = maxDiscount;
	}

}