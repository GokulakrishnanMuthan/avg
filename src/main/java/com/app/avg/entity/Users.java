package com.app.avg.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@SuppressWarnings("serial")
@Entity
@Table(name="users")
public class Users  implements Serializable, Cloneable  {
	
	public static String TYPE = Users.class.getName();

	
	@Id
	@Column(name = "User_ID")
	private int userId;
	
	@Column(name = "User_Name")
	private String userName=null;

	@Column(name = "User_Password")
	private String userPassword=null;
	
	@Column(name = "UserEmail")
	private String userEmail;

	@Column(name = "User_Login_ID")
	private String userLoginID;

	@Column(name = "Last_Modified_By")
	private String lastModifiedBy=null;
	
	@Column(name = "Last_Modified_DateTime")
	private String lastModifiedDate=null;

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
	 * @return the userId
	 */
	public int getUserId() {
		return userId;
	}

	/**
	 * @param userId the userId to set
	 */
	public void setUserId(int userId) {
		this.userId = userId;
	}

	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * @param userName the userName to set
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * @return the userPassword
	 */
	public String getUserPassword() {
		return userPassword;
	}

	/**
	 * @param userPassword the userPassword to set
	 */
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	/**
	 * @return the userEmail
	 */
	public String getUserEmail() {
		return userEmail;
	}

	/**
	 * @param userEmail the userEmail to set
	 */
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	/**
	 * @return the userLoginID
	 */
	public String getUserLoginID() {
		return userLoginID;
	}

	/**
	 * @param userLoginID the userLoginID to set
	 */
	public void setUserLoginID(String userLoginID) {
		this.userLoginID = userLoginID;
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
	public String getLastModifiedDate() {
		return lastModifiedDate;
	}

	/**
	 * @param lastModifiedDate the lastModifiedDate to set
	 */
	public void setLastModifiedDate(String lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}


}
