package com.app.avg.inventory.service.impl;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.app.avg.inventory.dao.InventoryDao;
import com.app.avg.inventory.model.InventoryVO;
import com.app.avg.inventory.service.InventoryService;
import com.app.avg.salestransaction.dao.SalesTransactionDao;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.salestransaction.service.SalesTransactionService;
import java.io.File;

@Service("inventoryService")
public class InventoryServiceImpl implements InventoryService {

	@Autowired
	@Qualifier(value = "inventoryDao")
	private InventoryDao inventoryDao;
	
	private Logger logger = Logger.getLogger(getClass().getName());

	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	public InventoryVO getInventoryDetails(HttpSession userBean) throws Exception {
		InventoryVO companyDetailsVo = new InventoryVO();
		try {
			companyDetailsVo = inventoryDao.getInventoryDetails(userBean) ;
		} catch (Exception e){
			logger.info("InventoryServiceImpl --> getInventoryDetails: "+e.getMessage());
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
	public InventoryVO saveSalesTrasantionDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception {
		InventoryVO saveStVo = new InventoryVO();
		try {
			saveStVo = inventoryDao.saveSalesTrasantionDetails(saveInventoryDetails,userBean) ;
		} catch (Exception e){
			logger.info("InventoryServiceImpl --> saveSalesTrasantionDetails: "+e.getMessage());
		}
		return saveStVo;
	}
	
	public InventoryVO getInventoryclosingStockData(HttpSession userBean) throws Exception {
		InventoryVO closingStockVo = new InventoryVO();
		try {
			closingStockVo = inventoryDao.getInventoryclosingStockData(userBean) ;
		} catch (Exception e){
			logger.info("InventoryServiceImpl --> getInventoryclosingStockData: "+e.getMessage());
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
	public InventoryVO saveInventoryClosingStockDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception {
		InventoryVO saveStVo = new InventoryVO();
		try {
			saveStVo = inventoryDao.saveInventoryClosingStockDetails(saveInventoryDetails,userBean) ;
		} catch (Exception e){
			logger.info("InventoryServiceImpl --> saveInventoryClosingStockDetails: "+e.getMessage());
		}
		return saveStVo;
	}

	/*
	 * @Override public InventoryVO inactiveInventoryDetails(String itemID,
	 * HttpSession userBean) throws Exception { InventoryVO deleteStVo = new
	 * InventoryVO(); try{ deleteStVo =
	 * inventoryDao.inactiveInventoryDetails(itemID,userBean); } catch (Exception
	 * e){
	 * logger.info("salesTransactionController --> inactiveInventoryDetails : "+e.
	 * getMessage()); } return deleteStVo; }
	 */
	
	public InventoryVO getPublisherDetails(HttpSession userBean) throws Exception {
		InventoryVO companyDetailsVo = new InventoryVO();
		try {
			companyDetailsVo = inventoryDao.getPublisherDetails(userBean) ;
		} catch (Exception e){
			logger.info("InventoryServiceImpl --> getPublisherDetails: "+e.getMessage());
		}
		return companyDetailsVo;
	}
	
	public InventoryVO saveVendorDetails(InventoryVO saveVendorDetails,HttpSession userBean) throws Exception {
		InventoryVO saveStVo = new InventoryVO();
		try {
			saveStVo = inventoryDao.saveVendorDetails(saveVendorDetails,userBean) ;
		} catch (Exception e){
			logger.info("InventoryServiceImpl --> saveVendorDetails: "+e.getMessage());
		}
		return saveStVo;
	}
}
