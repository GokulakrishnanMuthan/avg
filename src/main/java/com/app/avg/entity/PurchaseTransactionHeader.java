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
@Table(name="purchase_transaction_header")
public class PurchaseTransactionHeader  implements Serializable, Cloneable {

	public static String TYPE = PurchaseTransactionHeader.class.getName();
	
	@Id
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Id
	@Column(name = "Purchase_ID")
	private int purchaseID = 0;
	
	@Column(name = "PublisherID")
	private String publisherID;
	
	@Column(name = "Transaction_Date")
	private Date transactionDate;
	
	@Column(name = "Invoice_Number")
	private String invoiceNumber;
	
	@Column(name = "Transaction_Reference_Number")
	private String  transactionReferenceNumber = "";
	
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
	
	@Column(name = "PurchaseDate")
	private Date purchaseDate = null;
	
	@Column(name = "Transaction_Net_Amount")
	private Double purchaseAmount ;
	
	@Column(name = "Transaction_Payment_Mode")
	private String transactionPaymentMode = "";
	
	@Column(name = "Transaction_Card_Holder_Name")
	private String transactionCardHolderName = "";
	
	@Column(name = "Transaction_Card_Type")
	private String transactionCardType = "";
	
	@Column(name = "Transaction_Card_Last_digits")
	private String transactionCardLastdigits = "";
	
	@Column(name = "Transaction_Bank")
	private String transactionBank = "";
	
	@Column(name = "Transaction_Card_Expiry")
	private String transactionCardExpiry = "";
	
	@Column(name = "Transaction_Bank_Reference_Number")
	private String chequeDDNumber = "";
	
	@Column(name = "Transaction_Bank_Reference_Date")
	private Date chequeDate;

	@Column(name = "PurchaseBillingStatus")
	private String purchaseBillingStatus = "";
	
	@Column(name = "ReasonForNotApproved")
	private String reasonForNotApproved = "";
	
	@Column(name = "PurchasePersonMail")
	private String purchasePersonMail = "";
	
	@Column(name = "Is_deleted")
	private String isdeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate = null;
	
	@Transient
	private String purchaseDateStr = "";
	
	@Transient
	private String chequeDateStr = "";
	
	@Transient
	private String companyName = "";
	
	@Transient
	private String trustName = "";
	
	@Transient
	private String deptName = "";
	
	@Transient
	private String comapnyAddressLine1 = "";
	
	@Transient
	private String companyCity = "";
	
	@Transient
	private String companyState = "";
	
	@Transient
	private String companyPincode = "";
	
	@Transient
	private String companyMobileNumber = "";
	
	@Transient
	private String companyPhoneNumber = "";
	
	@Transient
	private String companyEmail = "";
	
	@Transient
	private String itemDescription = "";
	
	@Transient
	private Double productCostPrice ;
	
	@Transient
	private int availableQuantity = 0;
	
	@Transient
	private int purchaseQuantity = 0;
	
	@Transient
	private Double purchaseNetAmount ;
	
	@Transient
	private Double netAmount ;
	
	@Transient
	private String rupees;
	
	@Transient
	private int sno = 0;
	
	
	/**
	 * @return the sno
	 */
	public int getSno() {
		return sno;
	}

	/**
	 * @param sno the sno to set
	 */
	public void setSno(int sno) {
		this.sno = sno;
	}

	/**
	 * @return the companyName
	 */
	public String getCompanyName() {
		return companyName;
	}

	/**
	 * @param companyName the companyName to set
	 */
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	/**
	 * @return the trustName
	 */
	public String getTrustName() {
		return trustName;
	}

	/**
	 * @param trustName the trustName to set
	 */
	public void setTrustName(String trustName) {
		this.trustName = trustName;
	}

	/**
	 * @return the deptName
	 */
	public String getDeptName() {
		return deptName;
	}

	/**
	 * @param deptName the deptName to set
	 */
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	/**
	 * @return the comapnyAddressLine1
	 */
	public String getComapnyAddressLine1() {
		return comapnyAddressLine1;
	}

	/**
	 * @param comapnyAddressLine1 the comapnyAddressLine1 to set
	 */
	public void setComapnyAddressLine1(String comapnyAddressLine1) {
		this.comapnyAddressLine1 = comapnyAddressLine1;
	}

	/**
	 * @return the companyMobileNumber
	 */
	public String getCompanyMobileNumber() {
		return companyMobileNumber;
	}

	/**
	 * @param companyMobileNumber the companyMobileNumber to set
	 */
	public void setCompanyMobileNumber(String companyMobileNumber) {
		this.companyMobileNumber = companyMobileNumber;
	}

	/**
	 * @return the companyPhoneNumber
	 */
	public String getCompanyPhoneNumber() {
		return companyPhoneNumber;
	}

	/**
	 * @param companyPhoneNumber the companyPhoneNumber to set
	 */
	public void setCompanyPhoneNumber(String companyPhoneNumber) {
		this.companyPhoneNumber = companyPhoneNumber;
	}

	/**
	 * @return the companyEmail
	 */
	public String getCompanyEmail() {
		return companyEmail;
	}

	/**
	 * @param companyEmail the companyEmail to set
	 */
	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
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
	 * @return the purchaseNetAmount
	 */
	public Double getPurchaseNetAmount() {
		return purchaseNetAmount;
	}

	/**
	 * @param purchaseNetAmount the purchaseNetAmount to set
	 */
	public void setPurchaseNetAmount(Double purchaseNetAmount) {
		this.purchaseNetAmount = purchaseNetAmount;
	}

	/**
	 * @return the rupees
	 */
	public String getRupees() {
		return rupees;
	}

	/**
	 * @param rupees the rupees to set
	 */
	public void setRupees(String rupees) {
		this.rupees = rupees;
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
	 * @return the transactionPaymentMode
	 */
	public String getTransactionPaymentMode() {
		return transactionPaymentMode;
	}

	/**
	 * @param transactionPaymentMode the transactionPaymentMode to set
	 */
	public void setTransactionPaymentMode(String transactionPaymentMode) {
		this.transactionPaymentMode = transactionPaymentMode;
	}

	/**
	 * @return the transactionCardHolderName
	 */
	public String getTransactionCardHolderName() {
		return transactionCardHolderName;
	}

	/**
	 * @param transactionCardHolderName the transactionCardHolderName to set
	 */
	public void setTransactionCardHolderName(String transactionCardHolderName) {
		this.transactionCardHolderName = transactionCardHolderName;
	}

	/**
	 * @return the transactionCardType
	 */
	public String getTransactionCardType() {
		return transactionCardType;
	}

	/**
	 * @param transactionCardType the transactionCardType to set
	 */
	public void setTransactionCardType(String transactionCardType) {
		this.transactionCardType = transactionCardType;
	}

	/**
	 * @return the transactionCardLastdigits
	 */
	public String getTransactionCardLastdigits() {
		return transactionCardLastdigits;
	}

	/**
	 * @param transactionCardLastdigits the transactionCardLastdigits to set
	 */
	public void setTransactionCardLastdigits(String transactionCardLastdigits) {
		this.transactionCardLastdigits = transactionCardLastdigits;
	}

	/**
	 * @return the transactionBank
	 */
	public String getTransactionBank() {
		return transactionBank;
	}

	/**
	 * @param transactionBank the transactionBank to set
	 */
	public void setTransactionBank(String transactionBank) {
		this.transactionBank = transactionBank;
	}

	/**
	 * @return the chequeDDNumber
	 */
	public String getChequeDDNumber() {
		return chequeDDNumber;
	}

	/**
	 * @param chequeDDNumber the chequeDDNumber to set
	 */
	public void setChequeDDNumber(String chequeDDNumber) {
		this.chequeDDNumber = chequeDDNumber;
	}

	/**
	 * @return the chequeDate
	 */
	public Date getChequeDate() {
		return chequeDate;
	}

	/**
	 * @param chequeDate the chequeDate to set
	 */
	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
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
	 * @return the purchaseDate
	 */
	public Date getPurchaseDate() {
		return purchaseDate;
	}

	/**
	 * @param purchaseDate the purchaseDate to set
	 */
	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	/**
	 * @return the purchaseDateStr
	 */
	public String getPurchaseDateStr() {
		return purchaseDateStr;
	}

	/**
	 * @param purchaseDateStr the purchaseDateStr to set
	 */
	public void setPurchaseDateStr(String purchaseDateStr) {
		this.purchaseDateStr = purchaseDateStr;
	}

	/**
	 * @return the transactionCardExpiry
	 */
	public String getTransactionCardExpiry() {
		return transactionCardExpiry;
	}

	/**
	 * @param transactionCardExpiry the transactionCardExpiry to set
	 */
	public void setTransactionCardExpiry(String transactionCardExpiry) {
		this.transactionCardExpiry = transactionCardExpiry;
	}

	/**
	 * @return the chequeDateStr
	 */
	public String getChequeDateStr() {
		return chequeDateStr;
	}

	/**
	 * @param chequeDateStr the chequeDateStr to set
	 */
	public void setChequeDateStr(String chequeDateStr) {
		this.chequeDateStr = chequeDateStr;
	}

	/**
	 * @return the purchaseBillingStatus
	 */
	public String getPurchaseBillingStatus() {
		return purchaseBillingStatus;
	}

	/**
	 * @param purchaseBillingStatus the purchaseBillingStatus to set
	 */
	public void setPurchaseBillingStatus(String purchaseBillingStatus) {
		this.purchaseBillingStatus = purchaseBillingStatus;
	}

	/**
	 * @return the publisherID
	 */
	public String getPublisherID() {
		return publisherID;
	}

	/**
	 * @param publisherID the publisherID to set
	 */
	public void setPublisherID(String publisherID) {
		this.publisherID = publisherID;
	}

	/**
	 * @return the reasonForNotApproved
	 */
	public String getReasonForNotApproved() {
		return reasonForNotApproved;
	}

	/**
	 * @param reasonForNotApproved the reasonForNotApproved to set
	 */
	public void setReasonForNotApproved(String reasonForNotApproved) {
		this.reasonForNotApproved = reasonForNotApproved;
	}

	/**
	 * @return the purchasePersonMail
	 */
	public String getPurchasePersonMail() {
		return purchasePersonMail;
	}

	/**
	 * @param purchasePersonMail the purchasePersonMail to set
	 */
	public void setPurchasePersonMail(String purchasePersonMail) {
		this.purchasePersonMail = purchasePersonMail;
	}

	public static String getTYPE() {
		return TYPE;
	}

	public static void setTYPE(String tYPE) {
		TYPE = tYPE;
	}

	public String getCompanyCity() {
		return companyCity;
	}

	public void setCompanyCity(String companyCity) {
		this.companyCity = companyCity;
	}

	public String getCompanyState() {
		return companyState;
	}

	public void setCompanyState(String companyState) {
		this.companyState = companyState;
	}

	public String getCompanyPincode() {
		return companyPincode;
	}

	public void setCompanyPincode(String companyPincode) {
		this.companyPincode = companyPincode;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}
	
	
	
}