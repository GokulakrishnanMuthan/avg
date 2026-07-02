package com.app.avg.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@SuppressWarnings("serial")
@Entity
@Table(name="Inventory")
public class Inventory  implements Serializable, Cloneable {

	public static String TYPE = Inventory.class.getName();
	
	@Id
	@Column(name = "Company_Code")
	private String companyCode = "";
	
	@Id
	@Column(name = "Item_ID")
	private int itemID = 0;
	
	@Column(name = "Item_Code")
	private String itemCode = "";
	
	@Column(name = "Item_ISBNCode")
	private String itemISBNCode = "";
	
	@Column(name = "Item_ShortDescription")
	private String itemShortDescription = "";
	
	@Column(name = "Item_Description")
	private String itemDescription = "";
	
	@Column(name = "Item_UOM_Code")
	private String itemUOMCode = "";
	
	@Column(name = "Item_Type")
	private String itemType = "";
	
	@Column(name = "Item_Published_By")
	private String itemPublishedBy = "";
	
	@Column(name = "item_Published_Code")
	private String itemPublishedCode = "";
	
	@Column(name = "Item_Edition_Number")
	private String itemEditionNumber = "";
	
	@Column(name = "Item_Price_Batch")
	private String itemPriceBatch = "";
	
	@Column(name = "Item_Cost_Price")
	private BigDecimal itemCostPrice ;
	
	@Column(name = "Item_Sell_Price")
	private BigDecimal itemSellPrice ;
	
	@Column(name = "Item_Available_Quantity")
	private int itemAvailableQuantity = 0;
	
	@Column(name = "Item_Storage_Location")
	private String itemStorageLocation = "";
	
	@Column(name = "Item_Reorder_Level")
	private String itemReorderLevel = "";
	
	@Column(name = "Language")
	private String language = "";
	
	@Column(name = "Author")
	private String author = "";
	
	@Column(name = "Item_Category")
	private String itemCategory = "";
	
	@Column(name = "Maximum_Discount")
	private BigDecimal maximumDiscount ;
	
	@Column(name = "Min_OrderQty")
	private String minOrderQty ;
	
	@Column(name = "Max_OrderQty")
	private String maxOrderQty ;
	
	@Column(name = "Is_deleted")
    private String isdeleted = "";
	
	@Column(name = "Last_Modified_By")
	private String lastModifiedBy = "";
	
	@Column(name = "Last_Modified_Date")
	private Date lastModifiedDate ;
	
	@Transient
	private String publisherName;
	
	@Transient
	private String itemPublishedById = "";
	
	@Transient
	private String languageName = "";
	
	@Transient
	private String maximunDiscountStr = "";
	
	@Transient
	private int receivingQty = 0;

	@Transient
	private String puchaseId = "";
	
	@Transient
	private int orderQty = 0;
	
	@Transient
	private String grnDateStr;

	/**
	 * @return the tYPE
	 */
	public static String getTYPE() {
		return TYPE;
	}

	/**
	 * @param tYPE the tYPE to set
	 */
	public static void setTYPE(String tYPE) {
		TYPE = tYPE;
	}

	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}

	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	/**
	 * @return the itemID
	 */
	public int getItemID() {
		return itemID;
	}

	/**
	 * @param itemID the itemID to set
	 */
	public void setItemID(int itemID) {
		this.itemID = itemID;
	}

	/**
	 * @return the itemCode
	 */
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * @param itemCode the itemCode to set
	 */
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	/**
	 * @return the itemISBNCode
	 */
	public String getItemISBNCode() {
		return itemISBNCode;
	}

	/**
	 * @param itemISBNCode the itemISBNCode to set
	 */
	public void setItemISBNCode(String itemISBNCode) {
		this.itemISBNCode = itemISBNCode;
	}

	/**
	 * @return the itemShortDescription
	 */
	public String getItemShortDescription() {
		return itemShortDescription;
	}

	/**
	 * @param itemShortDescription the itemShortDescription to set
	 */
	public void setItemShortDescription(String itemShortDescription) {
		this.itemShortDescription = itemShortDescription;
	}

	/**
	 * @return the itemDescription
	 */
	public String getItemDescription() {
		return itemDescription;
	}

	/**
	 * @param itemDescription the itemDescription to set
	 */
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}

	/**
	 * @return the itemUOMCode
	 */
	public String getItemUOMCode() {
		return itemUOMCode;
	}

	/**
	 * @param itemUOMCode the itemUOMCode to set
	 */
	public void setItemUOMCode(String itemUOMCode) {
		this.itemUOMCode = itemUOMCode;
	}

	/**
	 * @return the itemType
	 */
	public String getItemType() {
		return itemType;
	}

	/**
	 * @param itemType the itemType to set
	 */
	public void setItemType(String itemType) {
		this.itemType = itemType;
	}

	/**
	 * @return the itemPublishedBy
	 */
	public String getItemPublishedBy() {
		return itemPublishedBy;
	}

	/**
	 * @param itemPublishedBy the itemPublishedBy to set
	 */
	public void setItemPublishedBy(String itemPublishedBy) {
		this.itemPublishedBy = itemPublishedBy;
	}

	/**
	 * @return the itemPublishedCode
	 */
	public String getItemPublishedCode() {
		return itemPublishedCode;
	}

	/**
	 * @param itemPublishedCode the itemPublishedCode to set
	 */
	public void setItemPublishedCode(String itemPublishedCode) {
		this.itemPublishedCode = itemPublishedCode;
	}

	/**
	 * @return the itemEditionNumber
	 */
	public String getItemEditionNumber() {
		return itemEditionNumber;
	}

	/**
	 * @param itemEditionNumber the itemEditionNumber to set
	 */
	public void setItemEditionNumber(String itemEditionNumber) {
		this.itemEditionNumber = itemEditionNumber;
	}

	/**
	 * @return the itemPriceBatch
	 */
	public String getItemPriceBatch() {
		return itemPriceBatch;
	}

	/**
	 * @param itemPriceBatch the itemPriceBatch to set
	 */
	public void setItemPriceBatch(String itemPriceBatch) {
		this.itemPriceBatch = itemPriceBatch;
	}

	/**
	 * @return the itemCostPrice
	 */
	public BigDecimal getItemCostPrice() {
		return itemCostPrice;
	}

	/**
	 * @param itemCostPrice the itemCostPrice to set
	 */
	public void setItemCostPrice(BigDecimal itemCostPrice) {
		this.itemCostPrice = itemCostPrice;
	}

	/**
	 * @return the itemSellPrice
	 */
	public BigDecimal getItemSellPrice() {
		return itemSellPrice;
	}

	/**
	 * @param itemSellPrice the itemSellPrice to set
	 */
	public void setItemSellPrice(BigDecimal itemSellPrice) {
		this.itemSellPrice = itemSellPrice;
	}

	/**
	 * @return the itemAvailableQuantity
	 */
	public int getItemAvailableQuantity() {
		return itemAvailableQuantity;
	}

	/**
	 * @param itemAvailableQuantity the itemAvailableQuantity to set
	 */
	public void setItemAvailableQuantity(int itemAvailableQuantity) {
		this.itemAvailableQuantity = itemAvailableQuantity;
	}

	/**
	 * @return the itemStorageLocation
	 */
	public String getItemStorageLocation() {
		return itemStorageLocation;
	}

	/**
	 * @param itemStorageLocation the itemStorageLocation to set
	 */
	public void setItemStorageLocation(String itemStorageLocation) {
		this.itemStorageLocation = itemStorageLocation;
	}

	/**
	 * @return the itemReorderLevel
	 */
	public String getItemReorderLevel() {
		return itemReorderLevel;
	}

	/**
	 * @param itemReorderLevel the itemReorderLevel to set
	 */
	public void setItemReorderLevel(String itemReorderLevel) {
		this.itemReorderLevel = itemReorderLevel;
	}

	/**
	 * @return the language
	 */
	public String getLanguage() {
		return language;
	}

	/**
	 * @param language the language to set
	 */
	public void setLanguage(String language) {
		this.language = language;
	}

	/**
	 * @return the author
	 */
	public String getAuthor() {
		return author;
	}

	/**
	 * @param author the author to set
	 */
	public void setAuthor(String author) {
		this.author = author;
	}

	/**
	 * @return the itemCategory
	 */
	public String getItemCategory() {
		return itemCategory;
	}

	/**
	 * @param itemCategory the itemCategory to set
	 */
	public void setItemCategory(String itemCategory) {
		this.itemCategory = itemCategory;
	}

	/**
	 * @return the maximumDiscount
	 */
	public BigDecimal getMaximumDiscount() {
		return maximumDiscount;
	}

	/**
	 * @param maximumDiscount the maximumDiscount to set
	 */
	public void setMaximumDiscount(BigDecimal maximumDiscount) {
		this.maximumDiscount = maximumDiscount;
	}

	/**
	 * @return the minOrderQty
	 */
	public String getMinOrderQty() {
		return minOrderQty;
	}

	/**
	 * @param minOrderQty the minOrderQty to set
	 */
	public void setMinOrderQty(String minOrderQty) {
		this.minOrderQty = minOrderQty;
	}

	/**
	 * @return the maxOrderQty
	 */
	public String getMaxOrderQty() {
		return maxOrderQty;
	}

	/**
	 * @param maxOrderQty the maxOrderQty to set
	 */
	public void setMaxOrderQty(String maxOrderQty) {
		this.maxOrderQty = maxOrderQty;
	}

	/**
	 * @return the isdeleted
	 */
	public String getIsdeleted() {
		return isdeleted;
	}

	/**
	 * @param isdeleted the isdeleted to set
	 */
	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

	/**
	 * @return the lastModifiedBy
	 */
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	/**
	 * @param lastModifiedBy the lastModifiedBy to set
	 */
	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	/**
	 * @return the lastModifiedDate
	 */
	public Date getLastModifiedDate() {
		return lastModifiedDate;
	}

	/**
	 * @param lastModifiedDate the lastModifiedDate to set
	 */
	public void setLastModifiedDate(Date lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}

	/**
	 * @return the publisherName
	 */
	public String getPublisherName() {
		return publisherName;
	}

	/**
	 * @param publisherName the publisherName to set
	 */
	public void setPublisherName(String publisherName) {
		this.publisherName = publisherName;
	}

	/**
	 * @return the itemPublishedById
	 */
	public String getItemPublishedById() {
		return itemPublishedById;
	}

	/**
	 * @param itemPublishedById the itemPublishedById to set
	 */
	public void setItemPublishedById(String itemPublishedById) {
		this.itemPublishedById = itemPublishedById;
	}

	/**
	 * @return the languageName
	 */
	public String getLanguageName() {
		return languageName;
	}

	/**
	 * @param languageName the languageName to set
	 */
	public void setLanguageName(String languageName) {
		this.languageName = languageName;
	}

	/**
	 * @return the maximunDiscountStr
	 */
	public String getMaximunDiscountStr() {
		return maximunDiscountStr;
	}

	/**
	 * @param maximunDiscountStr the maximunDiscountStr to set
	 */
	public void setMaximunDiscountStr(String maximunDiscountStr) {
		this.maximunDiscountStr = maximunDiscountStr;
	}

	/**
	 * @return the receivingQty
	 */
	public int getReceivingQty() {
		return receivingQty;
	}

	/**
	 * @param receivingQty the receivingQty to set
	 */
	public void setReceivingQty(int receivingQty) {
		this.receivingQty = receivingQty;
	}

	/**
	 * @return the puchaseId
	 */
	public String getPuchaseId() {
		return puchaseId;
	}

	/**
	 * @param puchaseId the puchaseId to set
	 */
	public void setPuchaseId(String puchaseId) {
		this.puchaseId = puchaseId;
	}

	/**
	 * @return the orderQty
	 */
	public int getOrderQty() {
		return orderQty;
	}

	/**
	 * @param orderQty the orderQty to set
	 */
	public void setOrderQty(int orderQty) {
		this.orderQty = orderQty;
	}

	/**
	 * @return the grnDateStr
	 */
	public String getGrnDateStr() {
		return grnDateStr;
	}

	/**
	 * @param grnDateStr the grnDateStr to set
	 */
	public void setGrnDateStr(String grnDateStr) {
		this.grnDateStr = grnDateStr;
	}
	
}