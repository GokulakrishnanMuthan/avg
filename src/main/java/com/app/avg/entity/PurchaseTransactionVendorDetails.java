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
@Table(name="purchasetransaction_vendordetails")
public class PurchaseTransactionVendorDetails  implements Serializable, Cloneable {

	public static String TYPE = PurchaseTransactionVendorDetails.class.getName();
	
	@Id
	@Column(name = "VendorId")
	private int vendorId = 0;
	
	@Column(name = "Vendor_Name")
	private String  vendorName = "";
	
	@Column(name = "Vendor_Address")
	private String  vendorAddress = "";
	
	@Column(name = "Vendor_City")
	private String  vendorCity = "";
	
	@Column(name = "Vendor_State")
	private String vendorState  = "";
	
	@Column(name = "Vendor_Country")
	private String vendorCountry = "";
	
	@Column(name = "Vendor_ZipCode")
	private String vendorZipCode = "";
	
	@Column(name = "Vendor_EMail")
	private String vendorEMail = "";
	
	@Column(name = "Vendor_Phone")
	private String vendorPhone = "";
	
	@Column(name = "LastPurchaseDate")
	private Date lastPurchaseDate;
	
	@Column(name = "Is_deleted")
	private String isdeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate = null;
	
	@Transient
	private String lastPurchaseDateStr="";

	/**
	 * @return the vendorId
	 */
	public int getVendorId() {
		return vendorId;
	}

	/**
	 * @param vendorId the vendorId to set
	 */
	public void setVendorId(int vendorId) {
		this.vendorId = vendorId;
	}

	/**
	 * @return the vendorName
	 */
	public String getVendorName() {
		return vendorName;
	}

	/**
	 * @param vendorName the vendorName to set
	 */
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	/**
	 * @return the vendorAddress
	 */
	public String getVendorAddress() {
		return vendorAddress;
	}

	/**
	 * @param vendorAddress the vendorAddress to set
	 */
	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}

	/**
	 * @return the vendorCity
	 */
	public String getVendorCity() {
		return vendorCity;
	}

	/**
	 * @param vendorCity the vendorCity to set
	 */
	public void setVendorCity(String vendorCity) {
		this.vendorCity = vendorCity;
	}

	/**
	 * @return the vendorState
	 */
	public String getVendorState() {
		return vendorState;
	}

	/**
	 * @param vendorState the vendorState to set
	 */
	public void setVendorState(String vendorState) {
		this.vendorState = vendorState;
	}

	/**
	 * @return the vendorCountry
	 */
	public String getVendorCountry() {
		return vendorCountry;
	}

	/**
	 * @param vendorCountry the vendorCountry to set
	 */
	public void setVendorCountry(String vendorCountry) {
		this.vendorCountry = vendorCountry;
	}

	/**
	 * @return the vendorZipCode
	 */
	public String getVendorZipCode() {
		return vendorZipCode;
	}

	/**
	 * @param vendorZipCode the vendorZipCode to set
	 */
	public void setVendorZipCode(String vendorZipCode) {
		this.vendorZipCode = vendorZipCode;
	}

	/**
	 * @return the vendorEMail
	 */
	public String getVendorEMail() {
		return vendorEMail;
	}

	/**
	 * @param vendorEMail the vendorEMail to set
	 */
	public void setVendorEMail(String vendorEMail) {
		this.vendorEMail = vendorEMail;
	}

	/**
	 * @return the vendorPhone
	 */
	public String getVendorPhone() {
		return vendorPhone;
	}

	/**
	 * @param vendorPhone the vendorPhone to set
	 */
	public void setVendorPhone(String vendorPhone) {
		this.vendorPhone = vendorPhone;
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
	 * @return the lastPurchaseDate
	 */
	public Date getLastPurchaseDate() {
		return lastPurchaseDate;
	}

	/**
	 * @param lastPurchaseDate the lastPurchaseDate to set
	 */
	public void setLastPurchaseDate(Date lastPurchaseDate) {
		this.lastPurchaseDate = lastPurchaseDate;
	}

	/**
	 * @return the lastPurchaseDateStr
	 */
	public String getLastPurchaseDateStr() {
		return lastPurchaseDateStr;
	}

	/**
	 * @param lastPurchaseDateStr the lastPurchaseDateStr to set
	 */
	public void setLastPurchaseDateStr(String lastPurchaseDateStr) {
		this.lastPurchaseDateStr = lastPurchaseDateStr;
	}
}