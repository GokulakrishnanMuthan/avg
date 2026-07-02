package com.app.avg.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@SuppressWarnings("serial")
@Entity
@Table(name="email_notification")
public class EmailNotification  implements Serializable, Cloneable  {
	
	public static String TYPE = EmailNotification.class.getName();

	
	@Id
	@Column(name = "Recipient_Id")
	private int recipientId;
	
	@Column(name = "Recipient_Type")
	private String recipientType;

	@Column(name = "Recipient_Email_Address")
	private String recipientEmailAddress;

	@Column(name = "Recipient_Name")
	private String recipientName;

	@Column(name = "Is_Deleted")
	private char isDeleted;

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
	 * @return the recipientId
	 */
	public int getRecipientId() {
		return recipientId;
	}

	/**
	 * @param recipientId the recipientId to set
	 */
	public void setRecipientId(int recipientId) {
		this.recipientId = recipientId;
	}

	/**
	 * @return the recipientType
	 */
	public String getRecipientType() {
		return recipientType;
	}

	/**
	 * @param recipientType the recipientType to set
	 */
	public void setRecipientType(String recipientType) {
		this.recipientType = recipientType;
	}

	/**
	 * @return the recipientEmailAddress
	 */
	public String getRecipientEmailAddress() {
		return recipientEmailAddress;
	}

	/**
	 * @param recipientEmailAddress the recipientEmailAddress to set
	 */
	public void setRecipientEmailAddress(String recipientEmailAddress) {
		this.recipientEmailAddress = recipientEmailAddress;
	}

	/**
	 * @return the recipientName
	 */
	public String getRecipientName() {
		return recipientName;
	}

	/**
	 * @param recipientName the recipientName to set
	 */
	public void setRecipientName(String recipientName) {
		this.recipientName = recipientName;
	}

	/**
	 * @return the isDeleted
	 */
	public char getIsDeleted() {
		return isDeleted;
	}

	/**
	 * @param isDeleted the isDeleted to set
	 */
	public void setIsDeleted(char isDeleted) {
		this.isDeleted = isDeleted;
	}
	
}
