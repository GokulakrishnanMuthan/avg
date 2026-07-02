package com.app.avg.jasperreports.model;

import java.util.ArrayList;
import java.util.List;


public class JasperReportVO {

	private Boolean valid;
	private String errorMsg;
	private String url;
	
	private String transactionDate;
	private String invoiceNo;
	private String transactionPaymentMode;
	private String transactionPaymentReferenceNumber;
	private Double totalamount;
	private String amountDesc;
	private String disp_seq;
	private Double totalAmount;
	private Double pkgfwdcharges;
	private Double books_Total;
	private Double photos_Total;
	private Double cd_Total;
	private Double beeds;
	private Double bags;
	private Double mala;
	
	private Double cashAmt;
	private Double cardAmt;
	private Double chequeAmt;
	


	private Double neftAmt;
	private int receiptNo;
	
	private String customerName;
	private String customerAddress;
	private String receiptNumber;
	private String receiptDate;
	
	
	private Double totalamountSummary;
	private String amountDescSummary;
	private List<JasperReportVO> summaryList = new ArrayList<>();
	
	private List<JasperReportVO> salesRegisterList = new ArrayList<>();
	private List<JasperReportVO> transactionExcelList = new ArrayList<>();
	private String companyDetails;
	List<JasperReportVO> companyDetailsList = new ArrayList<>();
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
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getTransactionPaymentMode() {
		return transactionPaymentMode;
	}
	public void setTransactionPaymentMode(String transactionPaymentMode) {
		this.transactionPaymentMode = transactionPaymentMode;
	}
	public String getTransactionPaymentReferenceNumber() {
		return transactionPaymentReferenceNumber;
	}
	public void setTransactionPaymentReferenceNumber(String transactionPaymentReferenceNumber) {
		this.transactionPaymentReferenceNumber = transactionPaymentReferenceNumber;
	}
	public Double getTotalamount() {
		return totalamount;
	}
	public void setTotalamount(Double totalamount) {
		this.totalamount = totalamount;
	}
	public String getAmountDesc() {
		return amountDesc;
	}
	public void setAmountDesc(String amountDesc) {
		this.amountDesc = amountDesc;
	}
	public String getDisp_seq() {
		return disp_seq;
	}
	public void setDisp_seq(String disp_seq) {
		this.disp_seq = disp_seq;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getPkgfwdcharges() {
		return pkgfwdcharges;
	}
	public void setPkgfwdcharges(Double pkgfwdcharges) {
		this.pkgfwdcharges = pkgfwdcharges;
	}
	public Double getBooks_Total() {
		return books_Total;
	}
	public void setBooks_Total(Double books_Total) {
		this.books_Total = books_Total;
	}
	public Double getPhotos_Total() {
		return photos_Total;
	}
	public void setPhotos_Total(Double photos_Total) {
		this.photos_Total = photos_Total;
	}
	public Double getCd_Total() {
		return cd_Total;
	}
	public void setCd_Total(Double cd_Total) {
		this.cd_Total = cd_Total;
	}
	public Double getBeeds() {
		return beeds;
	}
	public void setBeeds(Double beeds) {
		this.beeds = beeds;
	}
	public Double getBags() {
		return bags;
	}
	public void setBags(Double bags) {
		this.bags = bags;
	}
	public Double getCashAmt() {
		return cashAmt;
	}
	public void setCashAmt(Double cashAmt) {
		this.cashAmt = cashAmt;
	}
	public Double getCardAmt() {
		return cardAmt;
	}
	public void setCardAmt(Double cardAmt) {
		this.cardAmt = cardAmt;
	}
	public Double getChequeAmt() {
		return chequeAmt;
	}
	public void setChequeAmt(Double chequeAmt) {
		this.chequeAmt = chequeAmt;
	}
	public Double getNeftAmt() {
		return neftAmt;
	}
	public void setNeftAmt(Double neftAmt) {
		this.neftAmt = neftAmt;
	}
	public int getReceiptNo() {
		return receiptNo;
	}
	public void setReceiptNo(int receiptNo) {
		this.receiptNo = receiptNo;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerAddress() {
		return customerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
	public Double getTotalamountSummary() {
		return totalamountSummary;
	}
	public void setTotalamountSummary(Double totalamountSummary) {
		this.totalamountSummary = totalamountSummary;
	}
	public String getAmountDescSummary() {
		return amountDescSummary;
	}
	public void setAmountDescSummary(String amountDescSummary) {
		this.amountDescSummary = amountDescSummary;
	}
	public List<JasperReportVO> getSummaryList() {
		return summaryList;
	}
	public void setSummaryList(List<JasperReportVO> summaryList) {
		this.summaryList = summaryList;
	}
	public List<JasperReportVO> getSalesRegisterList() {
		return salesRegisterList;
	}
	public void setSalesRegisterList(List<JasperReportVO> salesRegisterList) {
		this.salesRegisterList = salesRegisterList;
	}
	public List<JasperReportVO> getTransactionExcelList() {
		return transactionExcelList;
	}
	public void setTransactionExcelList(List<JasperReportVO> transactionExcelList) {
		this.transactionExcelList = transactionExcelList;
	}
	public String getCompanyDetails() {
		return companyDetails;
	}
	public void setCompanyDetails(String companyDetails) {
		this.companyDetails = companyDetails;
	}
	public List<JasperReportVO> getCompanyDetailsList() {
		return companyDetailsList;
	}
	public void setCompanyDetailsList(List<JasperReportVO> companyDetailsList) {
		this.companyDetailsList = companyDetailsList;
	}
	public String getReceiptNumber() {
		return receiptNumber;
	}
	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}
	public String getReceiptDate() {
		return receiptDate;
	}
	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}
	public Double getMala() {
		return mala;
	}
	public void setMala(Double mala) {
		this.mala = mala;
	}

	
	
	
}
