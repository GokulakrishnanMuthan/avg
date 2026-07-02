package com.app.avg.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@SuppressWarnings("serial")
@Entity
@Table(name="Company")
public class CompanyDetails  implements Serializable, Cloneable {

	public static final String TYPE = CompanyDetails.class.getName();
	
	@Id
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Id
	@Column(name = "Company_Name")
	private String companyName = "";
	
	@Column(name = "Company_Address_Line1")
	private String companyAddressLine1 = "";
	
	@Column(name = "Company_Address_Line2")
	private String companyAddressLine2 = "";
	
	@Column(name = "Company_Address_Line3")
	private String companyAddressLine3 = "";
	
	@Column(name = "Company_City")
	private String companyCity = "";
	
	@Column(name = "Company_State")
	private String companyState = "";
	
	@Column(name = "Company_ZipCode")
	private String companyZipCode = "";
	
	@Column(name = "Company_WebURL")
	private String companyWebURL = "";
	
	@Column(name = "Company_Logo_path")
	private String companyLogoPath = "";
	
	@Column(name = "Company_Contact_Email")
	private String companyContactEmail = "";
	
	@Column(name = "Company_Contact_Phone")
	private String companyContactPhone = "";
	
	@Column(name = "Is_deleted")
	private String isDeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate ;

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
	 * @return the companyAddressLine1
	 */
	public String getCompanyAddressLine1() {
		return companyAddressLine1;
	}

	/**
	 * @param companyAddressLine1 the companyAddressLine1 to set
	 */
	public void setCompanyAddressLine1(String companyAddressLine1) {
		this.companyAddressLine1 = companyAddressLine1;
	}

	/**
	 * @return the companyAddressLine2
	 */
	public String getCompanyAddressLine2() {
		return companyAddressLine2;
	}

	/**
	 * @param companyAddressLine2 the companyAddressLine2 to set
	 */
	public void setCompanyAddressLine2(String companyAddressLine2) {
		this.companyAddressLine2 = companyAddressLine2;
	}

	/**
	 * @return the companyAddressLine3
	 */
	public String getCompanyAddressLine3() {
		return companyAddressLine3;
	}

	/**
	 * @param companyAddressLine3 the companyAddressLine3 to set
	 */
	public void setCompanyAddressLine3(String companyAddressLine3) {
		this.companyAddressLine3 = companyAddressLine3;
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
	 * @return the companyZipCode
	 */
	public String getCompanyZipCode() {
		return companyZipCode;
	}

	/**
	 * @param companyZipCode the companyZipCode to set
	 */
	public void setCompanyZipCode(String companyZipCode) {
		this.companyZipCode = companyZipCode;
	}

	/**
	 * @return the companyWebURL
	 */
	public String getCompanyWebURL() {
		return companyWebURL;
	}

	/**
	 * @param companyWebURL the companyWebURL to set
	 */
	public void setCompanyWebURL(String companyWebURL) {
		this.companyWebURL = companyWebURL;
	}

	/**
	 * @return the companyLogoPath
	 */
	public String getCompanyLogoPath() {
		return companyLogoPath;
	}

	/**
	 * @param companyLogoPath the companyLogoPath to set
	 */
	public void setCompanyLogoPath(String companyLogoPath) {
		this.companyLogoPath = companyLogoPath;
	}

	/**
	 * @return the companyContactEmail
	 */
	public String getCompanyContactEmail() {
		return companyContactEmail;
	}

	/**
	 * @param companyContactEmail the companyContactEmail to set
	 */
	public void setCompanyContactEmail(String companyContactEmail) {
		this.companyContactEmail = companyContactEmail;
	}

	/**
	 * @return the companyContactPhone
	 */
	public String getCompanyContactPhone() {
		return companyContactPhone;
	}

	/**
	 * @param companyContactPhone the companyContactPhone to set
	 */
	public void setCompanyContactPhone(String companyContactPhone) {
		this.companyContactPhone = companyContactPhone;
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
	
}