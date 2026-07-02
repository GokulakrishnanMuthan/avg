package com.app.avg.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@SuppressWarnings("serial")
@Entity
@Table(name="Metadata")
public class Metadata  implements Serializable, Cloneable {

	public static final String TYPE = Metadata.class.getName();
	
	@Id
	@Column(name = "MetaData_ID")
	private int metadataId = 0;
	
	@Id
	@Column(name = "MetaData_Type")
	private String metadataType = "";
	
	@Column(name = "MetaData_Name")
	private String metadataName = "";
	
	@Column(name = "Display_Seq")
	private int displaySeq = 0;
	
	@Column(name = "Is_Deleted")
	private String isDeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_DateTime")
	private Date lastModifiedDateTime;

	/**
	 * @return the metadataId
	 */
	public int getMetadataId() {
		return metadataId;
	}

	/**
	 * @param metadataId the metadataId to set
	 */
	public void setMetadataId(int metadataId) {
		this.metadataId = metadataId;
	}

	/**
	 * @return the metadataType
	 */
	public String getMetadataType() {
		return metadataType;
	}

	/**
	 * @param metadataType the metadataType to set
	 */
	public void setMetadataType(String metadataType) {
		this.metadataType = metadataType;
	}

	/**
	 * @return the metadataName
	 */
	public String getMetadataName() {
		return metadataName;
	}

	/**
	 * @param metadataName the metadataName to set
	 */
	public void setMetadataName(String metadataName) {
		this.metadataName = metadataName;
	}

	/**
	 * @return the displaySeq
	 */
	public int getDisplaySeq() {
		return displaySeq;
	}

	/**
	 * @param displaySeq the displaySeq to set
	 */
	public void setDisplaySeq(int displaySeq) {
		this.displaySeq = displaySeq;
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
	 * @return the lastModifiedDateTime
	 */
	public Date getLastModifiedDateTime() {
		return lastModifiedDateTime;
	}

	/**
	 * @param lastModifiedDateTime the lastModifiedDateTime to set
	 */
	public void setLastModifiedDateTime(Date lastModifiedDateTime) {
		this.lastModifiedDateTime = lastModifiedDateTime;
	}
	
}