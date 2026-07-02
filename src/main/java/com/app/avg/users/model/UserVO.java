package com.app.avg.users.model;

import java.util.List;

import com.app.avg.salestransaction.model.SalesTransactionVO;

public class UserVO {

	private Boolean valid;
	private String errorMsg;
	private List<SalesTransactionVO> storeCompanyDetails ;
	
	
	/**
	 * @return the storeCompanyDetails
	 */
	public List<SalesTransactionVO> getStoreCompanyDetails() {
		return storeCompanyDetails;
	}
	/**
	 * @param storeCompanyDetails the storeCompanyDetails to set
	 */
	public void setStoreCompanyDetails(List<SalesTransactionVO> storeCompanyDetails) {
		this.storeCompanyDetails = storeCompanyDetails;
	}
	public Boolean getValid() {
		return valid;
	}
	public void setValid(Boolean valid) {
		this.valid = valid;
	}
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
}
