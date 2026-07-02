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
@Table(name="SalesTransaction_CustomerDetails")
public class CustomerDetails  implements Serializable, Cloneable {

	public static String TYPE = CustomerDetails.class.getName();
	
	@Id
	@Column(name = "CustomerId")
	private int customerId = 0;
	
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
	
	@Column(name = "LastTransactionDate")
	private Date lastTransactionDate;
	
	@Column(name = "Is_deleted")
	private String isdeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate = null;
	
	@Transient
	private String lastTransactionDateStr = "";

	/**
	 * @return the customerId
	 */
	public int getCustomerId() {
		return customerId;
	}

	/**
	 * @param customerId the customerId to set
	 */
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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
	 * @return the lastTransactionDate
	 */
	public Date getLastTransactionDate() {
		return lastTransactionDate;
	}

	/**
	 * @param lastTransactionDate the lastTransactionDate to set
	 */
	public void setLastTransactionDate(Date lastTransactionDate) {
		this.lastTransactionDate = lastTransactionDate;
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
	 * @return the lastTransactionDateStr
	 */
	public String getLastTransactionDateStr() {
		return lastTransactionDateStr;
	}

	/**
	 * @param lastTransactionDateStr the lastTransactionDateStr to set
	 */
	public void setLastTransactionDateStr(String lastTransactionDateStr) {
		this.lastTransactionDateStr = lastTransactionDateStr;
	}
	
	
}