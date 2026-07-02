package com.app.avg.inventory.dao.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.net.URL;
import java.net.URLDecoder;

import jakarta.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.app.avg.entity.CompanyDetails;
import com.app.avg.entity.CustomerDetails;
import com.app.avg.entity.Inventory;
import com.app.avg.entity.Metadata;
import com.app.avg.entity.Publisher;
import com.app.avg.entity.SalesTransactionDetails;
import com.app.avg.entity.SalesTransactionHeader;
import com.app.avg.inventory.dao.InventoryDao;
import com.app.avg.inventory.dao.constant.InventoryConstant;
import com.app.avg.inventory.model.InventoryVO;
import com.app.avg.salestransaction.dao.SalesTransactionDao;
import com.app.avg.salestransaction.dao.constant.SalesTransactionConstant;
import com.app.avg.salestransaction.model.SalesTransactionVO;
import com.app.avg.utility.DigitToWordUtil;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRPrintPage;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRTextExporter;
import org.apache.commons.io.output.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

@Repository("inventoryDao")
@Transactional
public class InventoryDaoImpl implements InventoryDao {

	private Logger logger = Logger.getLogger(InventoryDaoImpl.class);
	public static final String REPORT_FOLDERNAME = "reports";
	private static String FILE_TEMPDOWNLOAD_PATH = "";
	public static String JASPER_TEMPLATE_REPORT = "";
	
	@Autowired
	private SessionFactory sessionFactory;
	
	/**
	 * Get Hibernate Session Factory
	 * 
	 * @return SessionFactory - Hibernate Session Factory
	 */
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	/**
	 * @param session
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 1:03:59 PM
	 */
	@Override
	@SuppressWarnings("unchecked")
	public InventoryVO getInventoryDetails(HttpSession userBean) throws Exception {
		logger.info("inside get company and product description list function");
		Session session = sessionFactory.openSession();
		InventoryVO companyDetailsVo = new InventoryVO();
		List<Inventory> inventoryDetails = new ArrayList<Inventory>();
		List<Inventory> publisherDetails = new ArrayList<Inventory>();
		List<Metadata> itemTypeList = new ArrayList<Metadata>();
		List<Metadata> UOMList = new ArrayList<Metadata>();
		List<Metadata> languageList = new ArrayList<Metadata>();
		try {
			inventoryDetails = session.createNativeQuery(InventoryConstant.GET_INVENTORY_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
			
			publisherDetails = session.createNativeQuery(InventoryConstant.GET_PUBLISHER_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
			
			itemTypeList = session.createNativeQuery(InventoryConstant.GET_ITEM_TYPE)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).list();
			
			UOMList = session.createNativeQuery(InventoryConstant.GET_UOM_CODE)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).list();
			
			languageList = session.createNativeQuery(InventoryConstant.GET_LANGUAGE)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).list();
			
			companyDetailsVo.setInventoryDetails(inventoryDetails);
			companyDetailsVo.setPublisherDetails(publisherDetails);
			companyDetailsVo.setItemTypeList(itemTypeList);
			companyDetailsVo.setUOMList(UOMList);
			companyDetailsVo.setLanguageList(languageList);
			inventoryDetails = null;
			publisherDetails = null;
			itemTypeList = null;
			UOMList = null;
			companyDetailsVo.setValid(true);
		} catch (Exception e){
			companyDetailsVo.setValid(false);
			companyDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get company details and product descriptions list : \n" + e.getMessage());
		}
		return companyDetailsVo;
	}
	
	/**
	 * @param saveSalesTransactionDataVo
	 * @param userBean
	 * @return
	 * @throws Exception
	 * Mar 26, 2019 4:03:06 PM
	 */
	@Override
	public InventoryVO saveSalesTrasantionDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception {
		logger.info("inside save sales transaction");
		Session session = sessionFactory.openSession(); 
		InventoryVO saveStVo = new InventoryVO();
		Transaction tx = session.beginTransaction();
		try {
			Inventory inventoryDetails = saveInventoryDetails.getSaveInventoryDetails().get(0);
			BigInteger itemCode = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from Inventory inv where inv.Item_Code=:itemCode")
					.setParameter("itemCode", inventoryDetails.getItemCode()).uniqueResult());
			if(inventoryDetails.getItemID() == 0){
				if(itemCode.intValue() == 0){
//					inventoryDetails.setIsDeleted("N");
					inventoryDetails.setLastModifiedDate(new Date());
					inventoryDetails.setCompanyCode("001");
					session.save(inventoryDetails);
					session.flush();
					saveStVo.setResponseMsg("Inventory Details Successfully Saved");
				}else{
					saveStVo.setResponseMsg("This Item Code is Already Existed");
				}
			}else{
				Integer itemID = 0;
				if(!inventoryDetails.getItemCode().equalsIgnoreCase("")) {
					itemID = com.app.avg.utility.SystemUtils.intVal(session.createNativeQuery("select inv.Item_ID from Inventory inv where inv.Item_Code=:itemCode")
							.setParameter("itemCode", inventoryDetails.getItemCode()).uniqueResult());
					
					if(itemID == null){
						itemID = inventoryDetails.getItemID();
					}
					if(itemID == inventoryDetails.getItemID()){
						
						session.createNativeQuery("insert into inventory_history select * from Inventory as inv where inv.Item_ID=:itemID")
						.setParameter("itemID",inventoryDetails.getItemID()).executeUpdate();
						
						session.createNativeQuery("update Inventory inv set inv.Item_Code=:ItemCode,inv.Item_ISBNCode=:ISBNCode,inv.Item_ShortDescription=:shortDes,inv.Item_Description=:desc,inv.Item_UOM_Code=:UOMCode,inv.Item_Type=:itemType,inv.Item_Published_By=:publishedBy,inv.item_Published_Code=:publishedCode,inv.Item_Edition_Number=:editionNumber,inv.Item_Price_Batch=:priceBatch,inv.Item_Cost_Price=:costPrice,inv.Item_Sell_Price=:sellPrice,inv.Item_Available_Quantity=:avlQty,inv.Item_Storage_Location=:storageLocation,inv.Item_Reorder_Level=:recorderLevel,inv.`Language`=:language,inv.Author=:author,inv.Min_OrderQty=:minOrderQty,inv.Max_OrderQty=:maxOrderQty,inv.Item_Category=:category,inv.Maximum_Discount=:maxDisc,inv.Is_Deleted=:isDeleted,inv.Last_Modified_By=:userName,inv.Last_Modified_Date=now() where inv.Item_ID=:itemID")
						.setParameter("ISBNCode", inventoryDetails.getItemISBNCode()).setParameter("shortDes", inventoryDetails.getItemShortDescription()).setParameter("desc", inventoryDetails.getItemDescription())
						.setParameter("UOMCode", inventoryDetails.getItemUOMCode()).setParameter("itemType", inventoryDetails.getItemType()).setParameter("publishedBy", inventoryDetails.getItemPublishedBy())
						.setParameter("publishedCode", inventoryDetails.getItemPublishedCode()).setParameter("editionNumber", inventoryDetails.getItemEditionNumber()).setParameter("priceBatch", inventoryDetails.getItemPriceBatch())
						.setParameter("costPrice", inventoryDetails.getItemCostPrice()).setParameter("sellPrice", inventoryDetails.getItemSellPrice()).setParameter("avlQty", inventoryDetails.getItemAvailableQuantity())
						.setParameter("storageLocation", inventoryDetails.getItemStorageLocation()).setParameter("recorderLevel", inventoryDetails.getItemReorderLevel())
						.setParameter("language", inventoryDetails.getLanguage()).setParameter("author", inventoryDetails.getAuthor()).setParameter("minOrderQty", inventoryDetails.getMinOrderQty()).setParameter("maxOrderQty", inventoryDetails.getMaxOrderQty())
						.setParameter("category", inventoryDetails.getItemCategory()).setParameter("maxDisc", inventoryDetails.getMaximumDiscount()).setParameter("isDeleted", inventoryDetails.getIsdeleted())
						.setParameter("ItemCode", inventoryDetails.getItemCode()).setParameter("itemID", inventoryDetails.getItemID()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
						saveStVo.setResponseMsg("Inventory Details Successfully Modified");
					}else{
						saveStVo.setResponseMsg("This Item Code is Already Existed");
					}
				}else {
					session.createNativeQuery("insert into inventory_history select * from Inventory as inv where inv.Item_ID=:itemID")
					.setParameter("itemID",inventoryDetails.getItemID()).executeUpdate();
					
					session.createNativeQuery("update Inventory inv set inv.Item_Code=:ItemCode,inv.Item_ISBNCode=:ISBNCode,inv.Item_ShortDescription=:shortDes,inv.Item_Description=:desc,inv.Item_UOM_Code=:UOMCode,inv.Item_Type=:itemType,inv.Item_Published_By=:publishedBy,inv.item_Published_Code=:publishedCode,inv.Item_Edition_Number=:editionNumber,inv.Item_Price_Batch=:priceBatch,inv.Item_Cost_Price=:costPrice,inv.Item_Sell_Price=:sellPrice,inv.Item_Available_Quantity=:avlQty,inv.Item_Storage_Location=:storageLocation,inv.Item_Reorder_Level=:recorderLevel,inv.`Language`=:language,inv.Author=:author,inv.Min_OrderQty=:minOrderQty,inv.Max_OrderQty=:maxOrderQty,inv.Item_Category=:category,inv.Maximum_Discount=:maxDisc,inv.Is_Deleted=:isDeleted,inv.Last_Modified_By=:userName,inv.Last_Modified_Date=now() where inv.Item_ID=:itemID")
					.setParameter("ISBNCode", inventoryDetails.getItemISBNCode()).setParameter("shortDes", inventoryDetails.getItemShortDescription()).setParameter("desc", inventoryDetails.getItemDescription())
					.setParameter("UOMCode", inventoryDetails.getItemUOMCode()).setParameter("itemType", inventoryDetails.getItemType()).setParameter("publishedBy", inventoryDetails.getItemPublishedBy())
					.setParameter("publishedCode", inventoryDetails.getItemPublishedCode()).setParameter("editionNumber", inventoryDetails.getItemEditionNumber()).setParameter("priceBatch", inventoryDetails.getItemPriceBatch())
					.setParameter("costPrice", inventoryDetails.getItemCostPrice()).setParameter("sellPrice", inventoryDetails.getItemSellPrice()).setParameter("avlQty", inventoryDetails.getItemAvailableQuantity())
					.setParameter("storageLocation", inventoryDetails.getItemStorageLocation()).setParameter("recorderLevel", inventoryDetails.getItemReorderLevel())
					.setParameter("language", inventoryDetails.getLanguage()).setParameter("author", inventoryDetails.getAuthor()).setParameter("minOrderQty", inventoryDetails.getMinOrderQty()).setParameter("maxOrderQty", inventoryDetails.getMaxOrderQty())
					.setParameter("category", inventoryDetails.getItemCategory()).setParameter("maxDisc", inventoryDetails.getMaximumDiscount()).setParameter("isDeleted", inventoryDetails.getIsdeleted())
					.setParameter("ItemCode", inventoryDetails.getItemCode()).setParameter("itemID", inventoryDetails.getItemID()).setParameter("userName", (String) userBean.getAttribute("userName")).executeUpdate();
					saveStVo.setResponseMsg("Inventory Details Successfully Modified");
				}
				
			}
			tx.commit();
			saveStVo.setValid(true);
			
		} catch (Exception e){
			e.printStackTrace();
			tx.rollback();
			saveStVo.setValid(false);
			saveStVo.setErrorMsg(e.getMessage());
			logger.error("Could not save sales transaction data : \n" + e.getMessage());
		}
		return saveStVo;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public InventoryVO getInventoryclosingStockData(HttpSession userBean) throws Exception {
		logger.info("inside get inventory closing stock data list");
		Session session = sessionFactory.openSession();
		InventoryVO closingStockVo = new InventoryVO();
		List<InventoryVO> inventoryClosingStockDataList = new ArrayList<InventoryVO>();
		try {
			inventoryClosingStockDataList = session.createNativeQuery(InventoryConstant.GET_INVENTORY_CLOSINGSTOCK_DATA)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
			closingStockVo.setInventoryClosingStockDataList(inventoryClosingStockDataList);
			inventoryClosingStockDataList = null;
			closingStockVo.setValid(true);
		} catch (Exception e){
			closingStockVo.setValid(false);
			closingStockVo.setErrorMsg(e.getMessage());
			logger.error("Could not get inventory closing stock data list : \n" + e.getMessage());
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
	@Override
	public InventoryVO saveInventoryClosingStockDetails(InventoryVO saveInventoryDetails,HttpSession userBean) throws Exception {
		logger.info("inside save sales transaction");
		Session session = sessionFactory.openSession(); 
		InventoryVO saveStVo = new InventoryVO();
		Transaction tx = session.beginTransaction();
		try {
			if(saveInventoryDetails.getInventoryClosingStockSaveData().size() > 0){
				for(Inventory saveData : saveInventoryDetails.getInventoryClosingStockSaveData()){
					session.createNativeQuery("insert into inventory_history select * from Inventory as inv where inv.Item_ID=:itemId")
					.setParameter("itemId",saveData.getItemID()).executeUpdate();
					
					session.createNativeQuery("update Inventory i set i.Item_Code=:itemCode,i.Item_Cost_Price=:costPrice,i.Item_Sell_Price=:sellPrice,i.Item_Available_Quantity=:availableQty,i.Maximum_Discount=:maxDis,i.Last_Modified_By='admin save',i.Last_Modified_Date=now() where i.Item_ID=:itemId ")
					.setParameter("itemId", saveData.getItemID()).setParameter("itemCode", saveData.getItemCode())
					.setParameter("costPrice", saveData.getItemCostPrice()).setParameter("sellPrice", saveData.getItemSellPrice())
					.setParameter("availableQty", saveData.getItemAvailableQuantity()).setParameter("maxDis", saveData.getMaximumDiscount())
					.executeUpdate();
				}
			}
			tx.commit();
			saveStVo.setValid(true);
			
		} catch (Exception e){
			e.printStackTrace();
			tx.rollback();
			saveStVo.setValid(false);
			saveStVo.setErrorMsg(e.getMessage());
			logger.error("Could not save sales transaction data : \n" + e.getMessage());
		}
		return saveStVo;
	}

	/*
	 * @Override public InventoryVO inactiveInventoryDetails(String itemID,
	 * HttpSession userBean) throws Exception {
	 * logger.info("inside delete sales transaction"); Session session =
	 * sessionFactory.openSession(); InventoryVO deleteStVo = new InventoryVO(); try
	 * { session.
	 * createSQLQuery("update inventory i set i.Is_Deleted = 'Y',i.Last_Modified_By='admin save',i.Last_Modified_Date=now() where i.Item_ID=:itemID"
	 * ) .setParameter("itemID", itemID).executeUpdate(); deleteStVo.setValid(true);
	 * } catch (Exception e){ e.printStackTrace(); deleteStVo.setValid(false);
	 * deleteStVo.setErrorMsg(e.getMessage());
	 * logger.error("Could not delete sales transaction data : \n" +
	 * e.getMessage()); } return deleteStVo; }
	 */
	
	@Override
	@SuppressWarnings("unchecked")
	public InventoryVO getPublisherDetails(HttpSession userBean) throws Exception {
		logger.info("inside get Vendor Details");
		Session session = sessionFactory.openSession();
		InventoryVO companyDetailsVo = new InventoryVO();
		List<Publisher> vendorDetails = new ArrayList<Publisher>();
		try {
			vendorDetails = session.createNativeQuery(InventoryConstant.GET_VENDOR_DETAILS)
					.setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Publisher.class)).list();
			companyDetailsVo.setVendorDetails(vendorDetails);
			vendorDetails = null;
			companyDetailsVo.setValid(true);
		} catch (Exception e){
			companyDetailsVo.setValid(false);
			companyDetailsVo.setErrorMsg(e.getMessage());
			logger.error("Could not get Vendor Details : \n" + e.getMessage());
		}
		return companyDetailsVo;
	}
	
	@Override
	public InventoryVO saveVendorDetails(InventoryVO saveVendorDetails,HttpSession userBean) throws Exception {
		logger.info("inside save sales transaction");
		Session session = sessionFactory.openSession(); 
		InventoryVO saveStVo = new InventoryVO();
		Transaction tx = session.beginTransaction();
		try {
			Publisher saveData = saveVendorDetails.getSaveVendorDetails().get(0);
			
			BigInteger  pubCodeCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*) from publisher pub where pub.Publisher_Code=:publisherCode")
					.setParameter("publisherCode", saveData.getPublisherCode()).uniqueResult());
			
			if(saveData.getPublisherID() == 0){
				if(pubCodeCount.intValue() == 0){
					saveData.setLastModifiedDate(new Date());
					saveData.setCompanyCode("001");
					session.save(saveData);
					saveStVo.setResponseMsg("Publisher details successfully saved");
				}else{
					saveStVo.setResponseMsg(saveData.getPublisherCode()+" : Publisher Code Already Exist");
				}
			}else{
				/*session.createNativeQuery("insert into inventory_history select * from Inventory as inv where inv.Item_ID=:itemId")
				.setParameter("itemId",saveData.getItemID()).executeUpdate();*/
				Integer  publisherID = 0;
				if(pubCodeCount.intValue() == 1){
					publisherID = com.app.avg.utility.SystemUtils.intVal(session.createNativeQuery("select pub.Publisher_ID from publisher pub where pub.Publisher_Code=:publisherCode")
							.setParameter("publisherCode", saveData.getPublisherCode()).uniqueResult());
				}
				if(pubCodeCount.intValue() >= 1){
					if(publisherID == saveData.getPublisherID()){
						session.createNativeQuery("update publisher p set p.Publisher_Code=:publisherCode,p.Publisher_Name=:pulisherName,p.Publisher_Address_Line1=:address1,p.Publisher_Address_Line2=:address2,p.Publisher_Address_Line3=:address3,p.Publisher_City=:city,p.Publisher_State=:state,p.Publisher_ZipCode=:pinCode,p.PublisherContact_Email=:email,p.Publisher_Contact_Phone=:phone,p.Is_deleted=:pulisherStatus,p.ContactPerson=:contactPerson,p.IFSCCode=:ifscCode,p.AccountNumber=:accountNumber,p.BankName=:bankName,p.BeneficiaryName=:beneficiaryName,p.ChequesPayableTo=:chequesPayableTo,p.Last_Modified_By=:userName,p.Last_Modified_Date=now() where p.Publisher_ID=:publisherId")
						.setParameter("publisherId", saveData.getPublisherID()).setParameter("publisherCode", saveData.getPublisherCode()).setParameter("pulisherName", saveData.getPublisherName())
						.setParameter("address1", saveData.getPublisherAddressLine1()).setParameter("address2", saveData.getPublisherAddressLine2()).setParameter("address3", saveData.getPublisherAddressLine3())
						.setParameter("city", saveData.getPublisherCity()).setParameter("state", saveData.getPublisherState()).setParameter("pinCode", saveData.getPublisherZipCode())
						.setParameter("phone", saveData.getPublisherContactPhone()).setParameter("email", saveData.getPublisherContactEmail()).setParameter("userName", (String) userBean.getAttribute("userName"))
						.setParameter("contactPerson", saveData.getContactPerson()).setParameter("pulisherStatus", saveData.getIsDeleted()).setParameter("ifscCode", saveData.getIfscCode()).setParameter("accountNumber", saveData.getAccountNumber())
						.setParameter("bankName", saveData.getBankName()).setParameter("beneficiaryName", saveData.getBeneficiaryName()).setParameter("chequesPayableTo", saveData.getChequesPayableTo()).executeUpdate();
						saveStVo.setResponseMsg("Publisher details successfully Modified");
					}else{
						saveStVo.setResponseMsg(saveData.getPublisherCode()+" : Publisher Code Already Exist");
					}
				}else{
					session.createNativeQuery("update publisher p set p.Publisher_Code=:publisherCode,p.Publisher_Name=:pulisherName,p.Publisher_Address_Line1=:address1,p.Publisher_Address_Line2=:address2,p.Publisher_Address_Line3=:address3,p.Publisher_City=:city,p.Publisher_State=:state,p.Publisher_ZipCode=:pinCode,p.PublisherContact_Email=:email,p.Publisher_Contact_Phone=:phone,p.Is_deleted=:pulisherStatus,p.ContactPerson=:contactPerson,p.IFSCCode=:ifscCode,p.AccountNumber=:accountNumber,p.BankName=:bankName,p.BeneficiaryName=:beneficiaryName,p.ChequesPayableTo=:chequesPayableTo,p.Last_Modified_By=:userName,p.Last_Modified_Date=now() where p.Publisher_ID=:publisherId")
					.setParameter("publisherId", saveData.getPublisherID()).setParameter("publisherCode", saveData.getPublisherCode()).setParameter("pulisherName", saveData.getPublisherName())
					.setParameter("address1", saveData.getPublisherAddressLine1()).setParameter("address2", saveData.getPublisherAddressLine2()).setParameter("address3", saveData.getPublisherAddressLine3())
					.setParameter("city", saveData.getPublisherCity()).setParameter("state", saveData.getPublisherState()).setParameter("pinCode", saveData.getPublisherZipCode())
					.setParameter("phone", saveData.getPublisherContactPhone()).setParameter("email", saveData.getPublisherContactEmail()).setParameter("userName", (String) userBean.getAttribute("userName"))
					.setParameter("contactPerson", saveData.getContactPerson()).setParameter("pulisherStatus", saveData.getIsDeleted()).setParameter("ifscCode", saveData.getIfscCode()).setParameter("accountNumber", saveData.getAccountNumber())
					.setParameter("bankName", saveData.getBankName()).setParameter("beneficiaryName", saveData.getBeneficiaryName()).setParameter("chequesPayableTo", saveData.getChequesPayableTo()).executeUpdate();
					saveStVo.setResponseMsg("Publisher details successfully Modified");
				}
			}
			tx.commit();
			saveStVo.setValid(true);
			
		} catch (Exception e){
			e.printStackTrace();
			tx.rollback();
			saveStVo.setValid(false);
			saveStVo.setErrorMsg(e.getMessage());
			logger.error("Could not save sales transaction data : \n" + e.getMessage());
		}
		return saveStVo;
	}
}
