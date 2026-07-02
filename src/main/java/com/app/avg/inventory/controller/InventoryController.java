package com.app.avg.inventory.controller;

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

import com.app.avg.inventory.model.InventoryVO;
import com.app.avg.inventory.service.InventoryService;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.users.model.UserVO;
import com.app.avg.users.service.UserService;


@Controller(value="inventoryController")
@RequestMapping(value="/inventory")

public class InventoryController {

	@Autowired
	@Qualifier(value = "inventoryService")
	private InventoryService inventoryService;
	
	private Logger logger = Logger.getLogger(getClass().getName());
	
	/**
	 * @param userId
	 * @param password
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 25, 2019 11:30:04 AM
	 */
	@RequestMapping(value = "/getInventoryDetails", method = RequestMethod.GET)
	public @ResponseBody InventoryVO getStoreCompanyDetails(HttpSession userBean) throws Exception {
		InventoryVO companyDetailsVo = new InventoryVO();
		try{
			companyDetailsVo = inventoryService.getInventoryDetails(userBean);
		} catch (Exception e){
			logger.info("InventoryController --> getInventoryDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@RequestMapping(value = "/saveInventoryDetails", method = RequestMethod.POST)
	public @ResponseBody InventoryVO saveSalesTrasantionDetails(@RequestBody InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception {
		InventoryVO saveStVo = new InventoryVO();
		try{
			saveStVo = inventoryService.saveSalesTrasantionDetails(saveInventoryDetails,userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> saveInventoryDetails: "+e.getMessage());
		}
		return saveStVo;
	}
	
	/**
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Apr 12, 2019 4:37:01 PM
	 */
	@RequestMapping(value = "/getInventoryclosingStockData", method = RequestMethod.GET)
	public @ResponseBody InventoryVO getInventoryclosingStockData(HttpSession userBean) throws Exception {
		InventoryVO closingStockVo = new InventoryVO();
		try{
			closingStockVo = inventoryService.getInventoryclosingStockData(userBean);
		} catch (Exception e){
			logger.info("InventoryController --> getInventoryclosingStockData: "+e.getMessage());
		}
		return closingStockVo;
	}
	
	/**
	 * @param saveInventoryDetails
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Apr 12, 2019 5:20:44 PM
	 */
	@RequestMapping(value = "/saveInventoryClosingStockDetails", method = RequestMethod.POST)
	public @ResponseBody InventoryVO saveInventoryClosingStockDetails(@RequestBody InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception {
		InventoryVO saveStVo = new InventoryVO();
		try{
			saveStVo = inventoryService.saveInventoryClosingStockDetails(saveInventoryDetails,userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> saveInventoryClosingStockDetails: "+e.getMessage());
		}
		return saveStVo;
	}
	
	/*
	 * @RequestMapping(value = "/inactiveInventoryDetails", method =
	 * RequestMethod.POST) public @ResponseBody InventoryVO
	 * inactiveInventoryDetails(@RequestParam("itemID")String itemID,HttpSession
	 * userBean) throws Exception { InventoryVO deleteStVo = new InventoryVO(); try{
	 * deleteStVo = inventoryService.inactiveInventoryDetails(itemID,userBean); }
	 * catch (Exception e){
	 * logger.info("salesTransactionController --> inactiveInventoryDetails : "+e.
	 * getMessage()); } return deleteStVo; }
	 */
	
	
	@RequestMapping(value = "/getPublisherDetails", method = RequestMethod.GET)
	public @ResponseBody InventoryVO getPublisherDetails(HttpSession userBean) throws Exception {
		InventoryVO companyDetailsVo = new InventoryVO();
		try{
			companyDetailsVo = inventoryService.getPublisherDetails(userBean);
		} catch (Exception e){
			logger.info("InventoryController --> getPublisherDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@RequestMapping(value = "/saveVendorDetails", method = RequestMethod.POST)
	public @ResponseBody InventoryVO saveVendorDetails(@RequestBody InventoryVO saveVendorDetails,HttpSession userBean) throws Exception {
		InventoryVO saveStVo = new InventoryVO();
		try{
			saveStVo = inventoryService.saveVendorDetails(saveVendorDetails,userBean);
		} catch (Exception e){
			logger.info("salesTransactionController --> saveVendorDetails: "+e.getMessage());
		}
		return saveStVo;
	}
}
