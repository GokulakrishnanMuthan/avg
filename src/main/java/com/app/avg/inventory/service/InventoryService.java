package com.app.avg.inventory.service;

import java.io.File;

import jakarta.servlet.http.HttpSession;

import com.app.avg.inventory.model.InventoryVO;
import com.app.avg.salestransaction.model.SalesTransactionVO;

public interface InventoryService {

	public InventoryVO getInventoryDetails(HttpSession userBean) throws Exception;

	public InventoryVO saveSalesTrasantionDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception;

	public InventoryVO getInventoryclosingStockData(HttpSession userBean) throws Exception;
	
	public InventoryVO saveInventoryClosingStockDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception;

//	public InventoryVO inactiveInventoryDetails(String itemID, HttpSession userBean) throws Exception;
	
	public InventoryVO getPublisherDetails(HttpSession userBean) throws Exception;

	public InventoryVO saveVendorDetails(InventoryVO saveVendorDetails,HttpSession userBean) throws Exception;
}
