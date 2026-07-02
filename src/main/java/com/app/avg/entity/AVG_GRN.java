package com.app.avg.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@SuppressWarnings("serial")
@Entity
@Table(name="avg_grn")
public class AVG_GRN  implements Serializable, Cloneable {

	public static String TYPE = AVG_GRN.class.getName();
	
	@Id
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Id
	@Column(name = "GRN_Id")
	private int grnId = 0;

	@Column(name = "Purchase_Id")
	private int purchaseId = 0;
	
	@Column(name = "InvoiceNumber")
	private String invoiceNumber = "";
	
	@Column(name = "Item_ID")
	private String itemId = "";
	
	@Column(name = "Received_Qty")
	private Double receivedQty;
	
	@Column(name = "GRN_Date")
	private Date grnDate = null;
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate ;
	
	@Transient
	private String grnDateString;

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
	 * @return the grnId
	 */
	public int getGrnId() {
		return grnId;
	}

	/**
	 * @param grnId the grnId to set
	 */
	public void setGrnId(int grnId) {
		this.grnId = grnId;
	}

	/**
	 * @return the purchaseId
	 */
	public int getPurchaseId() {
		return purchaseId;
	}

	/**
	 * @param purchaseId the purchaseId to set
	 */
	public void setPurchaseId(int purchaseId) {
		this.purchaseId = purchaseId;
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
	 * @return the itemId
	 */
	public String getItemId() {
		return itemId;
	}

	/**
	 * @param itemId the itemId to set
	 */
	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	/**
	 * @return the grnDateString
	 */
	public String getGrnDateString() {
		return grnDateString;
	}

	/**
	 * @param grnDateString the grnDateString to set
	 */
	public void setGrnDateString(String grnDateString) {
		this.grnDateString = grnDateString;
	}

	/**
	 * @return the receivedQty
	 */
	public Double getReceivedQty() {
		return receivedQty;
	}

	/**
	 * @param receivedQty the receivedQty to set
	 */
	public void setReceivedQty(Double receivedQty) {
		this.receivedQty = receivedQty;
	}

	/**
	 * @return the grnDate
	 */
	public Date getGrnDate() {
		return grnDate;
	}

	/**
	 * @param grnDate the grnDate to set
	 */
	public void setGrnDate(Date grnDate) {
		this.grnDate = grnDate;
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

}