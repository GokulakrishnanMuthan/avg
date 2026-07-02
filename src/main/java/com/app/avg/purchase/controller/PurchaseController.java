package com.app.avg.purchase.controller;

import java.io.File;
import java.net.InetAddress;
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

import com.app.avg.jasperreports.model.JasperReportVO;
import com.app.avg.purchase.model.PurchaseVO;
import com.app.avg.purchase.service.PurchaseService;
import com.app.avg.utility.SystemUtils;

@Controller(value="purchaseController")
@RequestMapping(value="/purchase")

public class PurchaseController {

	@Autowired
	@Qualifier(value = "purchaseService")
	private PurchaseService purchaseService;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	
	
	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	@RequestMapping(value = "/getPurchaseDetails", method = RequestMethod.GET)
	public @ResponseBody PurchaseVO getStoreCompanyDetails(HttpSession userBean) throws Exception {
		PurchaseVO companyDetailsVo = new PurchaseVO();
		try{
			companyDetailsVo = purchaseService.getPurchaseDetails(userBean);
		} catch (Exception e){
			logger.info("PurchaseController --> getPurchaseDetails: "+e.getMessage());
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
	@RequestMapping(value = "/savePurchaseDetails", method = RequestMethod.POST)
	public @ResponseBody PurchaseVO savePurchaseDetails(@RequestBody PurchaseVO PurchaseControllerVo,HttpServletRequest request,HttpSession userBean) throws Exception {
		PurchaseVO saveStVo = new PurchaseVO();
		try{
			saveStVo = purchaseService.savePurchaseDetails(PurchaseControllerVo,request,userBean);
		} catch (Exception e){
			logger.info("PurchaseController --> savePurchaseDetails: "+e.getMessage());
		}
		return saveStVo;
	}
	
	@RequestMapping(value = "/getPurchaseProductDetails", method = RequestMethod.GET)
	public @ResponseBody PurchaseVO getPurchaseProductDetails(HttpSession userBean) throws Exception {
		PurchaseVO purchaseVo = new PurchaseVO();
		try{
			purchaseVo = purchaseService.getPurchaseProductDetails(userBean);
		} catch (Exception e){
			logger.info("PurchaseController --> getPurchaseProductDetails: "+e.getMessage());
		}
		return purchaseVo;
	}
	
	@RequestMapping(value = "/getPurchaseProductList", method = RequestMethod.GET)
	public @ResponseBody PurchaseVO getCustomerSalesDetails(@RequestParam("uniqueId")String uniqueId,@RequestParam("idType")String idType,HttpSession userBean) throws Exception {
		PurchaseVO purchaseVo = new PurchaseVO();
		try{
			purchaseVo = purchaseService.getPurchaseProductList(uniqueId,idType,userBean);
		} catch (Exception e){
			logger.info("PurchaseController --> getPurchaseProductList : "+e.getMessage());
		}
		return purchaseVo;
	}
	
	@RequestMapping(value = "/viewPurchaseDetailsReport", method = RequestMethod.GET)
	@ResponseBody
	public PurchaseVO viewPurchaseDetailsReport(@RequestParam("uniqueId") String uniqueId,HttpSession userBean,HttpServletRequest request) throws  Exception{
		File filepath = null;
		String strFilePath = null;
		boolean datastatus = true;
		String reports = "reports";
		PurchaseVO purchasevo = new PurchaseVO();
		try{
			filepath = purchaseService.viewPurchaseDetailsReport(uniqueId,userBean,request);
			//System.out.println("filepath---"+filepath);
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
			purchasevo.setUrl(strFilePath);
			purchasevo.setValid(true);
			purchasevo.setErrorMsg("Sucessfully generated Purchase Invoice details");
		}
		catch(Exception e){
			purchasevo.setValid(false);
			logger.info("purchaseTransactionController --> viewTransactionReport: "+e.getMessage());
		}
		return purchasevo;
	}
	
	
	@RequestMapping(value = "/viewTransactionReport", method = RequestMethod.POST)
	@ResponseBody
	public PurchaseVO viewTransactionReport(@RequestBody PurchaseVO savePurchaseHeaderDetails,HttpSession userBean,HttpServletRequest request) throws  Exception{
		File filepath = null;
		String strFilePath = null;
		boolean datastatus = true;
		String reports = "reports";
		PurchaseVO purchasevo = new PurchaseVO();
		try{
			filepath = purchaseService.viewTransactionReport(savePurchaseHeaderDetails,userBean,request);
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
			purchasevo.setUrl(strFilePath);
			purchasevo.setValid(true);
			purchasevo.setErrorMsg("Sucessfully generated Purchase Invoice details");
		}
		catch(Exception e){
			purchasevo.setValid(false);
			logger.info("purchaseTransactionController --> viewTransactionReport: "+e.getMessage());
		}
		return purchasevo;
	}
	
	@RequestMapping(value = "/getPurchaseReportDetails", method = RequestMethod.GET)
	public @ResponseBody JasperReportVO getPurchaseReportDetails(@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,HttpSession userBean) throws Exception {
		JasperReportVO companyDetailsVo = new JasperReportVO();
		try{
			companyDetailsVo = purchaseService.getPurchaseReportDetails(fromDate,toDate,userBean);
		} catch (Exception e){
			logger.info("purchaseTransactionController --> getSalesregisterReportDetails : "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@RequestMapping(value = "/emailTransactionReport", method = RequestMethod.POST)
	@ResponseBody
	public PurchaseVO emailTransactionReport(@RequestBody PurchaseVO savePurchaseHeaderDetails,HttpSession userBean,HttpServletRequest request) throws  Exception{
		File filepath = null;
		String strFilePath = null;
		boolean datastatus = true;
		String reports = "reports";
		PurchaseVO purchasevo = new PurchaseVO();
		Boolean mailSuccess=false;
		try{
			filepath = purchaseService.emailTransactionReport(savePurchaseHeaderDetails,userBean);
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
			savePurchaseHeaderDetails.setUrl(strFilePath);
			purchasevo.setValid(true);
			//Email vendor
			/*mailSuccess = EmailConfig.getEmailConfigTransactionInvoice(savePurchaseHeaderDetails);
			if(mailSuccess){
				purchasevo.setValid(true);
			} else {
				purchasevo.setValid(false);
			}*/
			purchasevo.setErrorMsg("Sucessfully generated Purchase Order details");
		}
		catch(Exception e){
			purchasevo.setValid(false);
			logger.info("purchaseTransactionController --> emailTransactionReport: "+e.getMessage());
		}
		return purchasevo;
	}
	
	@RequestMapping(value = "/getPurchaseApprovedDetails", method = RequestMethod.GET)
	public @ResponseBody PurchaseVO getPurchaseApprovedDetails(HttpSession userBean) throws Exception {
		PurchaseVO companyDetailsVo = new PurchaseVO();
		try{
			companyDetailsVo = purchaseService.getPurchaseApprovedDetails(userBean);
		} catch (Exception e){
			logger.info("PurchaseController --> getPurchaseApprovedDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@RequestMapping(value = "/purchaseProductAppStatus", method = RequestMethod.GET)
	public @ResponseBody PurchaseVO purchaseProductAppStatus(@RequestParam("purchaseID")String purchaseID,@RequestParam("approvedStatus")String approvedStatus,@RequestParam("notApprovedReason")String reason,HttpSession userBean,HttpServletRequest request) throws Exception {
		PurchaseVO purchaseVo = new PurchaseVO();
		try{
			purchaseVo = purchaseService.purchaseProductAppStatus(purchaseID,approvedStatus,reason,userBean,request);
		} catch (Exception e){
			logger.info("PurchaseController --> purchaseProductAppStatus : "+e.getMessage());
		}
		return purchaseVo;
	}
}
