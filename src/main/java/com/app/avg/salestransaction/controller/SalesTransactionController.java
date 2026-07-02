package com.app.avg.salestransaction.controller;

import java.util.logging.Logger;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.salestransaction.service.SalesTransactionService;
import com.app.avg.utility.SystemUtils;
import com.app.avg.jasperreports.model.JasperReportVO;

import java.net.InetAddress;
import java.io.File;
import java.io.FileOutputStream;

@Controller(value="salesTransactionController")
@RequestMapping(value="/salesTransaction")

public class SalesTransactionController {

	@Autowired
	@Qualifier(value = "salesTransactionService")
	private SalesTransactionService salesTransactionService;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	
	
	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	@RequestMapping(value = "/getStoreCompanyDetails", method = RequestMethod.GET)
	public @ResponseBody SalesTransactionVO getStoreCompanyDetails(HttpSession userBean) throws Exception {
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		try{
			companyDetailsVo = salesTransactionService.getStoreCompanyDetails(userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> getStoreCompanyDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	/**
	 * @param saveSalesTransactionDataVo
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 3:59:06 PM
	 */
	@RequestMapping(value = "/saveSalesTrasantionDetails", method = RequestMethod.POST)
	public @ResponseBody SalesTransactionVO saveSalesTrasantionDetails(@RequestBody SalesTransactionVO saveSalesTransactionDataVo,HttpSession userBean) throws Exception {
		SalesTransactionVO saveStVo = new SalesTransactionVO();
		try{
			saveStVo = salesTransactionService.saveSalesTrasantionDetails(saveSalesTransactionDataVo,userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> saveSalesTrasantionDetails: "+e.getMessage());
		}
		return saveStVo;
	}
	
	@RequestMapping(value = "/getSalesDetails", method = RequestMethod.GET)
	public @ResponseBody SalesTransactionVO getSalesDetails(HttpSession userBean) throws Exception {
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		try{
			companyDetailsVo = salesTransactionService.getSalesDetails(userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> getSalesDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@RequestMapping(value = "/viewSalesReport", method = RequestMethod.POST)
	@ResponseBody
	public SalesTransactionVO viewSalesReport(@RequestBody SalesTransactionVO saveSalesTransactionHeaderData,HttpSession userBean,HttpServletRequest request) throws  Exception{
		File filepath = null;
		String strFilePath = null;
		boolean datastatus = true;
		String reports = "reports";
		SalesTransactionVO salesvo = new SalesTransactionVO();
		try{
			filepath = salesTransactionService.viewSalesReport(saveSalesTransactionHeaderData,userBean);
			if (filepath != null) {
				InetAddress inetAddress = InetAddress.getLocalHost();
				if (SystemUtils.hostName != null && SystemUtils.hostName.length() > 1) {
					strFilePath = "http://" + SystemUtils.hostName + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
				} else {
					strFilePath = "http://" + inetAddress.getHostAddress() + ":" + request.getLocalPort() + "" + request.getServletContext().getContextPath();
				}
				strFilePath += "/" +reports + "/" + filepath.getName();

			}else{
				datastatus = false;
				strFilePath="";

			}
			salesvo.setUrl(strFilePath);
			salesvo.setValid(true);
			salesvo.setErrorMsg("Sucessfully generated Sales details");
		}
		catch(Exception e){
			salesvo.setValid(false);
			logger.info("salesTransactionController --> viewSalesReport: "+e.getMessage());
		}
		return salesvo;
	}
	
	
	@RequestMapping(value = "/getCustomerSalesDetails", method = RequestMethod.GET)
	public @ResponseBody SalesTransactionVO getCustomerSalesDetails(@RequestParam("uniqueId")String uniqueId,@RequestParam("idType")String idType,HttpSession userBean) throws Exception {
		SalesTransactionVO companyDetailsVo = new SalesTransactionVO();
		try{
			companyDetailsVo = salesTransactionService.getCustomerSalesDetails(uniqueId,idType,userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> getCustomerSalesDetails : "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@RequestMapping(value = "/getSalesregisterReportDetails", method = RequestMethod.GET)
	public @ResponseBody JasperReportVO getSalesregisterReportDetails(@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,HttpSession userBean) throws Exception {
		JasperReportVO companyDetailsVo = new JasperReportVO();
		try{
			companyDetailsVo = salesTransactionService.getSalesregisterReportDetails(fromDate,toDate,userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> getSalesregisterReportDetails : "+e.getMessage());
		}
		return companyDetailsVo;
	}
}
