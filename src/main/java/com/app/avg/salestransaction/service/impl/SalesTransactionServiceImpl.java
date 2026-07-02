package com.app.avg.salestransaction.service.impl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import jakarta.servlet.http.HttpSession;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.app.avg.common.EmailConfig;
import com.app.avg.entity.PurchaseTransactionHeader;
import com.app.avg.entity.SalesTransactionHeader;
import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.salestransaction.dao.SalesTransactionDao;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.salestransaction.service.SalesTransactionService;
import java.io.File;

@Service("salesTransactionService")
public class SalesTransactionServiceImpl implements SalesTransactionService {

	@Autowired
	@Qualifier(value = "salesTransactionDao")
	private SalesTransactionDao salesTransactionDao;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	@Autowired
	private SessionFactory sessionFactory;

	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	public SalesTransactionVO getStoreCompanyDetails(HttpSession userBean) throws Exception {
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		try {
			companyDetailsVo = salesTransactionDao.getStoreCompanyDetails(userBean) ;
		} catch (Exception e){
			logger.info("SalesTransactionServiceImpl --> getStoreCompanyDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	/**
	 * @param saveSalesTransactionDataVo
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 4:01:55 PM
	 */
	public SalesTransactionVO saveSalesTrasantionDetails(SalesTransactionVO saveSalesTransactionDataVo,HttpSession userBean) throws Exception {
		SalesTransactionVO saveStVo = new SalesTransactionVO();
		try {
			saveStVo = salesTransactionDao.saveSalesTrasantionDetails(saveSalesTransactionDataVo,userBean) ;
		} catch (Exception e){
			logger.info("SalesTransactionServiceImpl --> saveSalesTrasantionDetails: "+e.getMessage());
		}
		return saveStVo;
	}
	
	public SalesTransactionVO getSalesDetails(HttpSession userBean) throws Exception {
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		try {
			companyDetailsVo = salesTransactionDao.getSalesDetails(userBean) ;
		} catch (Exception e){
			logger.info("SalesTransactionServiceImpl --> getSalesDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@Override
	public File viewSalesReport(SalesTransactionVO saveSalesTransactionHeaderData, HttpSession userBean) throws Exception {
		File salesvo = null;
		Session session = sessionFactory.openSession(); 
		Boolean mailSuccess=false;
		List<SalesTransactionHeader> salesTranMailDetails = new ArrayList<SalesTransactionHeader>();
		try{
			salesvo = salesTransactionDao.viewSalesReport(saveSalesTransactionHeaderData,userBean);
			if(saveSalesTransactionHeaderData.getReportType().equalsIgnoreCase("email")){
				salesTranMailDetails = session.createNativeQuery("select st.Customer_EMail as customerEMail,ifnull(date_format(st.Transaction_Date,'%m/%d/%Y'),'') as transactionDateStr,st.Customer_Name as customerName from sales_transaction_header as st where st.Invoice_Number=:invoiceNumber and st.Is_deleted<>'Y'")
						.setParameter("invoiceNumber", saveSalesTransactionHeaderData.getSaveSalesTransactionHeaderData().get(0).getInvoiceNumber()).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionHeader.class)).list();
				saveSalesTransactionHeaderData.setSaveSalesTransactionHeaderData(salesTranMailDetails);
				mailSuccess = EmailConfig.getEmailConfigTransactionInvoice(saveSalesTransactionHeaderData);
				if(mailSuccess){
					saveSalesTransactionHeaderData.setValid(true);
					saveSalesTransactionHeaderData.setUrl("");
				} else {
					saveSalesTransactionHeaderData.setValid(false);
				}
			}
		}
		catch(Exception e){
			logger.info("StudentMasterServiceImpl viewSalesReport Exception:-->  "+e.getMessage());
		}
		return salesvo;
	}
	
	public SalesTransactionVO getCustomerSalesDetails(String uniqueId,String idType,HttpSession userBean) throws Exception {
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		try {
			companyDetailsVo = salesTransactionDao.getCustomerSalesDetails(uniqueId,idType,userBean) ;
		} catch (Exception e){
			logger.info("SalesTransactionServiceImpl --> getCustomerSalesDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	public JasperReportVO getSalesregisterReportDetails(String fromDate,String toDate,HttpSession userBean) throws Exception {
		JasperReportVO companyDetailsVo = new JasperReportVO();
		try {
			companyDetailsVo = salesTransactionDao.getSalesregisterReportDetails(fromDate,toDate,userBean) ;
		} catch (Exception e){
			logger.info("SalesTransactionServiceImpl --> getSalesregisterReportDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
}
