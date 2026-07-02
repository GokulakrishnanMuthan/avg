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
@Table(name="publisher")
public class Publisher  implements Serializable, Cloneable {

	public static String TYPE = Publisher.class.getName();
	
	@Id
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Id
	@Column(name = "Publisher_ID")
	private int publisherID ;
	
	@Column(name = "Publisher_Code")
	private String publisherCode ;
	
	@Column(name = "Publisher_Name")
	private String publisherName = "";
	
	@Column(name = "Publisher_Address_Line1")
	private String publisherAddressLine1 = "";
	
	@Column(name = "Publisher_Address_Line2")
	private String publisherAddressLine2 = "";
	
	@Column(name = "Publisher_Address_Line3")
	private String publisherAddressLine3 = "";
	
	@Column(name = "Publisher_City")
	private String publisherCity = "";
	
	@Column(name = "Publisher_State")
	private String publisherState = "";
	
	@Column(name = "Publisher_ZipCode")
	private String publisherZipCode = "";
	
	@Column(name = "Publisher_WebURL")
	private String publisherWebURL = "";
	
	@Column(name = "Publisher_Logo_path")
	private String publisherLogopath = "";
	
	@Column(name = "PublisherContact_Email")
	private String publisherContactEmail = "";
	
	@Column(name = "Publisher_Contact_Phone")
	private String publisherContactPhone = "";
	
	@Column(name = "ContactPerson")
	private String contactPerson = "";
	
	@Column(name = "IFSCCode")
	private String ifscCode = "";
	
	@Column(name = "AccountNumber")
	private String accountNumber = "";
	
	@Column(name = "BankName")
	private String bankName = "";
	
	@Column(name = "BeneficiaryName")
	private String beneficiaryName = "";
	
	@Column(name = "ChequesPayableTo")
	private String chequesPayableTo = "";
	
	@Column(name = "Is_deleted")
	private String isDeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate ;
	
	@Transient
	private String itemCode;
	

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
	 * @return the publisherID
	 */
	public int getPublisherID() {
		return publisherID;
	}

	/**
	 * @param publisherID the publisherID to set
	 */
	public void setPublisherID(int publisherID) {
		this.publisherID = publisherID;
	}

	/**
	 * @return the publisherCode
	 */
	public String getPublisherCode() {
		return publisherCode;
	}

	/**
	 * @param publisherCode the publisherCode to set
	 */
	public void setPublisherCode(String publisherCode) {
		this.publisherCode = publisherCode;
	}

	/**
	 * @return the publisherName
	 */
	public String getPublisherName() {
		return publisherName;
	}

	/**
	 * @param publisherName the publisherName to set
	 */
	public void setPublisherName(String publisherName) {
		this.publisherName = publisherName;
	}

	/**
	 * @return the publisherAddressLine1
	 */
	public String getPublisherAddressLine1() {
		return publisherAddressLine1;
	}

	/**
	 * @param publisherAddressLine1 the publisherAddressLine1 to set
	 */
	public void setPublisherAddressLine1(String publisherAddressLine1) {
		this.publisherAddressLine1 = publisherAddressLine1;
	}

	/**
	 * @return the publisherAddressLine2
	 */
	public String getPublisherAddressLine2() {
		return publisherAddressLine2;
	}

	/**
	 * @param publisherAddressLine2 the publisherAddressLine2 to set
	 */
	public void setPublisherAddressLine2(String publisherAddressLine2) {
		this.publisherAddressLine2 = publisherAddressLine2;
	}

	/**
	 * @return the publisherAddressLine3
	 */
	public String getPublisherAddressLine3() {
		return publisherAddressLine3;
	}

	/**
	 * @param publisherAddressLine3 the publisherAddressLine3 to set
	 */
	public void setPublisherAddressLine3(String publisherAddressLine3) {
		this.publisherAddressLine3 = publisherAddressLine3;
	}

	/**
	 * @return the publisherCity
	 */
	public String getPublisherCity() {
		return publisherCity;
	}

	/**
	 * @param publisherCity the publisherCity to set
	 */
	public void setPublisherCity(String publisherCity) {
		this.publisherCity = publisherCity;
	}

	/**
	 * @return the publisherState
	 */
	public String getPublisherState() {
		return publisherState;
	}

	/**
	 * @param publisherState the publisherState to set
	 */
	public void setPublisherState(String publisherState) {
		this.publisherState = publisherState;
	}

	/**
	 * @return the publisherZipCode
	 */
	public String getPublisherZipCode() {
		return publisherZipCode;
	}

	/**
	 * @param publisherZipCode the publisherZipCode to set
	 */
	public void setPublisherZipCode(String publisherZipCode) {
		this.publisherZipCode = publisherZipCode;
	}

	/**
	 * @return the publisherWebURL
	 */
	public String getPublisherWebURL() {
		return publisherWebURL;
	}

	/**
	 * @param publisherWebURL the publisherWebURL to set
	 */
	public void setPublisherWebURL(String publisherWebURL) {
		this.publisherWebURL = publisherWebURL;
	}

	/**
	 * @return the publisherLogopath
	 */
	public String getPublisherLogopath() {
		return publisherLogopath;
	}

	/**
	 * @param publisherLogopath the publisherLogopath to set
	 */
	public void setPublisherLogopath(String publisherLogopath) {
		this.publisherLogopath = publisherLogopath;
	}

	/**
	 * @return the publisherContactEmail
	 */
	public String getPublisherContactEmail() {
		return publisherContactEmail;
	}

	/**
	 * @param publisherContactEmail the publisherContactEmail to set
	 */
	public void setPublisherContactEmail(String publisherContactEmail) {
		this.publisherContactEmail = publisherContactEmail;
	}

	/**
	 * @return the publisherContactPhone
	 */
	public String getPublisherContactPhone() {
		return publisherContactPhone;
	}

	/**
	 * @param publisherContactPhone the publisherContactPhone to set
	 */
	public void setPublisherContactPhone(String publisherContactPhone) {
		this.publisherContactPhone = publisherContactPhone;
	}

	/**
	 * @return the contactPerson
	 */
	public String getContactPerson() {
		return contactPerson;
	}

	/**
	 * @param contactPerson the contactPerson to set
	 */
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	/**
	 * @return the ifscCode
	 */
	public String getIfscCode() {
		return ifscCode;
	}

	/**
	 * @param ifscCode the ifscCode to set
	 */
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	/**
	 * @return the accountNumber
	 */
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * @param accountNumber the accountNumber to set
	 */
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	/**
	 * @return the bankName
	 */
	public String getBankName() {
		return bankName;
	}

	/**
	 * @param bankName the bankName to set
	 */
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	/**
	 * @return the beneficiaryName
	 */
	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	/**
	 * @param beneficiaryName the beneficiaryName to set
	 */
	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	/**
	 * @return the chequesPayableTo
	 */
	public String getChequesPayableTo() {
		return chequesPayableTo;
	}

	/**
	 * @param chequesPayableTo the chequesPayableTo to set
	 */
	public void setChequesPayableTo(String chequesPayableTo) {
		this.chequesPayableTo = chequesPayableTo;
	}

	/**
	 * @return the isDeleted
	 */
	public String getIsDeleted() {
		return isDeleted;
	}

	/**
	 * @param isDeleted the isDeleted to set
	 */
	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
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
	
}