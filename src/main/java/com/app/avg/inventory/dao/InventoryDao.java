package com.app.avg.inventory.dao;

import jakarta.servlet.http.HttpSession;

import com.app.avg.inventory.model.InventoryVO;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import java.io.File;

public interface InventoryDao {

	public InventoryVO getInventoryDetails(HttpSession userBean) throws Exception;

	public InventoryVO saveSalesTrasantionDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception;

	public InventoryVO getInventoryclosingStockData(HttpSession userBean) throws Exception;
	
	public InventoryVO saveInventoryClosingStockDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception;

//	public InventoryVO inactiveInventoryDetails(String itemID, HttpSession userBean)throws Exception;

	/*public SalesTransactionVO getSalesDetails(HttpSession userBean) throws Exception;

	public File viewSalesReport(SalesTransactionVO saveSalesTransactionHeaderData, HttpSession userBean) throws Exception;
	
	public SalesTransactionVO getCustomerSalesDetails(String uniqueId,String idType,HttpSession userBean) throws Exception;*/
	
	public InventoryVO getPublisherDetails(HttpSession userBean) throws Exception;
	
	public InventoryVO saveVendorDetails(InventoryVO saveVendorDetails,HttpSession userBean) throws Exception;
}
