package com.app.avg.inventory.dao.constant;

public interface InventoryConstant {

	String GET_INVENTORY_DETAILS = "select inv.Item_ID as itemID,inv.Item_Code as itemCode,inv.Item_ISBNCode as itemISBNCode,inv.Item_ShortDescription as itemShortDescription,ifnull(inv.Item_Description,'') as itemDescription,inv.Item_UOM_Code as itemUOMCode,inv.Item_Type as itemType,inv.Item_Published_By as itemPublishedById,inv.item_Published_Code as itemPublishedCode,inv.Item_Edition_Number as itemEditionNumber,inv.Item_Price_Batch as itemPriceBatch,ifnull(inv.Item_Cost_Price,0) as itemCostPrice,ifnull(inv.Item_Sell_Price,0) as itemSellPrice,inv.Item_Available_Quantity as itemAvailableQuantity,inv.Item_Storage_Location as itemStorageLocation,inv.Item_Reorder_Level as itemReorderLevel,ifnull(pup.Publisher_Name,'') as itemPublishedBy,inv.`Language` as language,inv.Author as author,inv.Item_Category as itemCategory,inv.Maximum_Discount as maximumDiscount,inv.Min_OrderQty as minOrderQty,inv.Max_OrderQty as maxOrderQty,inv.Is_Deleted as isdeleted from Inventory as inv left join Publisher as pup on pup.Company_Code=inv.Company_Code and inv.Item_Published_By=pup.Publisher_ID";
	
	String GET_PUBLISHER_DETAILS = "select distinct inv.Item_Published_By as itemPublishedBy,pup.Publisher_Name as publisherName from Inventory as inv,Publisher as pup where inv.Item_Published_By=pup.Publisher_ID";
	
	String GET_ITEM_TYPE = "select md.MetaData_ID as metadataId,md.MetaData_Name as metadataName from Metadata as md where md.MetaData_Type='ItemType' and md.Is_Deleted<>'Y'";
	
	String GET_UOM_CODE = "select md.MetaData_ID as metadataId,md.MetaData_Name as metadataName from Metadata as md where md.MetaData_Type='UOMCode' and md.Is_Deleted<>'Y'";
	
	String GET_LANGUAGE = "select md.MetaData_ID as metadataId,md.MetaData_Name as metadataName from Metadata as md where md.MetaData_Type='Language' and md.Is_Deleted<>'Y'";
	
	String GET_INVENTORY_CLOSINGSTOCK_DATA = "SELECT i.Item_ID as itemID,i.Item_Code as itemCode,i.Item_Description as itemDescription,ifnull(i.Item_Published_By,'') as itemPublishedBy,ifnull(p.Publisher_Name,'') as publisherName,i.Item_Cost_Price as itemCostPrice,i.Item_Sell_Price as itemSellPrice,ifnull(i.Maximum_Discount,'') as maximunDiscountStr,i.Item_Available_Quantity as itemAvailableQuantity from Inventory i left join Publisher p on p.Company_Code=i.Company_Code and p.Publisher_ID=i.Item_Published_By and p.Is_deleted<>'Y' where i.Company_Code='001' order by i.Item_Description,i.Item_Published_By ";
	
	String GET_VENDOR_DETAILS = "select ifnull(p.Publisher_Code,'') as publisherCode,p.Publisher_ID as publisherID,ifnull(p.Publisher_Name,'') as publisherName,ifnull(p.Publisher_Address_Line1,'') as publisherAddressLine1,ifnull(p.Publisher_Address_Line2,'') as publisherAddressLine2,ifnull(p.Publisher_Address_Line3,'') as publisherAddressLine3,ifnull(p.Publisher_City,'') as publisherCity,ifnull(p.Publisher_State,'') as publisherState,ifnull(p.Publisher_ZipCode,'') as publisherZipCode,ifnull(p.PublisherContact_Email,'') as publisherContactEmail,ifnull(p.Publisher_Contact_Phone,'') as publisherContactPhone,p.ContactPerson as contactPerson,p.IFSCCode as ifscCode,p.AccountNumber as accountNumber,p.BankName as bankName,p.BeneficiaryName as beneficiaryName,p.ChequesPayableTo as chequesPayableTo,p.Is_deleted as isDeleted from Publisher as p order by p.Publisher_Code";
}
