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
@Table(name="Sales_Transaction_Header")
public class SalesTransactionHeader  implements Serializable, Cloneable {

	public static String TYPE = SalesTransactionHeader.class.getName();
	
	@Id
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Id
	@Column(name = "Transaction_ID")
	private int transactionId = 0;
	
	@Column(name = "Transaction_Date")
	private Date transactionDate;
	
	@Column(name = "Invoice_Number")
	private String invoiceNumber = "";
	
	@Column(name = "OrderNumber")
	private String orderNumber;
	
	@Column(name = "Transaction_Reference_Number")
	private String  transactionReferenceNumber = "";
	
	@Column(name = "Customer_Name")
	private String  customerName = "";
	
	@Column(name = "Customer_Address")
	private String  customerAddress = "";
	
	@Column(name = "Customer_City")
	private String  customerCity = "";
	
	@Column(name = "Customer_State")
	private String customerState  = "";
	
	@Column(name = "Customer_Country")
	private String customerCountry = "";
	
	@Column(name = "Customer_ZipCode")
	private String customerZipCode = "";
	
	@Column(name = "Customer_EMail")
	private String customerEMail = "";
	
	@Column(name = "Customer_Phone")
	private String customerPhone = "";
	
	@Column(name = "ShippTo_Name")
	private String shippToName = "";
	
	@Column(name = "ShippTo_Address")
	private String shippToAddress = "";
	
	@Column(name = "ShippTo_Phone")
	private String shippToPhone = "";
	
	@Column(name = "ShippTo_City")
	private String shippToCity = "";
	
	@Column(name = "ShippTo_State")
	private String shippToState = "";

	@Column(name = "ShippTo_Country")
	private String shippToCountry = "";
	
	@Column(name = "ShippTo_ZipCode")
	private String shippToZipCode = "";
	
	@Column(name = "Transaction_Gross_Value")
	private Double transactionGrossValue ;
	
	@Column(name = "Transcation_Discount")
	private Double transcationDiscount ;
	
	@Column(name = "Transaction_Total_Discount")
	private Double transactionTotalDiscount ;
	
	@Column(name = "Transaction_Delivery_Mode")
	private String transactionDeliveryMode = "";
	
	@Column(name = "Transaction_Delivery_Charges")
	private Double transactionDeliveryCharges ;
	
	@Column(name = "Transaction_Tax")
	private Double transactionTax ;
	
	@Column(name = "Transaction_Net_Amount")
	private Double transactionNetAmount ;
	
	@Column(name = "Transaction_Payment_Mode")
	private String transactionPaymentMode = "";
	
	@Column(name = "Transaction_Payment_Reference_Number")
	private String transactionPaymentReferenceNumber = "";
	
	@Column(name = "Transaction_Card_Holder_Name")
	private String transactionCardHolderName = "";
	
	@Column(name = "Transaction_Card_Type")
	private String transactionCardType = "";
	
	@Column(name = "Transaction_Card_Last_digits")
	private String transactionCardLastdigits = "";
	
	@Column(name = "Transaction_Card_Expiry")
	private String transactionCardExpiry = "";
	
	@Column(name = "Transaction_Bank")
	private String transactionBank = "";
	
	@Column(name = "Transaction_Bank_Reference_Number")
	private String chequeDDNumber = "";
	
	@Column(name = "Transaction_Bank_Reference_Date")
	private Date chequeDate;
	
	@Column(name = "Receipt_Number")
	private String receiptNumber = "";
	
	@Column(name = "Receipt_Date")
	private Date receiptDate;
	
	@Column(name = "SalesInvoice_BillingStatus")
	private String salesInvoiceBillingStatus = "";
	
	@Column(name = "Is_deleted")
	private String isdeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate = null;
	
	@Transient
	private String chequeDateStr = "";
	
	@Transient
	private String transactionDateStr = "";
	
	@Transient
	private String companyName = "";
	
	
	
	@Transient
	private String comapnyAddressLine1 = "";
	
	@Transient
	private String companyCity = "";
	
	@Transient
	private String companyState = "";
	
	@Transient
	private String companyPincode = "";
	
	@Transient
	private String companyEmail = "";
	
	@Transient
	private String companyMobileNumber = "";
	
	@Transient
	private String companyPhoneNumber = "";
	
	@Transient
	private String companyFaxNumber = "";
	
	@Transient
	private int transactionNetAmount1 = 0;
	
	@Transient
	private String itemISBNCode = "";
	
	@Transient
	private int transactionQuantity = 0;
	
	@Transient
	private String itemDescription;
	
	@Transient
	private Double transactionRate;
	
	@Transient
	private Double transcationValue ;
	
	@Transient
	private String rupees;
	
	@Transient
	private String trustName = "";
	
	@Transient
	private String deptName = "";
	
	@Transient
	private int sno = 0;
	
	@Transient
	private String receiptDateStr = "";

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
	 * @return the transactionId
	 */
	public int getTransactionId() {
		return transactionId;
	}

	/**
	 * @param transactionId the transactionId to set
	 */
	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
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
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @param orderNumber the orderNumber to set
	 */
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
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
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param customerName the customerName to set
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	/**
	 * @return the customerAddress
	 */
	public String getCustomerAddress() {
		return customerAddress;
	}

	/**
	 * @param customerAddress the customerAddress to set
	 */
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	/**
	 * @return the customerCity
	 */
	public String getCustomerCity() {
		return customerCity;
	}

	/**
	 * @param customerCity the customerCity to set
	 */
	public void setCustomerCity(String customerCity) {
		this.customerCity = customerCity;
	}

	/**
	 * @return the customerState
	 */
	public String getCustomerState() {
		return customerState;
	}

	/**
	 * @param customerState the customerState to set
	 */
	public void setCustomerState(String customerState) {
		this.customerState = customerState;
	}

	/**
	 * @return the customerCountry
	 */
	public String getCustomerCountry() {
		return customerCountry;
	}

	/**
	 * @param customerCountry the customerCountry to set
	 */
	public void setCustomerCountry(String customerCountry) {
		this.customerCountry = customerCountry;
	}

	/**
	 * @return the customerZipCode
	 */
	public String getCustomerZipCode() {
		return customerZipCode;
	}

	/**
	 * @param customerZipCode the customerZipCode to set
	 */
	public void setCustomerZipCode(String customerZipCode) {
		this.customerZipCode = customerZipCode;
	}

	/**
	 * @return the customerEMail
	 */
	public String getCustomerEMail() {
		return customerEMail;
	}

	/**
	 * @param customerEMail the customerEMail to set
	 */
	public void setCustomerEMail(String customerEMail) {
		this.customerEMail = customerEMail;
	}

	/**
	 * @return the customerPhone
	 */
	public String getCustomerPhone() {
		return customerPhone;
	}

	/**
	 * @param customerPhone the customerPhone to set
	 */
	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	/**
	 * @return the shippToName
	 */
	public String getShippToName() {
		return shippToName;
	}

	/**
	 * @param shippToName the shippToName to set
	 */
	public void setShippToName(String shippToName) {
		this.shippToName = shippToName;
	}

	/**
	 * @return the shippToAddress
	 */
	public String getShippToAddress() {
		return shippToAddress;
	}

	/**
	 * @param shippToAddress the shippToAddress to set
	 */
	public void setShippToAddress(String shippToAddress) {
		this.shippToAddress = shippToAddress;
	}

	/**
	 * @return the shippToPhone
	 */
	public String getShippToPhone() {
		return shippToPhone;
	}

	/**
	 * @param shippToPhone the shippToPhone to set
	 */
	public void setShippToPhone(String shippToPhone) {
		this.shippToPhone = shippToPhone;
	}

	/**
	 * @return the shippToCity
	 */
	public String getShippToCity() {
		return shippToCity;
	}

	/**
	 * @param shippToCity the shippToCity to set
	 */
	public void setShippToCity(String shippToCity) {
		this.shippToCity = shippToCity;
	}

	/**
	 * @return the shippToState
	 */
	public String getShippToState() {
		return shippToState;
	}

	/**
	 * @param shippToState the shippToState to set
	 */
	public void setShippToState(String shippToState) {
		this.shippToState = shippToState;
	}

	/**
	 * @return the shippToZipCode
	 */
	public String getShippToZipCode() {
		return shippToZipCode;
	}

	/**
	 * @param shippToZipCode the shippToZipCode to set
	 */
	public void setShippToZipCode(String shippToZipCode) {
		this.shippToZipCode = shippToZipCode;
	}

	/**
	 * @return the transactionGrossValue
	 */
	public Double getTransactionGrossValue() {
		return transactionGrossValue;
	}

	/**
	 * @param transactionGrossValue the transactionGrossValue to set
	 */
	public void setTransactionGrossValue(Double transactionGrossValue) {
		this.transactionGrossValue = transactionGrossValue;
	}

	/**
	 * @return the transcationDiscount
	 */
	public Double getTranscationDiscount() {
		return transcationDiscount;
	}

	/**
	 * @param transcationDiscount the transcationDiscount to set
	 */
	public void setTranscationDiscount(Double transcationDiscount) {
		this.transcationDiscount = transcationDiscount;
	}

	/**
	 * @return the transactionTotalDiscount
	 */
	public Double getTransactionTotalDiscount() {
		return transactionTotalDiscount;
	}

	/**
	 * @param transactionTotalDiscount the transactionTotalDiscount to set
	 */
	public void setTransactionTotalDiscount(Double transactionTotalDiscount) {
		this.transactionTotalDiscount = transactionTotalDiscount;
	}

	/**
	 * @return the transactionDeliveryMode
	 */
	public String getTransactionDeliveryMode() {
		return transactionDeliveryMode;
	}

	/**
	 * @param transactionDeliveryMode the transactionDeliveryMode to set
	 */
	public void setTransactionDeliveryMode(String transactionDeliveryMode) {
		this.transactionDeliveryMode = transactionDeliveryMode;
	}

	/**
	 * @return the transactionDeliveryCharges
	 */
	public Double getTransactionDeliveryCharges() {
		return transactionDeliveryCharges;
	}

	/**
	 * @param transactionDeliveryCharges the transactionDeliveryCharges to set
	 */
	public void setTransactionDeliveryCharges(Double transactionDeliveryCharges) {
		this.transactionDeliveryCharges = transactionDeliveryCharges;
	}

	/**
	 * @return the transactionTax
	 */
	public Double getTransactionTax() {
		return transactionTax;
	}

	/**
	 * @param transactionTax the transactionTax to set
	 */
	public void setTransactionTax(Double transactionTax) {
		this.transactionTax = transactionTax;
	}

	/**
	 * @return the transactionNetAmount
	 */
	public Double getTransactionNetAmount() {
		return transactionNetAmount;
	}

	/**
	 * @param transactionNetAmount the transactionNetAmount to set
	 */
	public void setTransactionNetAmount(Double transactionNetAmount) {
		this.transactionNetAmount = transactionNetAmount;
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
	 * @return the transactionPaymentReferenceNumber
	 */
	public String getTransactionPaymentReferenceNumber() {
		return transactionPaymentReferenceNumber;
	}

	/**
	 * @param transactionPaymentReferenceNumber the transactionPaymentReferenceNumber to set
	 */
	public void setTransactionPaymentReferenceNumber(String transactionPaymentReferenceNumber) {
		this.transactionPaymentReferenceNumber = transactionPaymentReferenceNumber;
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
	 * @return the receiptNumber
	 */
	public String getReceiptNumber() {
		return receiptNumber;
	}

	/**
	 * @param receiptNumber the receiptNumber to set
	 */
	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}

	/**
	 * @return the receiptDate
	 */
	public Date getReceiptDate() {
		return receiptDate;
	}

	/**
	 * @param receiptDate the receiptDate to set
	 */
	public void setReceiptDate(Date receiptDate) {
		this.receiptDate = receiptDate;
	}

	/**
	 * @return the salesInvoiceBillingStatus
	 */
	public String getSalesInvoiceBillingStatus() {
		return salesInvoiceBillingStatus;
	}

	/**
	 * @param salesInvoiceBillingStatus the salesInvoiceBillingStatus to set
	 */
	public void setSalesInvoiceBillingStatus(String salesInvoiceBillingStatus) {
		this.salesInvoiceBillingStatus = salesInvoiceBillingStatus;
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
	 * @return the transactionDateStr
	 */
	public String getTransactionDateStr() {
		return transactionDateStr;
	}

	/**
	 * @param transactionDateStr the transactionDateStr to set
	 */
	public void setTransactionDateStr(String transactionDateStr) {
		this.transactionDateStr = transactionDateStr;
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
	 * @return the companyCity
	 */
	public String getCompanyCity() {
		return companyCity;
	}

	/**
	 * @param companyCity the companyCity to set
	 */
	public void setCompanyCity(String companyCity) {
		this.companyCity = companyCity;
	}

	/**
	 * @return the companyState
	 */
	public String getCompanyState() {
		return companyState;
	}

	/**
	 * @param companyState the companyState to set
	 */
	public void setCompanyState(String companyState) {
		this.companyState = companyState;
	}

	/**
	 * @return the companyPincode
	 */
	public String getCompanyPincode() {
		return companyPincode;
	}

	/**
	 * @param companyPincode the companyPincode to set
	 */
	public void setCompanyPincode(String companyPincode) {
		this.companyPincode = companyPincode;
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
	 * @return the companyFaxNumber
	 */
	public String getCompanyFaxNumber() {
		return companyFaxNumber;
	}

	/**
	 * @param companyFaxNumber the companyFaxNumber to set
	 */
	public void setCompanyFaxNumber(String companyFaxNumber) {
		this.companyFaxNumber = companyFaxNumber;
	}

	/**
	 * @return the transactionNetAmount1
	 */
	public int getTransactionNetAmount1() {
		return transactionNetAmount1;
	}

	/**
	 * @param transactionNetAmount1 the transactionNetAmount1 to set
	 */
	public void setTransactionNetAmount1(int transactionNetAmount1) {
		this.transactionNetAmount1 = transactionNetAmount1;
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
	 * @return the receiptDateStr
	 */
	public String getReceiptDateStr() {
		return receiptDateStr;
	}

	/**
	 * @param receiptDateStr the receiptDateStr to set
	 */
	public void setReceiptDateStr(String receiptDateStr) {
		this.receiptDateStr = receiptDateStr;
	}

	public String getShippToCountry() {
		return shippToCountry;
	}

	public void setShippToCountry(String shippToCountry) {
		this.shippToCountry = shippToCountry;
	}
	
}