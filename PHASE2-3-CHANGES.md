# AVG Spring Boot Migration - Java diff (Phases 2-3)

Baseline = source after Phase 1 (from `src_java_legacy_phase1_20260701.zip`).
Generated with `fc.exe /n` (Windows file compare). `NEW` files are shown as additions only.

## com\app\avg\common\EmailConfig.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\COMMON\EmailConfig.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\COMMON\EMAILCONFIG.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\COMMON\EmailConfig.java
   11:  
   12:  import javax.activation.DataSource;
   13:  import javax.mail.Authenticator;
   14:  import javax.mail.Message;
   15:  import javax.mail.Multipart;
   16:  import javax.mail.PasswordAuthentication;
   17:  import javax.mail.Session;
   18:  import javax.mail.Transport;
   19:  import javax.mail.internet.InternetAddress;
   20:  import javax.mail.internet.MimeBodyPart;
   21:  import javax.mail.internet.MimeMessage;
   22:  import javax.mail.internet.MimeMultipart;
   23:  import javax.servlet.http.HttpServletRequest;
   24:  import javax.servlet.http.HttpSession;
   25:  
   26:  import org.hibernate.transform.Transformers;
   27:  
   28:  import javax.activation.*;
   29:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\COMMON\EMAILCONFIG.JAVA
   11:  
   12:  import jakarta.activation.DataSource;
   13:  import jakarta.mail.Authenticator;
   14:  import jakarta.mail.Message;
   15:  import jakarta.mail.Multipart;
   16:  import jakarta.mail.PasswordAuthentication;
   17:  import jakarta.mail.Session;
   18:  import jakarta.mail.Transport;
   19:  import jakarta.mail.internet.InternetAddress;
   20:  import jakarta.mail.internet.MimeBodyPart;
   21:  import jakarta.mail.internet.MimeMessage;
   22:  import jakarta.mail.internet.MimeMultipart;
   23:  import jakarta.servlet.http.HttpServletRequest;
   24:  import jakarta.servlet.http.HttpSession;
   25:  
   26:  
   27:  
   28:  import jakarta.activation.*;
   29:  
*****

```

## com\app\avg\config\PersistenceConfig.java  (NEW FILE)
```
Entirely new file added in this migration.
```

## com\app\avg\entity\AVG_GRN.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\AVG_GRN.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\AVG_GRN.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\AVG_GRN.java
    6:  
    7:  import javax.persistence.Column;
    8:  import javax.persistence.Entity;
    9:  import javax.persistence.Id;
   10:  import javax.persistence.Table;
   11:  import javax.persistence.Transient;
   12:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\AVG_GRN.JAVA
    6:  
    7:  import jakarta.persistence.Column;
    8:  import jakarta.persistence.Entity;
    9:  import jakarta.persistence.Id;
   10:  import jakarta.persistence.Table;
   11:  import jakarta.persistence.Transient;
   12:  
*****

```

## com\app\avg\entity\CompanyDetails.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\CompanyDetails.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\COMPANYDETAILS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\CompanyDetails.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\COMPANYDETAILS.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  
*****

```

## com\app\avg\entity\CustomerDetails.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\CustomerDetails.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\CUSTOMERDETAILS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\CustomerDetails.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  import javax.persistence.Transient;
   11:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\CUSTOMERDETAILS.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  import jakarta.persistence.Transient;
   11:  
*****

```

## com\app\avg\entity\EmailNotification.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\EmailNotification.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\EMAILNOTIFICATION.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\EmailNotification.java
    4:  
    5:  import javax.persistence.Column;
    6:  import javax.persistence.Entity;
    7:  import javax.persistence.Id;
    8:  import javax.persistence.Table;
    9:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\EMAILNOTIFICATION.JAVA
    4:  
    5:  import jakarta.persistence.Column;
    6:  import jakarta.persistence.Entity;
    7:  import jakarta.persistence.Id;
    8:  import jakarta.persistence.Table;
    9:  
*****

```

## com\app\avg\entity\Inventory.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Inventory.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\INVENTORY.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Inventory.java
    6:  
    7:  import javax.persistence.Column;
    8:  import javax.persistence.Entity;
    9:  import javax.persistence.Id;
   10:  import javax.persistence.Table;
   11:  import javax.persistence.Transient;
   12:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\INVENTORY.JAVA
    6:  
    7:  import jakarta.persistence.Column;
    8:  import jakarta.persistence.Entity;
    9:  import jakarta.persistence.Id;
   10:  import jakarta.persistence.Table;
   11:  import jakarta.persistence.Transient;
   12:  
*****

```

## com\app\avg\entity\Metadata.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Metadata.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\METADATA.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Metadata.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\METADATA.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  
*****

```

## com\app\avg\entity\Publisher.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Publisher.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PUBLISHER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Publisher.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  import javax.persistence.Transient;
   11:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PUBLISHER.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  import jakarta.persistence.Transient;
   11:  
*****

```

## com\app\avg\entity\PurchaseTransactionDetails.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\PurchaseTransactionDetails.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PURCHASETRANSACTIONDETAILS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\PurchaseTransactionDetails.java
    6:  
    7:  import javax.persistence.Column;
    8:  import javax.persistence.Entity;
    9:  import javax.persistence.Id;
   10:  import javax.persistence.Table;
   11:  import javax.persistence.Transient;
   12:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PURCHASETRANSACTIONDETAILS.JAVA
    6:  
    7:  import jakarta.persistence.Column;
    8:  import jakarta.persistence.Entity;
    9:  import jakarta.persistence.Id;
   10:  import jakarta.persistence.Table;
   11:  import jakarta.persistence.Transient;
   12:  
*****

```

## com\app\avg\entity\PurchaseTransactionHeader.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\PurchaseTransactionHeader.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PURCHASETRANSACTIONHEADER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\PurchaseTransactionHeader.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  import javax.persistence.Transient;
   11:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PURCHASETRANSACTIONHEADER.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  import jakarta.persistence.Transient;
   11:  
*****

```

## com\app\avg\entity\PurchaseTransactionVendorDetails.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\PurchaseTransactionVendorDetails.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PURCHASETRANSACTIONVENDORDETAILS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\PurchaseTransactionVendorDetails.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  import javax.persistence.Transient;
   11:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\PURCHASETRANSACTIONVENDORDETAILS.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  import jakarta.persistence.Transient;
   11:  
*****

```

## com\app\avg\entity\SalesTransactionDetails.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\SalesTransactionDetails.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\SALESTRANSACTIONDETAILS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\SalesTransactionDetails.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  import javax.persistence.Transient;
   11:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\SALESTRANSACTIONDETAILS.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  import jakarta.persistence.Transient;
   11:  
*****

```

## com\app\avg\entity\SalesTransactionHeader.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\SalesTransactionHeader.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\SALESTRANSACTIONHEADER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\SalesTransactionHeader.java
    5:  
    6:  import javax.persistence.Column;
    7:  import javax.persistence.Entity;
    8:  import javax.persistence.Id;
    9:  import javax.persistence.Table;
   10:  import javax.persistence.Transient;
   11:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\SALESTRANSACTIONHEADER.JAVA
    5:  
    6:  import jakarta.persistence.Column;
    7:  import jakarta.persistence.Entity;
    8:  import jakarta.persistence.Id;
    9:  import jakarta.persistence.Table;
   10:  import jakarta.persistence.Transient;
   11:  
*****

```

## com\app\avg\entity\Users.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Users.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\USERS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\ENTITY\Users.java
    4:  
    5:  import javax.persistence.Column;
    6:  import javax.persistence.Entity;
    7:  import javax.persistence.Id;
    8:  import javax.persistence.Table;
    9:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\ENTITY\USERS.JAVA
    4:  
    5:  import jakarta.persistence.Column;
    6:  import jakarta.persistence.Entity;
    7:  import jakarta.persistence.Id;
    8:  import jakarta.persistence.Table;
    9:  
*****

```

## com\app\avg\inventory\controller\InventoryController.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\CONTROLLER\InventoryController.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\CONTROLLER\INVENTORYCONTROLLER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\CONTROLLER\InventoryController.java
    4:  
    5:  import javax.servlet.http.HttpServletRequest;
    6:  import javax.servlet.http.HttpSession;
    7:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\CONTROLLER\INVENTORYCONTROLLER.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpServletRequest;
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

```

## com\app\avg\inventory\dao\impl\InventoryDaoImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
   19:  
   20:  import javax.servlet.http.HttpSession;
   21:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
   19:  
   20:  import jakarta.servlet.http.HttpSession;
   21:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
   25:  import org.hibernate.Transaction;
   26:  import org.hibernate.transform.Transformers;
   27:  import org.springframework.beans.factory.annotation.Autowired;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
   25:  import org.hibernate.Transaction;
   26:  
   27:  import org.springframework.beans.factory.annotation.Autowired;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
   52:  import net.sf.jasperreports.engine.export.JRTextExporter;
   53:  import net.sf.jasperreports.engine.export.JRTextExporterParameter;
   54:  import org.apache.commons.io.output.ByteArrayOutputStream;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
   52:  import net.sf.jasperreports.engine.export.JRTextExporter;
   53:  import org.apache.commons.io.output.ByteArrayOutputStream;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
   56:  
   57:  @Repository
   58:  @Transactional
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
   55:  
   56:  @Repository("inventoryDao")
   57:  @Transactional
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
   95:                  try {
   96:                          inventoryDetails = session.createSQLQuery(InventoryConstant.GET_INVENTORY_DETAILS)
   97:                                          .setResultTransformer(Transformers.aliasToBean(Inventory.class)).list();
   98:                          
   99:                          publisherDetails = session.createSQLQuery(InventoryConstant.GET_PUBLISHER_DETAILS)
  100:                                          .setResultTransformer(Transformers.aliasToBean(Inventory.class)).list();
  101:                          
  102:                          itemTypeList = session.createSQLQuery(InventoryConstant.GET_ITEM_TYPE)
  103:                                          .setResultTransformer(Transformers.aliasToBean(Metadata.class)).list();
  104:                          
  105:                          UOMList = session.createSQLQuery(InventoryConstant.GET_UOM_CODE)
  106:                                          .setResultTransformer(Transformers.aliasToBean(Metadata.class)).list();
  107:                          
  108:                          languageList = session.createSQLQuery(InventoryConstant.GET_LANGUAGE)
  109:                                          .setResultTransformer(Transformers.aliasToBean(Metadata.class)).list();
  110:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
   94:                  try {
   95:                          inventoryDetails = session.createNativeQuery(InventoryConstant.GET_INVENTORY_DETAILS)
   96:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class))
   97:  .list();
   98:                          
   99:                          publisherDetails = session.createNativeQuery(InventoryConstant.GET_PUBLISHER_DETAILS)
  100:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class))
  101:  .list();
  102:                          
  103:                          itemTypeList = session.createNativeQuery(InventoryConstant.GET_ITEM_TYPE)
  104:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).
  105:  list();
  106:                          
  107:                          UOMList = session.createNativeQuery(InventoryConstant.GET_UOM_CODE)
  108:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).
  109:  list();
  110:                          
  111:                          languageList = session.createNativeQuery(InventoryConstant.GET_LANGUAGE)
  112:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).
  113:  list();
  114:                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  144:                          Inventory inventoryDetails = saveInventoryDetails.getSaveInventoryDetails().get(0);
  145:                          BigInteger itemCode = (BigInteger) session.createSQLQuery("select count(*) from Inventory inv where inv
  146:  .Item_Code=:itemCode")
  147:                                          .setParameter("itemCode", inventoryDetails.getItemCode()).uniqueResult();
  148:                          if(inventoryDetails.getItemID() == 0){
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  148:                          Inventory inventoryDetails = saveInventoryDetails.getSaveInventoryDetails().get(0);
  149:                          BigInteger itemCode = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select count(*)
  150:   from Inventory inv where inv.Item_Code=:itemCode")
  151:                                          .setParameter("itemCode", inventoryDetails.getItemCode()).uniqueResult());
  152:                          if(inventoryDetails.getItemID() == 0){
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  161:                                  if(!inventoryDetails.getItemCode().equalsIgnoreCase("")) {
  162:                                          itemID = (Integer) session.createSQLQuery("select inv.Item_ID from Inventory inv where 
  163:  inv.Item_Code=:itemCode")
  164:                                                          .setParameter("itemCode", inventoryDetails.getItemCode()).uniqueResult(
  165:  );
  166:                                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  165:                                  if(!inventoryDetails.getItemCode().equalsIgnoreCase("")) {
  166:                                          itemID = com.app.avg.utility.SystemUtils.intVal(session.createNativeQuery("select inv.I
  167:  tem_ID from Inventory inv where inv.Item_Code=:itemCode")
  168:                                                          .setParameter("itemCode", inventoryDetails.getItemCode()).uniqueResult(
  169:  ));
  170:                                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  171:                                                  
  172:                                                  session.createSQLQuery("insert into inventory_history select * from Inventory a
  173:  s inv where inv.Item_ID=:itemID")
  174:                                                  .setParameter("itemID",inventoryDetails.getItemID()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  175:                                                  
  176:                                                  session.createNativeQuery("insert into inventory_history select * from Inventor
  177:  y as inv where inv.Item_ID=:itemID")
  178:                                                  .setParameter("itemID",inventoryDetails.getItemID()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  175:                                                  
  176:                                                  session.createSQLQuery("update Inventory inv set inv.Item_Code=:ItemCode,inv.It
  177:  em_ISBNCode=:ISBNCode,inv.Item_ShortDescription=:shortDes,inv.Item_Description=:desc,inv.Item_UOM_Code=:UOMCode,inv.Item_Type=:
  178:  itemType,inv.Item_Published_By=:publishedBy,inv.item_Published_Code=:publishedCode,inv.Item_Edition_Number=:editionNumber,inv.I
  179:  tem_Price_Batch=:priceBatch,inv.Item_Cost_Price=:costPrice,inv.Item_Sell_Price=:sellPrice,inv.Item_Available_Quantity=:avlQty,i
  180:  nv.Item_Storage_Location=:storageLocation,inv.Item_Reorder_Level=:recorderLevel,inv.`Language`=:language,inv.Author=:author,inv
  181:  .Min_OrderQty=:minOrderQty,inv.Max_OrderQty=:maxOrderQty,inv.Item_Category=:category,inv.Maximum_Discount=:maxDisc,inv.Is_Delet
  182:  ed=:isDeleted,inv.Last_Modified_By=:userName,inv.Last_Modified_Date=now() where inv.Item_ID=:itemID")
  183:                                                  .setParameter("ISBNCode", inventoryDetails.getItemISBNCode()).setParameter("sho
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  179:                                                  
  180:                                                  session.createNativeQuery("update Inventory inv set inv.Item_Code=:ItemCode,inv
  181:  .Item_ISBNCode=:ISBNCode,inv.Item_ShortDescription=:shortDes,inv.Item_Description=:desc,inv.Item_UOM_Code=:UOMCode,inv.Item_Typ
  182:  e=:itemType,inv.Item_Published_By=:publishedBy,inv.item_Published_Code=:publishedCode,inv.Item_Edition_Number=:editionNumber,in
  183:  v.Item_Price_Batch=:priceBatch,inv.Item_Cost_Price=:costPrice,inv.Item_Sell_Price=:sellPrice,inv.Item_Available_Quantity=:avlQt
  184:  y,inv.Item_Storage_Location=:storageLocation,inv.Item_Reorder_Level=:recorderLevel,inv.`Language`=:language,inv.Author=:author,
  185:  inv.Min_OrderQty=:minOrderQty,inv.Max_OrderQty=:maxOrderQty,inv.Item_Category=:category,inv.Maximum_Discount=:maxDisc,inv.Is_De
  186:  leted=:isDeleted,inv.Last_Modified_By=:userName,inv.Last_Modified_Date=now() where inv.Item_ID=:itemID")
  187:                                                  .setParameter("ISBNCode", inventoryDetails.getItemISBNCode()).setParameter("sho
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  205:                                  }else {
  206:                                          session.createSQLQuery("insert into inventory_history select * from Inventory as inv wh
  207:  ere inv.Item_ID=:itemID")
  208:                                          .setParameter("itemID",inventoryDetails.getItemID()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  209:                                  }else {
  210:                                          session.createNativeQuery("insert into inventory_history select * from Inventory as inv
  211:   where inv.Item_ID=:itemID")
  212:                                          .setParameter("itemID",inventoryDetails.getItemID()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  209:                                          
  210:                                          session.createSQLQuery("update Inventory inv set inv.Item_Code=:ItemCode,inv.Item_ISBNC
  211:  ode=:ISBNCode,inv.Item_ShortDescription=:shortDes,inv.Item_Description=:desc,inv.Item_UOM_Code=:UOMCode,inv.Item_Type=:itemType
  212:  ,inv.Item_Published_By=:publishedBy,inv.item_Published_Code=:publishedCode,inv.Item_Edition_Number=:editionNumber,inv.Item_Pric
  213:  e_Batch=:priceBatch,inv.Item_Cost_Price=:costPrice,inv.Item_Sell_Price=:sellPrice,inv.Item_Available_Quantity=:avlQty,inv.Item_
  214:  Storage_Location=:storageLocation,inv.Item_Reorder_Level=:recorderLevel,inv.`Language`=:language,inv.Author=:author,inv.Min_Ord
  215:  erQty=:minOrderQty,inv.Max_OrderQty=:maxOrderQty,inv.Item_Category=:category,inv.Maximum_Discount=:maxDisc,inv.Is_Deleted=:isDe
  216:  leted,inv.Last_Modified_By=:userName,inv.Last_Modified_Date=now() where inv.Item_ID=:itemID")
  217:                                          .setParameter("ISBNCode", inventoryDetails.getItemISBNCode()).setParameter("shortDes", 
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  213:                                          
  214:                                          session.createNativeQuery("update Inventory inv set inv.Item_Code=:ItemCode,inv.Item_IS
  215:  BNCode=:ISBNCode,inv.Item_ShortDescription=:shortDes,inv.Item_Description=:desc,inv.Item_UOM_Code=:UOMCode,inv.Item_Type=:itemT
  216:  ype,inv.Item_Published_By=:publishedBy,inv.item_Published_Code=:publishedCode,inv.Item_Edition_Number=:editionNumber,inv.Item_P
  217:  rice_Batch=:priceBatch,inv.Item_Cost_Price=:costPrice,inv.Item_Sell_Price=:sellPrice,inv.Item_Available_Quantity=:avlQty,inv.It
  218:  em_Storage_Location=:storageLocation,inv.Item_Reorder_Level=:recorderLevel,inv.`Language`=:language,inv.Author=:author,inv.Min_
  219:  OrderQty=:minOrderQty,inv.Max_OrderQty=:maxOrderQty,inv.Item_Category=:category,inv.Maximum_Discount=:maxDisc,inv.Is_Deleted=:i
  220:  sDeleted,inv.Last_Modified_By=:userName,inv.Last_Modified_Date=now() where inv.Item_ID=:itemID")
  221:                                          .setParameter("ISBNCode", inventoryDetails.getItemISBNCode()).setParameter("shortDes", 
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  258:                  try {
  259:                          inventoryClosingStockDataList = session.createSQLQuery(InventoryConstant.GET_INVENTORY_CLOSINGSTOCK_DAT
  260:  A)
  261:                                          .setResultTransformer(Transformers.aliasToBean(Inventory.class)).list();
  262:                          closingStockVo.setInventoryClosingStockDataList(inventoryClosingStockDataList);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  262:                  try {
  263:                          inventoryClosingStockDataList = session.createNativeQuery(InventoryConstant.GET_INVENTORY_CLOSINGSTOCK_
  264:  DATA)
  265:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class))
  266:  .list();
  267:                          closingStockVo.setInventoryClosingStockDataList(inventoryClosingStockDataList);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  289:                                  for(Inventory saveData : saveInventoryDetails.getInventoryClosingStockSaveData()){
  290:                                          session.createSQLQuery("insert into inventory_history select * from Inventory as inv wh
  291:  ere inv.Item_ID=:itemId")
  292:                                          .setParameter("itemId",saveData.getItemID()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  294:                                  for(Inventory saveData : saveInventoryDetails.getInventoryClosingStockSaveData()){
  295:                                          session.createNativeQuery("insert into inventory_history select * from Inventory as inv
  296:   where inv.Item_ID=:itemId")
  297:                                          .setParameter("itemId",saveData.getItemID()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  293:                                          
  294:                                          session.createSQLQuery("update Inventory i set i.Item_Code=:itemCode,i.Item_Cost_Price=
  295:  :costPrice,i.Item_Sell_Price=:sellPrice,i.Item_Available_Quantity=:availableQty,i.Maximum_Discount=:maxDis,i.Last_Modified_By='
  296:  admin save',i.Last_Modified_Date=now() where i.Item_ID=:itemId ")
  297:                                          .setParameter("itemId", saveData.getItemID()).setParameter("itemCode", saveData.getItem
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  298:                                          
  299:                                          session.createNativeQuery("update Inventory i set i.Item_Code=:itemCode,i.Item_Cost_Pri
  300:  ce=:costPrice,i.Item_Sell_Price=:sellPrice,i.Item_Available_Quantity=:availableQty,i.Maximum_Discount=:maxDis,i.Last_Modified_B
  301:  y='admin save',i.Last_Modified_Date=now() where i.Item_ID=:itemId ")
  302:                                          .setParameter("itemId", saveData.getItemID()).setParameter("itemCode", saveData.getItem
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  341:                  try {
  342:                          vendorDetails = session.createSQLQuery(InventoryConstant.GET_VENDOR_DETAILS)
  343:                                          .setResultTransformer(Transformers.aliasToBean(Publisher.class)).list();
  344:                          companyDetailsVo.setVendorDetails(vendorDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  346:                  try {
  347:                          vendorDetails = session.createNativeQuery(InventoryConstant.GET_VENDOR_DETAILS)
  348:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Publisher.class))
  349:  .list();
  350:                          companyDetailsVo.setVendorDetails(vendorDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  363:                          
  364:                          BigInteger  pubCodeCount = (BigInteger) session.createSQLQuery("select count(*) from publisher pub wher
  365:  e pub.Publisher_Code=:publisherCode")
  366:                                          .setParameter("publisherCode", saveData.getPublisherCode()).uniqueResult();
  367:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  369:                          
  370:                          BigInteger  pubCodeCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select cou
  371:  nt(*) from publisher pub where pub.Publisher_Code=:publisherCode")
  372:                                          .setParameter("publisherCode", saveData.getPublisherCode()).uniqueResult());
  373:                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  378:                          }else{
  379:                                  /*session.createSQLQuery("insert into inventory_history select * from Inventory as inv where in
  380:  v.Item_ID=:itemId")
  381:                                  .setParameter("itemId",saveData.getItemID()).executeUpdate();*/
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  384:                          }else{
  385:                                  /*session.createNativeQuery("insert into inventory_history select * from Inventory as inv where
  386:   inv.Item_ID=:itemId")
  387:                                  .setParameter("itemId",saveData.getItemID()).executeUpdate();*/
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  383:                                  if(pubCodeCount.intValue() == 1){
  384:                                          publisherID = (Integer) session.createSQLQuery("select pub.Publisher_ID from publisher 
  385:  pub where pub.Publisher_Code=:publisherCode")
  386:                                                          .setParameter("publisherCode", saveData.getPublisherCode()).uniqueResul
  387:  t();
  388:                                  }
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  389:                                  if(pubCodeCount.intValue() == 1){
  390:                                          publisherID = com.app.avg.utility.SystemUtils.intVal(session.createNativeQuery("select 
  391:  pub.Publisher_ID from publisher pub where pub.Publisher_Code=:publisherCode")
  392:                                                          .setParameter("publisherCode", saveData.getPublisherCode()).uniqueResul
  393:  t());
  394:                                  }
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  390:                                          if(publisherID == saveData.getPublisherID()){
  391:                                                  session.createSQLQuery("update publisher p set p.Publisher_Code=:publisherCode,
  392:  p.Publisher_Name=:pulisherName,p.Publisher_Address_Line1=:address1,p.Publisher_Address_Line2=:address2,p.Publisher_Address_Line
  393:  3=:address3,p.Publisher_City=:city,p.Publisher_State=:state,p.Publisher_ZipCode=:pinCode,p.PublisherContact_Email=:email,p.Publ
  394:  isher_Contact_Phone=:phone,p.Is_deleted=:pulisherStatus,p.ContactPerson=:contactPerson,p.IFSCCode=:ifscCode,p.AccountNumber=:ac
  395:  countNumber,p.BankName=:bankName,p.BeneficiaryName=:beneficiaryName,p.ChequesPayableTo=:chequesPayableTo,p.Last_Modified_By=:us
  396:  erName,p.Last_Modified_Date=now() where p.Publisher_ID=:publisherId")
  397:                                                  .setParameter("publisherId", saveData.getPublisherID()).setParameter("publisher
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  396:                                          if(publisherID == saveData.getPublisherID()){
  397:                                                  session.createNativeQuery("update publisher p set p.Publisher_Code=:publisherCo
  398:  de,p.Publisher_Name=:pulisherName,p.Publisher_Address_Line1=:address1,p.Publisher_Address_Line2=:address2,p.Publisher_Address_L
  399:  ine3=:address3,p.Publisher_City=:city,p.Publisher_State=:state,p.Publisher_ZipCode=:pinCode,p.PublisherContact_Email=:email,p.P
  400:  ublisher_Contact_Phone=:phone,p.Is_deleted=:pulisherStatus,p.ContactPerson=:contactPerson,p.IFSCCode=:ifscCode,p.AccountNumber=
  401:  :accountNumber,p.BankName=:bankName,p.BeneficiaryName=:beneficiaryName,p.ChequesPayableTo=:chequesPayableTo,p.Last_Modified_By=
  402:  :userName,p.Last_Modified_Date=now() where p.Publisher_ID=:publisherId")
  403:                                                  .setParameter("publisherId", saveData.getPublisherID()).setParameter("publisher
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\InventoryDaoImpl.java
  415:                                  }else{
  416:                                          session.createSQLQuery("update publisher p set p.Publisher_Code=:publisherCode,p.Publis
  417:  her_Name=:pulisherName,p.Publisher_Address_Line1=:address1,p.Publisher_Address_Line2=:address2,p.Publisher_Address_Line3=:addre
  418:  ss3,p.Publisher_City=:city,p.Publisher_State=:state,p.Publisher_ZipCode=:pinCode,p.PublisherContact_Email=:email,p.Publisher_Co
  419:  ntact_Phone=:phone,p.Is_deleted=:pulisherStatus,p.ContactPerson=:contactPerson,p.IFSCCode=:ifscCode,p.AccountNumber=:accountNum
  420:  ber,p.BankName=:bankName,p.BeneficiaryName=:beneficiaryName,p.ChequesPayableTo=:chequesPayableTo,p.Last_Modified_By=:userName,p
  421:  .Last_Modified_Date=now() where p.Publisher_ID=:publisherId")
  422:                                          .setParameter("publisherId", saveData.getPublisherID()).setParameter("publisherCode", s
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\IMPL\INVENTORYDAOIMPL.JAVA
  421:                                  }else{
  422:                                          session.createNativeQuery("update publisher p set p.Publisher_Code=:publisherCode,p.Pub
  423:  lisher_Name=:pulisherName,p.Publisher_Address_Line1=:address1,p.Publisher_Address_Line2=:address2,p.Publisher_Address_Line3=:ad
  424:  dress3,p.Publisher_City=:city,p.Publisher_State=:state,p.Publisher_ZipCode=:pinCode,p.PublisherContact_Email=:email,p.Publisher
  425:  _Contact_Phone=:phone,p.Is_deleted=:pulisherStatus,p.ContactPerson=:contactPerson,p.IFSCCode=:ifscCode,p.AccountNumber=:account
  426:  Number,p.BankName=:bankName,p.BeneficiaryName=:beneficiaryName,p.ChequesPayableTo=:chequesPayableTo,p.Last_Modified_By=:userNam
  427:  e,p.Last_Modified_Date=now() where p.Publisher_ID=:publisherId")
  428:                                          .setParameter("publisherId", saveData.getPublisherID()).setParameter("publisherCode", s
*****

```

## com\app\avg\inventory\dao\InventoryDao.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\InventoryDao.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\INVENTORYDAO.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\DAO\InventoryDao.java
    2:  
    3:  import javax.servlet.http.HttpSession;
    4:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\DAO\INVENTORYDAO.JAVA
    2:  
    3:  import jakarta.servlet.http.HttpSession;
    4:  
*****

```

## com\app\avg\inventory\service\impl\InventoryServiceImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\InventoryServiceImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\INVENTORYSERVICEIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\InventoryServiceImpl.java
    1:  package com.app.avg.inventory.service.impl;
    2:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\INVENTORYSERVICEIMPL.JAVA
    1:  package com.app.avg.inventory.service.impl;
    2:  import org.springframework.stereotype.Service;
    3:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\InventoryServiceImpl.java
    4:  
    5:  import javax.servlet.http.HttpSession;
    6:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\INVENTORYSERVICEIMPL.JAVA
    5:  
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\InventoryServiceImpl.java
   17:  
   18:  public class InventoryServiceImpl implements InventoryService {
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\SERVICE\IMPL\INVENTORYSERVICEIMPL.JAVA
   18:  
   19:  @Service("inventoryService")
   20:  public class InventoryServiceImpl implements InventoryService {
*****

```

## com\app\avg\inventory\service\InventoryService.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\SERVICE\InventoryService.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\SERVICE\INVENTORYSERVICE.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\INVENTORY\SERVICE\InventoryService.java
    4:  
    5:  import javax.servlet.http.HttpSession;
    6:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\INVENTORY\SERVICE\INVENTORYSERVICE.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpSession;
    6:  
*****

```

## com\app\avg\jasperreports\controller\JasperReportController.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\CONTROLLER\JasperReportController.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\CONTROLLER\JASPERREPORTCONTROLLER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\CONTROLLER\JasperReportController.java
    6:  
    7:  import javax.servlet.http.HttpServletRequest;
    8:  import javax.servlet.http.HttpSession;
    9:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\CONTROLLER\JASPERREPORTCONTROLLER.JAVA
    6:  
    7:  import jakarta.servlet.http.HttpServletRequest;
    8:  import jakarta.servlet.http.HttpSession;
    9:  
*****

```

## com\app\avg\jasperreports\dao\impl\JasperReportDaoImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
   18:  
   19:  import javax.faces.context.FacesContext;
   20:  import javax.servlet.http.HttpServletResponse;
   21:  import javax.servlet.http.HttpSession;
   22:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
   18:  
   19:  import jakarta.servlet.http.HttpServletResponse;
   20:  import jakarta.servlet.http.HttpSession;
   21:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
   34:  import org.hibernate.SessionFactory;
   35:  import org.hibernate.transform.AliasToEntityMapResultTransformer;
   36:  import org.hibernate.transform.Transformers;
   37:  import org.springframework.beans.factory.annotation.Autowired;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
   33:  import org.hibernate.SessionFactory;
   34:  
   35:  
   36:  import org.springframework.beans.factory.annotation.Autowired;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
   39:  import org.springframework.transaction.annotation.Transactional;
   40:  import org.springframework.web.jsf.FacesContextUtils;
   41:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
   38:  import org.springframework.transaction.annotation.Transactional;
   39:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
   57:  import net.sf.jasperreports.engine.export.JRTextExporter;
   58:  import net.sf.jasperreports.engine.export.JRTextExporterParameter;
   59:  //import javax.faces.context.FacesContext;
   60:  
   61:  @Repository
   62:  @Transactional
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
   55:  import net.sf.jasperreports.engine.export.JRTextExporter;
   56:  import net.sf.jasperreports.export.SimpleExporterInput;
   57:  import net.sf.jasperreports.export.SimpleWriterExporterOutput;
   58:  import net.sf.jasperreports.export.SimpleTextReportConfiguration;
   59:  
   60:  @Repository("jasperReportDao")
   61:  @Transactional
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
  109:                          String fileName = "";
  110:                          transactionList = session.createSQLQuery(JasperReportConstant.GET_DATEWISE_INVOICE_LIST)
  111:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  112:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  113:                  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
  108:                          String fileName = "";
  109:                          transactionList = session.createNativeQuery(JasperReportConstant.GET_DATEWISE_INVOICE_LIST)
  110:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  111:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  112:  ass)).list();
  113:                  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
  114:                          System.out.println("transactionList---"+transactionList.size());
  115:                          transactionSummary = session.createSQLQuery(JasperReportConstant.GET_DATEWWISE_INVOICE_SUMMARYlIST)
  116:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  117:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  118:                          for(JasperReportVO tt : transactionSummary){
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
  114:                          System.out.println("transactionList---"+transactionList.size());
  115:                          transactionSummary = session.createNativeQuery(JasperReportConstant.GET_DATEWWISE_INVOICE_SUMMARYlIST)
  116:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  117:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  118:  ass)).list();
  119:                          for(JasperReportVO tt : transactionSummary){
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
  149:                                  output = new FileOutputStream(file);
  150:                                  JRTextExporter exporter = new JRTextExporter();
  151:                                  exporter.setParameter(JRTextExporterParameter.JASPER_PRINT, jp);
  152:                                  exporter.setParameter(JRTextExporterParameter.OUTPUT_FILE, file);
  153:                                  exporter.setParameter(JRTextExporterParameter.OUTPUT_STREAM, output);
  154:  
  155:                                  exporter.setParameter(JRTextExporterParameter.LINE_SEPARATOR, "\r\n");
  156:                                  exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Float(5.55));
  157:                                  exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Float(11.9));
  158:                                  exporter.setParameter(JRTextExporterParameter.BETWEEN_PAGES_TEXT, String.valueOf((char)12));
  159:                                  exporter.exportReport();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
  150:                                  output = new FileOutputStream(file);
  151:                                  // JasperReports 6 exporter API (replaces the removed JRTextExporterParameter).
  152:                                  JRTextExporter exporter = new JRTextExporter();
  153:                                  exporter.setExporterInput(new SimpleExporterInput(jp));
  154:                                  exporter.setExporterOutput(new SimpleWriterExporterOutput(output));
  155:                                  SimpleTextReportConfiguration configuration = new SimpleTextReportConfiguration();
  156:                                  configuration.setCharWidth(5.55f);
  157:                                  configuration.setCharHeight(11.9f);
  158:                                  configuration.setPageSeparator(String.valueOf((char) 12));
  159:                                  configuration.setLineSeparator("\r\n");
  160:                                  exporter.setConfiguration(configuration);
  161:                                  exporter.exportReport();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
  213:                  try {
  214:                          transactionExcelList = session.createSQLQuery(JasperReportConstant.GET_SALES_EXCEL_DETAILS)
  215:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  216:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  217:                          
  218:                          companyDetailsList = session.createSQLQuery(JasperReportConstant.GET_COMPANY_DETAILS)
  219:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  220:                          //                        // Create a Workbook
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
  215:                  try {
  216:                          transactionExcelList = session.createNativeQuery(JasperReportConstant.GET_SALES_EXCEL_DETAILS)
  217:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  218:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  219:  ass)).list();
  220:                          
  221:                          companyDetailsList = session.createNativeQuery(JasperReportConstant.GET_COMPANY_DETAILS)
  222:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  223:  ass)).list();
  224:                          //                        // Create a Workbook
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
  324:                  try {
  325:                          transactionExcelList = session.createSQLQuery(JasperReportConstant.GET_PURCHASE_EXCEL_DETAILS)
  326:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  327:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  328:                          
  329:                          companyDetailsList = session.createSQLQuery(JasperReportConstant.GET_COMPANY_DETAILS)
  330:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  331:                          // Create a Workbook
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
  328:                  try {
  329:                          transactionExcelList = session.createNativeQuery(JasperReportConstant.GET_PURCHASE_EXCEL_DETAILS)
  330:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  331:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  332:  ass)).list();
  333:                          
  334:                          companyDetailsList = session.createNativeQuery(JasperReportConstant.GET_COMPANY_DETAILS)
  335:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  336:  ass)).list();
  337:                          // Create a Workbook
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JasperReportDaoImpl.java
  441:                          String fileName = "";
  442:                          transactionList = session.createSQLQuery(JasperReportConstant.GET_DATEWISE_PURCHASE_ORDER_LIST)
  443:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  444:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  445:                          transactionSummary = session.createSQLQuery(JasperReportConstant.GET_DATEWWISE_PURCHASE_ORDER_SUMMARYlI
  446:  ST)
  447:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  448:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  449:                          for(JasperReportVO tti : transactionSummary){
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\IMPL\JASPERREPORTDAOIMPL.JAVA
  447:                          String fileName = "";
  448:                          transactionList = session.createNativeQuery(JasperReportConstant.GET_DATEWISE_PURCHASE_ORDER_LIST)
  449:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  450:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  451:  ass)).list();
  452:                          transactionSummary = session.createNativeQuery(JasperReportConstant.GET_DATEWWISE_PURCHASE_ORDER_SUMMAR
  453:  YlIST)
  454:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  455:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  456:  ass)).list();
  457:                          for(JasperReportVO tti : transactionSummary){
*****

```

## com\app\avg\jasperreports\dao\JasperReportDao.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\JasperReportDao.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\JASPERREPORTDAO.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\JasperReportDao.java
    4:  
    5:  import javax.servlet.http.HttpSession;
    6:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\DAO\JASPERREPORTDAO.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpSession;
    6:  
*****

```

## com\app\avg\jasperreports\service\impl\JasperReportServiceImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JasperReportServiceImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JASPERREPORTSERVICEIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JasperReportServiceImpl.java
    1:  package com.app.avg.jasperreports.service.impl;
    2:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JASPERREPORTSERVICEIMPL.JAVA
    1:  package com.app.avg.jasperreports.service.impl;
    2:  import org.springframework.stereotype.Service;
    3:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JasperReportServiceImpl.java
    5:  
    6:  import javax.servlet.http.HttpSession;
    7:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JASPERREPORTSERVICEIMPL.JAVA
    6:  
    7:  import jakarta.servlet.http.HttpSession;
    8:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JasperReportServiceImpl.java
   15:  
   16:  public class JasperReportServiceImpl implements JasperReportService {
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\IMPL\JASPERREPORTSERVICEIMPL.JAVA
   16:  
   17:  @Service("jasperReportService")
   18:  public class JasperReportServiceImpl implements JasperReportService {
*****

```

## com\app\avg\jasperreports\service\JasperReportService.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\JasperReportService.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\JASPERREPORTSERVICE.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\JasperReportService.java
    4:  
    5:  import javax.servlet.http.HttpSession;
    6:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\JASPERREPORTS\SERVICE\JASPERREPORTSERVICE.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpSession;
    6:  
*****

```

## com\app\avg\purchase\controller\PurchaseController.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\CONTROLLER\PurchaseController.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\CONTROLLER\PURCHASECONTROLLER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\CONTROLLER\PurchaseController.java
    6:  
    7:  import javax.servlet.http.HttpServletRequest;
    8:  import javax.servlet.http.HttpSession;
    9:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\CONTROLLER\PURCHASECONTROLLER.JAVA
    6:  
    7:  import jakarta.servlet.http.HttpServletRequest;
    8:  import jakarta.servlet.http.HttpSession;
    9:  
*****

```

## com\app\avg\purchase\dao\impl\PurchaseDaoImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
   17:  
   18:  import javax.servlet.http.HttpServletRequest;
   19:  import javax.servlet.http.HttpSession;
   20:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
   17:  
   18:  import jakarta.servlet.http.HttpServletRequest;
   19:  import jakarta.servlet.http.HttpSession;
   20:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
   25:  import org.hibernate.Transaction;
   26:  import org.hibernate.transform.Transformers;
   27:  import org.springframework.beans.factory.annotation.Autowired;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
   25:  import org.hibernate.Transaction;
   26:  
   27:  import org.springframework.beans.factory.annotation.Autowired;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
   52:  
   53:  @Repository
   54:  @Transactional
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
   52:  
   53:  @Repository("purchaseDao")
   54:  @Transactional
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
   91:                          /*company Details - For Header details*/
   92:                          storeCompanyDetails = session.createSQLQuery(PurchaseConstant.GET_COMPANY_DETAILS)
   93:                                          .setResultTransformer(Transformers.aliasToBean(CompanyDetails.class)).list();
   94:                          companyDetailsVo.setStoreCompanyDetails(storeCompanyDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
   91:                          /*company Details - For Header details*/
   92:                          storeCompanyDetails = session.createNativeQuery(PurchaseConstant.GET_COMPANY_DETAILS)
   93:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CompanyDetails.cl
   94:  ass)).list();
   95:                          companyDetailsVo.setStoreCompanyDetails(storeCompanyDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
   96:                          /*Sales Transactions - Product List*/
   97:                          /*customerProductsDescriptionList = session.createSQLQuery(PurchaseConstant.GET_PRODUCTS_DETAILS)
   98:                                          .setResultTransformer(Transformers.aliasToBean(Inventory.class)).list();
   99:                          companyDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
   97:                          /*Sales Transactions - Product List*/
   98:                          /*customerProductsDescriptionList = session.createNativeQuery(PurchaseConstant.GET_PRODUCTS_DETAILS)
   99:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class))
  100:  .list();
  101:                          companyDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  101:                          /*Metadata - PaymentMode,DeliveryMode,CardType*/
  102:                          salesTransactionMetadataList = session.createSQLQuery(PurchaseConstant.GET_PURCHASE_TRANSACTIONS_METADA
  103:  TA)
  104:                                          .setResultTransformer(Transformers.aliasToBean(Metadata.class)).list();
  105:                          companyDetailsVo.setSalesTransactionMetadataList(salesTransactionMetadataList);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  103:                          /*Metadata - PaymentMode,DeliveryMode,CardType*/
  104:                          salesTransactionMetadataList = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_TRANSACTIONS_MET
  105:  ADATA)
  106:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).
  107:  list();
  108:                          companyDetailsVo.setSalesTransactionMetadataList(salesTransactionMetadataList);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  107:                          
  108:                          publisherDetails = session.createSQLQuery(PurchaseConstant.GET_PUBLISHER_DETAILS)
  109:                                          .setResultTransformer(Transformers.aliasToBean(Publisher.class)).list();
  110:                          companyDetailsVo.setPublisherDetails(publisherDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  110:                          
  111:                          publisherDetails = session.createNativeQuery(PurchaseConstant.GET_PUBLISHER_DETAILS)
  112:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Publisher.class))
  113:  .list();
  114:                          companyDetailsVo.setPublisherDetails(publisherDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  157:                              }
  158:                                  String lastInvoiceNo = (String) session.createSQLQuery("select ifnull(max(hc.Invoice_Number),0)
  159:   from purchase_transaction_header as hc where hc.Is_deleted<>'Y'")
  160:                                                  .uniqueResult();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  161:                              }
  162:                                  String lastInvoiceNo = (String) session.createNativeQuery("select ifnull(max(hc.Invoice_Number)
  163:  ,0) from purchase_transaction_header as hc where hc.Is_deleted<>'Y'")
  164:                                                  .uniqueResult();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  215:                                                  changeInvoiceStatus = saveInvoiceNumber;
  216:                                                  purcId = (BigInteger) session.createSQLQuery("select ifnull(max(hc.Purchase_ID)
  217:  ,0) from purchase_transaction_header as hc where hc.Is_deleted<>'Y'")
  218:                                                                  .uniqueResult();
  219:                                          }else{
  220:                                  /*              session.createSQLQuery("insert into purchase_transaction_header_history select 
  221:  * from purchase_transaction_header sc where sc.Purchase_ID=:purchaseId and sc.Is_deleted<>'Y'")
  222:                                                  .setParameter("purchaseId",saveTransHeaderDetails.getPurchaseID()).executeUpdat
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  219:                                                  changeInvoiceStatus = saveInvoiceNumber;
  220:                                                  purcId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("sele
  221:  ct ifnull(max(hc.Purchase_ID),0) from purchase_transaction_header as hc where hc.Is_deleted<>'Y'")
  222:                                                                  .uniqueResult());
  223:                                          }else{
  224:                                  /*              session.createNativeQuery("insert into purchase_transaction_header_history sele
  225:  ct * from purchase_transaction_header sc where sc.Purchase_ID=:purchaseId and sc.Is_deleted<>'Y'")
  226:                                                  .setParameter("purchaseId",saveTransHeaderDetails.getPurchaseID()).executeUpdat
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  224:                                                  
  225:  //                                              session.createSQLQuery("update purchase_transaction_header cd set cd.Vendor_Nam
  226:  e=:venderName,cd.Vendor_Phone=:phoneNo,cd.Vendor_Address=:venderAddress,cd.Vendor_City=:venderCity,cd.Vendor_State=:venderState
  227:  ,cd.Vendor_ZipCode=:venderZipCode,cd.Vendor_EMail=:venderEmail,cd.Transaction_Date=:purchaseDate,cd.Transaction_Net_Amount=:pur
  228:  chaseAmt,cd.Transaction_Payment_Mode=:paymentMode,cd.Transaction_Card_Holder_Name=:cardHolderName,cd.Transaction_Card_Type=:car
  229:  dType,cd.Transaction_Card_Last_digits=:cardLastDigits,cd.Transaction_Card_Expiry=:cardExpiry,cd.Transaction_Bank=:transactionBa
  230:  nk,cd.Transaction_Bank_Reference_Number=:referenceNumber,cd.Transaction_Bank_Reference_Date=:referenceDate,cd.Last_Modified_By=
  231:  :userName,cd.Last_Modified_Date=now() where cd.Purchase_ID=:purchaseId")
  232:                                                  session.createSQLQuery("update purchase_transaction_header cd set cd.Transactio
  233:  n_Net_Amount=:purchaseAmt,cd.Transaction_Payment_Mode=:paymentMode,cd.Transaction_Card_Holder_Name=:cardHolderName,cd.Transacti
  234:  on_Card_Type=:cardType,cd.Transaction_Card_Last_digits=:cardLastDigits,cd.Transaction_Card_Expiry=:cardExpiry,cd.Transaction_Ba
  235:  nk=:transactionBank,cd.Transaction_Bank_Reference_Number=:referenceNumber,cd.Transaction_Bank_Reference_Date=:referenceDate,cd.
  236:  PurchaseBillingStatus='"+billingStatus+"',cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Invoice_Number=:or
  237:  derNumber")
  238:  //                                              .setParameter("orderNumber", saveTransHeaderDetails.getInvoiceNumber()).setPara
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  228:                                                  
  229:  //                                              session.createNativeQuery("update purchase_transaction_header cd set cd.Vendor_
  230:  Name=:venderName,cd.Vendor_Phone=:phoneNo,cd.Vendor_Address=:venderAddress,cd.Vendor_City=:venderCity,cd.Vendor_State=:venderSt
  231:  ate,cd.Vendor_ZipCode=:venderZipCode,cd.Vendor_EMail=:venderEmail,cd.Transaction_Date=:purchaseDate,cd.Transaction_Net_Amount=:
  232:  purchaseAmt,cd.Transaction_Payment_Mode=:paymentMode,cd.Transaction_Card_Holder_Name=:cardHolderName,cd.Transaction_Card_Type=:
  233:  cardType,cd.Transaction_Card_Last_digits=:cardLastDigits,cd.Transaction_Card_Expiry=:cardExpiry,cd.Transaction_Bank=:transactio
  234:  nBank,cd.Transaction_Bank_Reference_Number=:referenceNumber,cd.Transaction_Bank_Reference_Date=:referenceDate,cd.Last_Modified_
  235:  By=:userName,cd.Last_Modified_Date=now() where cd.Purchase_ID=:purchaseId")
  236:                                                  session.createNativeQuery("update purchase_transaction_header cd set cd.Transac
  237:  tion_Net_Amount=:purchaseAmt,cd.Transaction_Payment_Mode=:paymentMode,cd.Transaction_Card_Holder_Name=:cardHolderName,cd.Transa
  238:  ction_Card_Type=:cardType,cd.Transaction_Card_Last_digits=:cardLastDigits,cd.Transaction_Card_Expiry=:cardExpiry,cd.Transaction
  239:  _Bank=:transactionBank,cd.Transaction_Bank_Reference_Number=:referenceNumber,cd.Transaction_Bank_Reference_Date=:referenceDate,
  240:  cd.PurchaseBillingStatus='"+billingStatus+"',cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Invoice_Number=
  241:  :orderNumber")
  242:  //                                              .setParameter("orderNumber", saveTransHeaderDetails.getInvoiceNumber()).setPara
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  261:                                                  if(savePurchaseDetailsVo.getSavePurchaseHeaderDetails().size() > 0){
  262:                                                          purchaseApprovedMail = session.createSQLQuery("select en.Recipient_Emai
  263:  l_Address as recipientEmailAddress,en.Recipient_Name as recipientName from email_notification as en where en.Recipient_Type='pu
  264:  rchaseApprover' and en.Is_Deleted<>'Y'")
  265:                                                                          .setResultTransformer(Transformers.aliasToBean(EmailNot
  266:  ification.class)).list();
  267:                                                          saveStVo.setMailReceiverDetails(purchaseApprovedMail);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  265:                                                  if(savePurchaseDetailsVo.getSavePurchaseHeaderDetails().size() > 0){
  266:                                                          purchaseApprovedMail = session.createNativeQuery("select en.Recipient_E
  267:  mail_Address as recipientEmailAddress,en.Recipient_Name as recipientName from email_notification as en where en.Recipient_Type=
  268:  'purchaseApprover' and en.Is_Deleted<>'Y'")
  269:                                                                          .setTupleTransformer(new com.app.avg.utility.AliasToBea
  270:  nTransformer<>(EmailNotification.class)).list();
  271:                                                          saveStVo.setMailReceiverDetails(purchaseApprovedMail);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  268:                                                          
  269:                                                          purchaseApprovedDetails = session.createSQLQuery("select pt.Invoice_Num
  270:  ber as invoiceNumber,pt.PurchasePersonMail as purchasePersonMail from purchase_transaction_header as pt where pt.PurchaseBillin
  271:  gStatus='Prepared' and pt.Is_deleted<>'Y'")
  272:                                                                          .setResultTransformer(Transformers.aliasToBean(Purchase
  273:  TransactionHeader.class)).list();
  274:                                                          saveStVo.setPurchaseHeaderDetails(purchaseApprovedDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  272:                                                          
  273:                                                          purchaseApprovedDetails = session.createNativeQuery("select pt.Invoice_
  274:  Number as invoiceNumber,pt.PurchasePersonMail as purchasePersonMail from purchase_transaction_header as pt where pt.PurchaseBil
  275:  lingStatus='Prepared' and pt.Is_deleted<>'Y'")
  276:                                                                          .setTupleTransformer(new com.app.avg.utility.AliasToBea
  277:  nTransformer<>(PurchaseTransactionHeader.class)).list();
  278:                                                          saveStVo.setPurchaseHeaderDetails(purchaseApprovedDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  285:                                          
  286:                                          BigInteger phoneNo = (BigInteger) session.createSQLQuery("select count(*) from purchase
  287:  transaction_vendordetails cd where cd.Vendor_Phone=:phoneNo")
  288:                                                          .setParameter("phoneNo", saveVenderDetails.getVendorPhone()).uniqueResu
  289:  lt();
  290:                                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  289:                                          
  290:                                          BigInteger phoneNo = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("
  291:  select count(*) from purchasetransaction_vendordetails cd where cd.Vendor_Phone=:phoneNo")
  292:                                                          .setParameter("phoneNo", saveVenderDetails.getVendorPhone()).uniqueResu
  293:  lt());
  294:                                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  297:                                          }else{
  298:                                                  session.createSQLQuery("insert into purchasetransaction_vendordetails_history s
  299:  elect * from purchasetransaction_vendordetails sc where sc.Vendor_Phone=:phone and sc.Is_deleted<>'Y'")
  300:                                                  .setParameter("phone",saveVenderDetails.getVendorPhone()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  301:                                          }else{
  302:                                                  session.createNativeQuery("insert into purchasetransaction_vendordetails_histor
  303:  y select * from purchasetransaction_vendordetails sc where sc.Vendor_Phone=:phone and sc.Is_deleted<>'Y'")
  304:                                                  .setParameter("phone",saveVenderDetails.getVendorPhone()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  301:                                                  
  302:                                                  session.createSQLQuery("update purchasetransaction_vendordetails cd set cd.Vend
  303:  or_Name=:venderName,cd.Vendor_Address=:venderAddress,cd.Vendor_City=:venderCity,cd.Vendor_State=:venderState,cd.Vendor_Zipcode=
  304:  :venderZipCode,cd.Vendor_Email=:venderEmail,cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Vendor_Phone=:ph
  305:  oneNo")
  306:                                                  .setParameter("venderName", saveVenderDetails.getVendorName()).setParameter("ve
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  305:                                                  
  306:                                                  session.createNativeQuery("update purchasetransaction_vendordetails cd set cd.V
  307:  endor_Name=:venderName,cd.Vendor_Address=:venderAddress,cd.Vendor_City=:venderCity,cd.Vendor_State=:venderState,cd.Vendor_Zipco
  308:  de=:venderZipCode,cd.Vendor_Email=:venderEmail,cd.Last_Modified_By=:userName,cd.Last_Modified_Date=now() where cd.Vendor_Phone=
  309:  :phoneNo")
  310:                                                  .setParameter("venderName", saveVenderDetails.getVendorName()).setParameter("ve
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  315:                          if(savePurchaseDetailsVo.getSavePurchaseDetails().size() > 0){
  316:                                  BigInteger invoiceNumberCount = (BigInteger) session.createSQLQuery("select count(*) from purch
  317:  ase_transaction_details pt where pt.InvoiceNumber=:purchaseInvoiceNumber")
  318:                                                  .setParameter("purchaseInvoiceNumber", saveInvoiceNumber).uniqueResult();
  319:                                  if(invoiceNumberCount.intValue() > 0){
  320:                                          session.createSQLQuery("DELETE FROM purchase_transaction_details WHERE InvoiceNumber=:p
  321:  urchaseInvoiceNumber")
  322:                                          .setParameter("purchaseInvoiceNumber",saveInvoiceNumber).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  319:                          if(savePurchaseDetailsVo.getSavePurchaseDetails().size() > 0){
  320:                                  BigInteger invoiceNumberCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuer
  321:  y("select count(*) from purchase_transaction_details pt where pt.InvoiceNumber=:purchaseInvoiceNumber")
  322:                                                  .setParameter("purchaseInvoiceNumber", saveInvoiceNumber).uniqueResult());
  323:                                  if(invoiceNumberCount.intValue() > 0){
  324:                                          session.createNativeQuery("DELETE FROM purchase_transaction_details WHERE InvoiceNumber
  325:  =:purchaseInvoiceNumber")
  326:                                          .setParameter("purchaseInvoiceNumber",saveInvoiceNumber).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  325:                                  
  326:                                  BigInteger purchaseUniqueId = (BigInteger) session.createSQLQuery("select ifnull(max(hc.Purchas
  327:  eDetails_ID),0) from purchase_transaction_details as hc where hc.Is_deleted<>'Y'")
  328:                                                  .uniqueResult();
  329:                                  int purchaseID = purchaseUniqueId.intValue();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  329:                                  
  330:                                  BigInteger purchaseUniqueId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery(
  331:  "select ifnull(max(hc.PurchaseDetails_ID),0) from purchase_transaction_details as hc where hc.Is_deleted<>'Y'")
  332:                                                  .uniqueResult());
  333:                                  int purchaseID = purchaseUniqueId.intValue();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  330:                                  
  331:                                  /*BigInteger purchaseProductCount = (BigInteger) session.createSQLQuery("select count(*) from p
  332:  urchase_transaction_details cd where cd.Purchase_ID=:purchaseID")
  333:                                                  .setParameter("purchaseID", purchaseId.intValue()).uniqueResult();*/
  334:                                  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  334:                                  
  335:                                  /*BigInteger purchaseProductCount = com.app.avg.utility.SystemUtils.bigInt(session.createNative
  336:  Query("select count(*) from purchase_transaction_details cd where cd.Purchase_ID=:purchaseID")
  337:                                                  .setParameter("purchaseID", purchaseId.intValue()).uniqueResult());*/
  338:                                  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  335:                                  /*if(purchaseProductCount.intValue() > 0){
  336:                                          session.createSQLQuery("insert into purchase_transaction_details_history select * from 
  337:  purchase_transaction_details sc where sc.Purchase_ID=:purchaseId and sc.Is_deleted<>'Y'")
  338:                                          .setParameter("purchaseId",purchaseId.intValue()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  339:                                  /*if(purchaseProductCount.intValue() > 0){
  340:                                          session.createNativeQuery("insert into purchase_transaction_details_history select * fr
  341:  om purchase_transaction_details sc where sc.Purchase_ID=:purchaseId and sc.Is_deleted<>'Y'")
  342:                                          .setParameter("purchaseId",purchaseId.intValue()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  339:                                          
  340:                                          session.createSQLQuery("DELETE FROM purchase_transaction_details WHERE Purchase_ID=:pur
  341:  chaseId")
  342:                                          .setParameter("purchaseId",purchaseId.intValue()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  343:                                          
  344:                                          session.createNativeQuery("DELETE FROM purchase_transaction_details WHERE Purchase_ID=:
  345:  purchaseId")
  346:                                          .setParameter("purchaseId",purchaseId.intValue()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  372:                                  Date grnDate = null;
  373:                                  BigInteger avgGrnID = (BigInteger) session.createSQLQuery("select ifnull(max(hc.GRN_Id),0) from
  374:   avg_grn as hc")
  375:                                                  .uniqueResult();
  376:                                  int grnID = avgGrnID.intValue(); 
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  376:                                  Date grnDate = null;
  377:                                  BigInteger avgGrnID = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select 
  378:  ifnull(max(hc.GRN_Id),0) from avg_grn as hc")
  379:                                                  .uniqueResult());
  380:                                  int grnID = avgGrnID.intValue(); 
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  407:  derQty());
  408:                                          session.createSQLQuery("insert into inventory_history select * from Inventory as inv wh
  409:  ere inv.Item_ID=:itemID")
  410:                                          .setParameter("itemID",saveInventory.getItemID()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  411:  derQty());
  412:                                          session.createNativeQuery("insert into inventory_history select * from Inventory as inv
  413:   where inv.Item_ID=:itemID")
  414:                                          .setParameter("itemID",saveInventory.getItemID()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  411:                                          
  412:                                          session.createSQLQuery("update Inventory it set it.Item_Available_Quantity=:availableQt
  413:  y,it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.Item_ID=:itemID")
  414:                                          .setParameter("availableQty", availableQty).setParameter("itemID", saveInventory.getIte
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  415:                                          
  416:                                          session.createNativeQuery("update Inventory it set it.Item_Available_Quantity=:availabl
  417:  eQty,it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.Item_ID=:itemID")
  418:                                          .setParameter("availableQty", availableQty).setParameter("itemID", saveInventory.getIte
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  417:                                          
  418:                                          /*session.createSQLQuery("update purchase_transaction_details it set it.ReceivingQuanti
  419:  ty=:receivingQty,it.ReceivingQuantityDate=now(),it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.PurchaseDeta
  420:  ils_ID=:purchaseId")
  421:                                          .setParameter("receivingQty", saveInventory.getReceivingQty()).setParameter("purchaseId
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  421:                                          
  422:                                          /*session.createNativeQuery("update purchase_transaction_details it set it.ReceivingQua
  423:  ntity=:receivingQty,it.ReceivingQuantityDate=now(),it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.PurchaseD
  424:  etails_ID=:purchaseId")
  425:                                          .setParameter("receivingQty", saveInventory.getReceivingQty()).setParameter("purchaseId
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  430:  ")){
  431:                                          billingStatus = (String) session.createSQLQuery("select case when MIN(case when p.Purch
  432:  ase_Quantity > (select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '0' else case when p.P
  433:  urchase_Quantity=(select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '1' else case when p
  434:  .Purchase_Quantity < (select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '1' end end end 
  435:  ) = '0' then 'Received (Partially)' else 'Received (Fully)' end as purchasestatus from purchase_transaction_details p left join
  436:   avg_grn as av on p.Item_ID=av.Item_ID and av.InvoiceNumber=p.InvoiceNumber where p.InvoiceNumber=:invoiceNumber group by p.Inv
  437:  oiceNumber")
  438:                                                          .setParameter("invoiceNumber", savePurchaseDetailsVo.getSaveGRN_Details
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  434:  ")){
  435:                                          billingStatus = (String) session.createNativeQuery("select case when MIN(case when p.Pu
  436:  rchase_Quantity > (select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '0' else case when 
  437:  p.Purchase_Quantity=(select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '1' else case whe
  438:  n p.Purchase_Quantity < (select ifnull(sum(a.Received_Qty),'0') from avg_grn as a where p.Item_ID=a.Item_ID) then '1' end end e
  439:  nd ) = '0' then 'Received (Partially)' else 'Received (Fully)' end as purchasestatus from purchase_transaction_details p left j
  440:  oin avg_grn as av on p.Item_ID=av.Item_ID and av.InvoiceNumber=p.InvoiceNumber where p.InvoiceNumber=:invoiceNumber group by p.
  441:  InvoiceNumber")
  442:                                                          .setParameter("invoiceNumber", savePurchaseDetailsVo.getSaveGRN_Details
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  440:                                  }
  441:                                  session.createSQLQuery("update purchase_transaction_header cd set cd.PurchaseBillingStatus=:bil
  442:  lingStatus where cd.Invoice_Number=:orderNumber")
  443:                                  .setParameter("orderNumber", savePurchaseDetailsVo.getSaveGRN_Details().get(0).getInvoiceNumber
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  444:                                  }
  445:                                  session.createNativeQuery("update purchase_transaction_header cd set cd.PurchaseBillingStatus=:
  446:  billingStatus where cd.Invoice_Number=:orderNumber")
  447:                                  .setParameter("orderNumber", savePurchaseDetailsVo.getSaveGRN_Details().get(0).getInvoiceNumber
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  467:                  try {
  468:                          purchaseProductDetails = session.createSQLQuery(PurchaseConstant.GET_PURCHASE_PRODUCT_DETAILS)
  469:                                          .setResultTransformer(Transformers.aliasToBean(PurchaseTransactionHeader.class)).list()
  470:  ;
  471:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  471:                  try {
  472:                          purchaseProductDetails = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_PRODUCT_DETAILS)
  473:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransacti
  474:  onHeader.class)).list();
  475:                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  494:                          if(idType.equalsIgnoreCase("purchaseId")){
  495:                                  purchaseHeaderDetails = session.createSQLQuery(PurchaseConstant.GET_PURCHASE_HEADER_DETAILS)
  496:                                                  .setParameter("purchaseId", Integer.parseInt(uniqueId)).setResultTransformer(Tr
  497:  ansformers.aliasToBean(PurchaseTransactionHeader.class)).list();
  498:                                  
  499:                                  purchaseProductList = session.createSQLQuery(PurchaseConstant.GET_PURCHASE_PRUDUCT_LIST)
  500:                                                  .setParameter("purchaseId", Integer.parseInt(uniqueId)).setResultTransformer(Tr
  501:  ansformers.aliasToBean(PurchaseTransactionDetails.class)).list();
  502:                          }
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  498:                          if(idType.equalsIgnoreCase("purchaseId")){
  499:                                  purchaseHeaderDetails = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_HEADER_DETAILS)
  500:  
  501:                                                  .setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new
  502:   com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
  503:                                  
  504:                                  purchaseProductList = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_PRUDUCT_LIST)
  505:                                                  .setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new
  506:   com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionDetails.class)).list();
  507:                          }
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  503:                          if(idType.equalsIgnoreCase("publisherProductDetails")){
  504:                                  /*venderDetails = session.createSQLQuery(PurchaseConstant.GET_VENDER_DETAILS)
  505:                                                  .setParameter("phoneNo",uniqueId).setResultTransformer(Transformers.aliasToBean
  506:  (PurchaseTransactionVendorDetails.class)).list();*/
  507:                                  customerProductsDescriptionList = session.createSQLQuery(PurchaseConstant.GET_PRODUCTS_DETAILS)
  508:  
  509:                                                  .setParameter("pubisherId", Integer.parseInt(uniqueId)).setResultTransformer(Tr
  510:  ansformers.aliasToBean(Inventory.class)).list();
  511:                                  purchaseDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  508:                          if(idType.equalsIgnoreCase("publisherProductDetails")){
  509:                                  /*venderDetails = session.createNativeQuery(PurchaseConstant.GET_VENDER_DETAILS)
  510:                                                  .setParameter("phoneNo",uniqueId).setTupleTransformer(new com.app.avg.utility.A
  511:  liasToBeanTransformer<>(PurchaseTransactionVendorDetails.class)).list();*/
  512:                                  customerProductsDescriptionList = session.createNativeQuery(PurchaseConstant.GET_PRODUCTS_DETAI
  513:  LS)
  514:                                                  .setParameter("pubisherId", Integer.parseInt(uniqueId)).setTupleTransformer(new
  515:   com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class)).list();
  516:                                  purchaseDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  626:                  try {
  627:                          transactionList = session.createSQLQuery(PurchaseConstant.GET_PURCHASEREGISTER_DETAILS)
  628:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  629:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  630:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  631:                  try {
  632:                          transactionList = session.createNativeQuery(PurchaseConstant.GET_PURCHASEREGISTER_DETAILS)
  633:                                          .setParameter("fromDate", fromDate).setParameter("toDate", toDate)
  634:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  635:  ass)).list();
  636:                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  751:                  try {
  752:                          purchaseApprovedDetails = session.createSQLQuery(PurchaseConstant.GET_PURCHASE_APPROVED_DETAILS)
  753:                                          .setResultTransformer(Transformers.aliasToBean(PurchaseTransactionHeader.class)).list()
  754:  ;
  755:                          approvedDetailsVo.setPurchaseApprovedDetails(purchaseApprovedDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  757:                  try {
  758:                          purchaseApprovedDetails = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_APPROVED_DETAILS)
  759:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransacti
  760:  onHeader.class)).list();
  761:                          approvedDetailsVo.setPurchaseApprovedDetails(purchaseApprovedDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  776:                  try {
  777:                          purchaseApprovedMail = session.createSQLQuery("select pt.PurchasePersonMail as purchasePersonMail,pt.In
  778:  voice_Number as invoiceNumber from purchase_transaction_header as pt where pt.Purchase_ID=:purchaseID")
  779:                                          .setParameter("purchaseID", purchaseID).setResultTransformer(Transformers.aliasToBean(P
  780:  urchaseTransactionHeader.class)).list();
  781:                          purchaseDetailsVo.setPurchaseHeaderDetails(purchaseApprovedMail);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  782:                  try {
  783:                          purchaseApprovedMail = session.createNativeQuery("select pt.PurchasePersonMail as purchasePersonMail,pt
  784:  .Invoice_Number as invoiceNumber from purchase_transaction_header as pt where pt.Purchase_ID=:purchaseID")
  785:                                          .setParameter("purchaseID", purchaseID).setTupleTransformer(new com.app.avg.utility.Ali
  786:  asToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
  787:                          purchaseDetailsVo.setPurchaseHeaderDetails(purchaseApprovedMail);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  786:                                  if(mailSuccess){
  787:                                          session.createSQLQuery("update purchase_transaction_header pt set pt.PurchaseBillingSta
  788:  tus=:approvedStatus,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Purchase_ID=:purchaseID")
  789:                                          .setParameter("purchaseID", purchaseID).setParameter("approvedStatus", approvedStatus).
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  792:                                  if(mailSuccess){
  793:                                          session.createNativeQuery("update purchase_transaction_header pt set pt.PurchaseBilling
  794:  Status=:approvedStatus,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Purchase_ID=:purchaseID")
  795:                                          .setParameter("purchaseID", purchaseID).setParameter("approvedStatus", approvedStatus).
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  796:                          }else{
  797:                                  session.createSQLQuery("update purchase_transaction_header pt set pt.PurchaseBillingStatus=:app
  798:  rovedStatus,pt.ReasonForNotApproved=:reason,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Purchase_ID=:pur
  799:  chaseID")
  800:                                  .setParameter("purchaseID", purchaseID).setParameter("approvedStatus", approvedStatus).setParam
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  802:                          }else{
  803:                                  session.createNativeQuery("update purchase_transaction_header pt set pt.PurchaseBillingStatus=:
  804:  approvedStatus,pt.ReasonForNotApproved=:reason,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Purchase_ID=:
  805:  purchaseID")
  806:                                  .setParameter("purchaseID", purchaseID).setParameter("approvedStatus", approvedStatus).setParam
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  835:                          
  836:                          purchaseHeaderDetails = session.createSQLQuery(PurchaseConstant.VIEW_PURCHASE_HEADER_DETAILS)
  837:                                          .setParameter("purchaseId", Integer.parseInt(uniqueId)).setResultTransformer(Transforme
  838:  rs.aliasToBean(PurchaseTransactionHeader.class)).list();
  839:                          //System.out.println("--purchaseHeaderDetails--"+purchaseHeaderDetails.size());
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  841:                          
  842:                          purchaseHeaderDetails = session.createNativeQuery(PurchaseConstant.VIEW_PURCHASE_HEADER_DETAILS)
  843:                                          .setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new com.app
  844:  .avg.utility.AliasToBeanTransformer<>(PurchaseTransactionHeader.class)).list();
  845:                          //System.out.println("--purchaseHeaderDetails--"+purchaseHeaderDetails.size());
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PurchaseDaoImpl.java
  868:                          
  869:                          purchaseProductList = session.createSQLQuery(PurchaseConstant.GET_PURCHASE_PRUDUCT_LIST)
  870:                                                  .setParameter("purchaseId", Integer.parseInt(uniqueId)).setResultTransformer(Tr
  871:  ansformers.aliasToBean(PurchaseTransactionDetails.class)).list();
  872:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\IMPL\PURCHASEDAOIMPL.JAVA
  874:                          
  875:                          purchaseProductList = session.createNativeQuery(PurchaseConstant.GET_PURCHASE_PRUDUCT_LIST)
  876:                                                  .setParameter("purchaseId", Integer.parseInt(uniqueId)).setTupleTransformer(new
  877:   com.app.avg.utility.AliasToBeanTransformer<>(PurchaseTransactionDetails.class)).list();
  878:                          
*****

```

## com\app\avg\purchase\dao\PurchaseDao.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\PurchaseDao.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\PURCHASEDAO.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\DAO\PurchaseDao.java
    4:  
    5:  import javax.servlet.http.HttpServletRequest;
    6:  import javax.servlet.http.HttpSession;
    7:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\DAO\PURCHASEDAO.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpServletRequest;
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

```

## com\app\avg\purchase\service\impl\PurchaseServiceImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PurchaseServiceImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PURCHASESERVICEIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PurchaseServiceImpl.java
    1:  package com.app.avg.purchase.service.impl;
    2:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PURCHASESERVICEIMPL.JAVA
    1:  package com.app.avg.purchase.service.impl;
    2:  import org.springframework.stereotype.Service;
    3:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PurchaseServiceImpl.java
    5:  
    6:  import javax.servlet.http.HttpServletRequest;
    7:  import javax.servlet.http.HttpSession;
    8:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PURCHASESERVICEIMPL.JAVA
    6:  
    7:  import jakarta.servlet.http.HttpServletRequest;
    8:  import jakarta.servlet.http.HttpSession;
    9:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PurchaseServiceImpl.java
   19:  
   20:  public class PurchaseServiceImpl implements PurchaseService {
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PURCHASESERVICEIMPL.JAVA
   20:  
   21:  @Service("purchaseService")
   22:  public class PurchaseServiceImpl implements PurchaseService {
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PurchaseServiceImpl.java
   76:                                  if(mailSuccess){
   77:                                          String billingStatus = (String) session.createSQLQuery("select pt.PurchaseBillingStatus
   78:   from purchase_transaction_header as pt where pt.Invoice_Number=:invoiceNumber")
   79:                                                          .setParameter("invoiceNumber", savePurchaseHeaderDetails.getSavePurchas
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PURCHASESERVICEIMPL.JAVA
   78:                                  if(mailSuccess){
   79:                                          String billingStatus = (String) session.createNativeQuery("select pt.PurchaseBillingSta
   80:  tus from purchase_transaction_header as pt where pt.Invoice_Number=:invoiceNumber")
   81:                                                          .setParameter("invoiceNumber", savePurchaseHeaderDetails.getSavePurchas
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PurchaseServiceImpl.java
   83:                                          }
   84:                                          session.createSQLQuery("update purchase_transaction_header pt set pt.PurchaseBillingSta
   85:  tus=:approvedStatus,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Invoice_Number=:invoiceNumber")
   86:                                          .setParameter("invoiceNumber", savePurchaseHeaderDetails.getSavePurchaseHeaderDetails()
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\IMPL\PURCHASESERVICEIMPL.JAVA
   85:                                          }
   86:                                          session.createNativeQuery("update purchase_transaction_header pt set pt.PurchaseBilling
   87:  Status=:approvedStatus,pt.Last_Modified_By=:userName,pt.Last_Modified_Date=now() where pt.Invoice_Number=:invoiceNumber")
   88:                                          .setParameter("invoiceNumber", savePurchaseHeaderDetails.getSavePurchaseHeaderDetails()
*****

```

## com\app\avg\purchase\service\PurchaseService.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\PurchaseService.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\PURCHASESERVICE.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\PURCHASE\SERVICE\PurchaseService.java
    4:  
    5:  import javax.servlet.http.HttpServletRequest;
    6:  import javax.servlet.http.HttpSession;
    7:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\PURCHASE\SERVICE\PURCHASESERVICE.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpServletRequest;
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

```

## com\app\avg\salestransaction\controller\SalesTransactionController.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\CONTROLLER\SalesTransactionController.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\CONTROLLER\SALESTRANSACTIONCONTROLLER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\CONTROLLER\SalesTransactionController.java
    4:  
    5:  import javax.servlet.http.HttpServletRequest;
    6:  import javax.servlet.http.HttpSession;
    7:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\CONTROLLER\SALESTRANSACTIONCONTROLLER.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpServletRequest;
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

```

## com\app\avg\salestransaction\dao\impl\SalesTransactionDaoImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
   19:  
   20:  import javax.servlet.http.HttpSession;
   21:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
   19:  
   20:  import jakarta.servlet.http.HttpSession;
   21:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
   25:  import org.hibernate.Transaction;
   26:  import org.hibernate.transform.Transformers;
   27:  import org.springframework.beans.factory.annotation.Autowired;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
   25:  import org.hibernate.Transaction;
   26:  
   27:  import org.springframework.beans.factory.annotation.Autowired;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
   51:  import net.sf.jasperreports.engine.export.JRTextExporter;
   52:  import net.sf.jasperreports.engine.export.JRTextExporterParameter;
   53:  import org.apache.commons.io.output.ByteArrayOutputStream;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
   51:  import net.sf.jasperreports.engine.export.JRTextExporter;
   52:  import org.apache.commons.io.output.ByteArrayOutputStream;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
   55:  
   56:  @Repository
   57:  @Transactional
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
   54:  
   55:  @Repository("salesTransactionDao")
   56:  @Transactional
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
   93:                          /*company Details - For Header details*/
   94:                          storeCompanyDetails = session.createSQLQuery(SalesTransactionConstant.GET_COMPANY_DETAILS)
   95:                                          .setResultTransformer(Transformers.aliasToBean(CompanyDetails.class)).list();
   96:                          companyDetailsVo.setStoreCompanyDetails(storeCompanyDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
   92:                          /*company Details - For Header details*/
   93:                          storeCompanyDetails = session.createNativeQuery(SalesTransactionConstant.GET_COMPANY_DETAILS)
   94:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CompanyDetails.cl
   95:  ass)).list();
   96:                          companyDetailsVo.setStoreCompanyDetails(storeCompanyDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
   98:                          /*Sales Transactions - Product List*/
   99:                          customerProductsDescriptionList = session.createSQLQuery(SalesTransactionConstant.GET_PRODUCTS_DETAILS)
  100:  
  101:                                          .setResultTransformer(Transformers.aliasToBean(Inventory.class)).list();
  102:                          companyDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
   98:                          /*Sales Transactions - Product List*/
   99:                          customerProductsDescriptionList = session.createNativeQuery(SalesTransactionConstant.GET_PRODUCTS_DETAI
  100:  LS)
  101:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class))
  102:  .list();
  103:                          companyDetailsVo.setCustomerProductsDescriptionList(customerProductsDescriptionList);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  104:                          /*Metadata - PaymentMode,DeliveryMode,CardType*/
  105:                          salesTransactionMetadataList = session.createSQLQuery(SalesTransactionConstant.GET_SALES_TRANSACTIONS_M
  106:  ETADATA)
  107:                                          .setResultTransformer(Transformers.aliasToBean(Metadata.class)).list();
  108:                          companyDetailsVo.setSalesTransactionMetadataList(salesTransactionMetadataList);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  105:                          /*Metadata - PaymentMode,DeliveryMode,CardType*/
  106:                          salesTransactionMetadataList = session.createNativeQuery(SalesTransactionConstant.GET_SALES_TRANSACTION
  107:  S_METADATA)
  108:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Metadata.class)).
  109:  list();
  110:                          companyDetailsVo.setSalesTransactionMetadataList(salesTransactionMetadataList);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  150:                      }
  151:                          String lastInvoiceNo = (String) session.createSQLQuery("select ifnull(max(hc.Invoice_Number),0) from Sa
  152:  les_Transaction_Header as hc where hc.Is_deleted<>'Y'")
  153:                                          .uniqueResult();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  152:                      }
  153:                          String lastInvoiceNo = (String) session.createNativeQuery("select ifnull(max(hc.Invoice_Number),0) from
  154:   Sales_Transaction_Header as hc where hc.Is_deleted<>'Y'")
  155:                                          .uniqueResult();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  212:                                                  saveStVo.setUrl(saveInvoiceNumber);
  213:                                                  session.createSQLQuery("update sales_transaction_header th set th.Transaction_D
  214:  ate=:transactionDate,th.OrderNumber=:orderNumber,th.Transaction_Reference_Number=:transactionReferenceNumber,th.ShippTo_Name=:s
  215:  hippToName,th.ShippTo_Address=:shippToAddress,th.ShippTo_Phone=:shippToPhone,th.ShippTo_City=:shippToCity,th.ShippTo_State=:shi
  216:  ppToState,th.ShippTo_Country=:shippToCountry,"
  217:                                                                                                  +"th.ShippTo_ZipCode=:shippToZi
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  214:                                                  saveStVo.setUrl(saveInvoiceNumber);
  215:                                                  session.createNativeQuery("update sales_transaction_header th set th.Transactio
  216:  n_Date=:transactionDate,th.OrderNumber=:orderNumber,th.Transaction_Reference_Number=:transactionReferenceNumber,th.ShippTo_Name
  217:  =:shippToName,th.ShippTo_Address=:shippToAddress,th.ShippTo_Phone=:shippToPhone,th.ShippTo_City=:shippToCity,th.ShippTo_State=:
  218:  shippToState,th.ShippTo_Country=:shippToCountry,"
  219:                                                                                                  +"th.ShippTo_ZipCode=:shippToZi
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  251:                                          
  252:                                          BigInteger phoneNo = (BigInteger) session.createSQLQuery("select count(*) from SalesTra
  253:  nsaction_CustomerDetails cd where cd.Customer_Phone=:phoneNo")
  254:                                                          .setParameter("phoneNo", saveCustomerDetails.getCustomerPhone()).unique
  255:  Result();
  256:                                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  253:                                          
  254:                                          BigInteger phoneNo = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("
  255:  select count(*) from SalesTransaction_CustomerDetails cd where cd.Customer_Phone=:phoneNo")
  256:                                                          .setParameter("phoneNo", saveCustomerDetails.getCustomerPhone()).unique
  257:  Result());
  258:                                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  263:                                          }else{
  264:                                                  session.createSQLQuery("insert into salestransaction_customerdetails_history se
  265:  lect * from salestransaction_customerdetails sc where sc.Customer_Phone=:phone and sc.Is_deleted<>'Y'")
  266:                                                  .setParameter("phone",saveCustomerDetails.getCustomerPhone()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  265:                                          }else{
  266:                                                  session.createNativeQuery("insert into salestransaction_customerdetails_history
  267:   select * from salestransaction_customerdetails sc where sc.Customer_Phone=:phone and sc.Is_deleted<>'Y'")
  268:                                                  .setParameter("phone",saveCustomerDetails.getCustomerPhone()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  267:                                                  
  268:                                                  session.createSQLQuery("update SalesTransaction_CustomerDetails cd set cd.Custo
  269:  mer_Name=:customerName,cd.Customer_Address=:cusAddress,cd.Customer_City=:cusCity,cd.Customer_State=:cusState,cd.Customer_Countr
  270:  y=:cusCountry,cd.Customer_ZipCode=:cusZipCode,cd.Customer_EMail=:cusEmail,cd.Last_Modified_By=:userName,cd.Last_Modified_Date=n
  271:  ow() where cd.Customer_Phone=:phoneNo")
  272:                                                  .setParameter("customerName", saveCustomerDetails.getCustomerName()).setParamet
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  269:                                                  
  270:                                                  session.createNativeQuery("update SalesTransaction_CustomerDetails cd set cd.Cu
  271:  stomer_Name=:customerName,cd.Customer_Address=:cusAddress,cd.Customer_City=:cusCity,cd.Customer_State=:cusState,cd.Customer_Cou
  272:  ntry=:cusCountry,cd.Customer_ZipCode=:cusZipCode,cd.Customer_EMail=:cusEmail,cd.Last_Modified_By=:userName,cd.Last_Modified_Dat
  273:  e=now() where cd.Customer_Phone=:phoneNo")
  274:                                                  .setParameter("customerName", saveCustomerDetails.getCustomerName()).setParamet
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  281:                          }
  282:                          BigInteger transactionId = (BigInteger) session.createSQLQuery("select ifnull(max(hc.Transaction_ID),0)
  283:   from Sales_Transaction_Header as hc where hc.Is_deleted<>'Y'")
  284:                                          .uniqueResult();
  285:                          String reorderLevelItemID = "";
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  283:                          }
  284:                          BigInteger transactionId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuery("select ifn
  285:  ull(max(hc.Transaction_ID),0) from Sales_Transaction_Header as hc where hc.Is_deleted<>'Y'")
  286:                                          .uniqueResult());
  287:                          String reorderLevelItemID = "";
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  286:                          if(saveSalesTransactionDataVo.getSaveSalesTransactionDetailsData().size() > 0){
  287:                                  BigInteger transactionUniqueId = (BigInteger) session.createSQLQuery("select ifnull(max(hc.Tran
  288:  sactionDetailsId),0) from Sales_Transaction_Details as hc where hc.Is_deleted<>'Y'")
  289:                                                  .uniqueResult();
  290:                                  BigInteger invoiceNumberCount = (BigInteger) session.createSQLQuery("select count(*) from sales
  291:  _transaction_details td where td.Invoice_Number=:saveInvoiceNumber")
  292:                                                  .setParameter("saveInvoiceNumber", saveInvoiceNumber).uniqueResult();
  293:                                  int transID = transactionUniqueId.intValue(); 
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  288:                          if(saveSalesTransactionDataVo.getSaveSalesTransactionDetailsData().size() > 0){
  289:                                  BigInteger transactionUniqueId = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQue
  290:  ry("select ifnull(max(hc.TransactionDetailsId),0) from Sales_Transaction_Details as hc where hc.Is_deleted<>'Y'")
  291:                                                  .uniqueResult());
  292:                                  BigInteger invoiceNumberCount = com.app.avg.utility.SystemUtils.bigInt(session.createNativeQuer
  293:  y("select count(*) from sales_transaction_details td where td.Invoice_Number=:saveInvoiceNumber")
  294:                                                  .setParameter("saveInvoiceNumber", saveInvoiceNumber).uniqueResult());
  295:                                  int transID = transactionUniqueId.intValue(); 
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  294:                                  if(invoiceNumberCount.intValue() > 0){
  295:                                          session.createSQLQuery("DELETE FROM sales_transaction_details WHERE Invoice_Number=:sav
  296:  eInvoiceNumber")
  297:                                          .setParameter("saveInvoiceNumber",saveInvoiceNumber).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  296:                                  if(invoiceNumberCount.intValue() > 0){
  297:                                          session.createNativeQuery("DELETE FROM sales_transaction_details WHERE Invoice_Number=:
  298:  saveInvoiceNumber")
  299:                                          .setParameter("saveInvoiceNumber",saveInvoiceNumber).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  308:                                          
  309:                                          session.createSQLQuery("insert into inventory_history select * from Inventory as inv wh
  310:  ere inv.Item_ID=:itemID")
  311:                                          .setParameter("itemID",saveSalesTransaction.getInventoryItemID()).executeUpdate();
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  310:                                          
  311:                                          session.createNativeQuery("insert into inventory_history select * from Inventory as inv
  312:   where inv.Item_ID=:itemID")
  313:                                          .setParameter("itemID",saveSalesTransaction.getInventoryItemID()).executeUpdate();
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  312:                                          
  313:                                          session.createSQLQuery("update Inventory it set it.Item_Available_Quantity=:availableQt
  314:  y,it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.Item_ID=:itemID")
  315:                                          .setParameter("availableQty", saveSalesTransaction.getAvailableQty()).setParameter("ite
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  314:                                          
  315:                                          session.createNativeQuery("update Inventory it set it.Item_Available_Quantity=:availabl
  316:  eQty,it.Last_Modified_By=:userName,it.Last_Modified_Date=now() where it.Item_ID=:itemID")
  317:                                          .setParameter("availableQty", saveSalesTransaction.getAvailableQty()).setParameter("ite
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  327:                          
  328:                          reorderLevelDetails = session.createSQLQuery("select i.Item_ID as itemID,i.Item_Code as itemCode,i.Item
  329:  _Description as itemDescription,i.Item_Reorder_Level as itemReorderLevel,i.Item_Available_Quantity as itemAvailableQuantity fro
  330:  m inventory as i where i.Company_Code='001' and i.Item_ID in ("+reorderLevelItemID.trim()+") and i.Item_Available_Quantity < if
  331:  null(i.Item_Reorder_Level,'0') and i.Item_Reorder_Level <>'' ")
  332:                                          .setResultTransformer(Transformers.aliasToBean(Inventory.class)).list();
  333:                          saveStVo.setReorderLevelDetails(reorderLevelDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  329:                          
  330:                          reorderLevelDetails = session.createNativeQuery("select i.Item_ID as itemID,i.Item_Code as itemCode,i.I
  331:  tem_Description as itemDescription,i.Item_Reorder_Level as itemReorderLevel,i.Item_Available_Quantity as itemAvailableQuantity 
  332:  from inventory as i where i.Company_Code='001' and i.Item_ID in ("+reorderLevelItemID.trim()+") and i.Item_Available_Quantity <
  333:   ifnull(i.Item_Reorder_Level,'0') and i.Item_Reorder_Level <>'' ")
  334:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Inventory.class))
  335:  .list();
  336:                          saveStVo.setReorderLevelDetails(reorderLevelDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  354:                  try {
  355:                          salesDetails = session.createSQLQuery(SalesTransactionConstant.GET_SALES_DETAILS)
  356:                                          .setResultTransformer(Transformers.aliasToBean(SalesTransactionHeader.class)).list();
  357:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  357:                  try {
  358:                          salesDetails = session.createNativeQuery(SalesTransactionConstant.GET_SALES_DETAILS)
  359:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionH
  360:  eader.class)).list();
  361:                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  517:                          if(idType.equalsIgnoreCase("transactionId")){
  518:                                  salesHeaderDetails = session.createSQLQuery(SalesTransactionConstant.GET_SALES_HEADER_DETAILS)
  519:                                                  .setParameter("transactionId", Integer.parseInt(uniqueId)).setResultTransformer
  520:  (Transformers.aliasToBean(SalesTransactionHeader.class)).list();
  521:                                  
  522:                                  salesTransactionDetails = session.createSQLQuery(SalesTransactionConstant.GET_SALES_TRANSACTION
  523:  _DETAILS)
  524:                                                  .setParameter("transactionId", Integer.parseInt(uniqueId)).setResultTransformer
  525:  (Transformers.aliasToBean(SalesTransactionDetails.class)).list();
  526:                          }
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  521:                          if(idType.equalsIgnoreCase("transactionId")){
  522:                                  salesHeaderDetails = session.createNativeQuery(SalesTransactionConstant.GET_SALES_HEADER_DETAIL
  523:  S)
  524:                                                  .setParameter("transactionId", Integer.parseInt(uniqueId)).setTupleTransformer(
  525:  new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionHeader.class)).list();
  526:                                  
  527:                                  salesTransactionDetails = session.createNativeQuery(SalesTransactionConstant.GET_SALES_TRANSACT
  528:  ION_DETAILS)
  529:                                                  .setParameter("transactionId", Integer.parseInt(uniqueId)).setTupleTransformer(
  530:  new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransactionDetails.class)).list();
  531:                          }
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  527:                          if(idType.equalsIgnoreCase("phoneNo")){
  528:                                  salesHeaderDetails = session.createSQLQuery(SalesTransactionConstant.GET_CUSTOMER_DETAILS)
  529:                                                  .setParameter("phoneNo",uniqueId).setResultTransformer(Transformers.aliasToBean
  530:  (CustomerDetails.class)).list();
  531:                          }
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  532:                          if(idType.equalsIgnoreCase("phoneNo")){
  533:                                  salesHeaderDetails = session.createNativeQuery(SalesTransactionConstant.GET_CUSTOMER_DETAILS)
  534:                                                  .setParameter("phoneNo",uniqueId).setTupleTransformer(new com.app.avg.utility.A
  535:  liasToBeanTransformer<>(CustomerDetails.class)).list();
  536:                          }
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SalesTransactionDaoImpl.java
  565:                          
  566:                          transactionList = session.createSQLQuery(SalesTransactionConstant.GET_SALESREGISTER_DETAILS)
  567:                                          .setParameter("fromDate", fdate).setParameter("toDate", tdate)
  568:                                          .setResultTransformer(Transformers.aliasToBean(JasperReportVO.class)).list();
  569:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\IMPL\SALESTRANSACTIONDAOIMPL.JAVA
  570:                          
  571:                          transactionList = session.createNativeQuery(SalesTransactionConstant.GET_SALESREGISTER_DETAILS)
  572:                                          .setParameter("fromDate", fdate).setParameter("toDate", tdate)
  573:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(JasperReportVO.cl
  574:  ass)).list();
  575:                          
*****

```

## com\app\avg\salestransaction\dao\SalesTransactionDao.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\SalesTransactionDao.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\SALESTRANSACTIONDAO.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\SalesTransactionDao.java
    2:  
    3:  import javax.servlet.http.HttpSession;
    4:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\DAO\SALESTRANSACTIONDAO.JAVA
    2:  
    3:  import jakarta.servlet.http.HttpSession;
    4:  
*****

```

## com\app\avg\salestransaction\service\impl\SalesTransactionServiceImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SalesTransactionServiceImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SALESTRANSACTIONSERVICEIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SalesTransactionServiceImpl.java
    1:  package com.app.avg.salestransaction.service.impl;
    2:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SALESTRANSACTIONSERVICEIMPL.JAVA
    1:  package com.app.avg.salestransaction.service.impl;
    2:  import org.springframework.stereotype.Service;
    3:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SalesTransactionServiceImpl.java
    6:  
    7:  import javax.servlet.http.HttpSession;
    8:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SALESTRANSACTIONSERVICEIMPL.JAVA
    7:  
    8:  import jakarta.servlet.http.HttpSession;
    9:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SalesTransactionServiceImpl.java
   10:  import org.hibernate.SessionFactory;
   11:  import org.hibernate.transform.Transformers;
   12:  import org.springframework.beans.factory.annotation.Autowired;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SALESTRANSACTIONSERVICEIMPL.JAVA
   11:  import org.hibernate.SessionFactory;
   12:  
   13:  import org.springframework.beans.factory.annotation.Autowired;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SalesTransactionServiceImpl.java
   23:  
   24:  public class SalesTransactionServiceImpl implements SalesTransactionService {
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SALESTRANSACTIONSERVICEIMPL.JAVA
   24:  
   25:  @Service("salesTransactionService")
   26:  public class SalesTransactionServiceImpl implements SalesTransactionService {
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SalesTransactionServiceImpl.java
   87:                          if(saveSalesTransactionHeaderData.getReportType().equalsIgnoreCase("email")){
   88:                                  salesTranMailDetails = session.createSQLQuery("select st.Customer_EMail as customerEMail,ifnull
   89:  (date_format(st.Transaction_Date,'%m/%d/%Y'),'') as transactionDateStr,st.Customer_Name as customerName from sales_transaction_
   90:  header as st where st.Invoice_Number=:invoiceNumber and st.Is_deleted<>'Y'")
   91:                                                  .setParameter("invoiceNumber", saveSalesTransactionHeaderData.getSaveSalesTrans
   92:  actionHeaderData().get(0).getInvoiceNumber()).setResultTransformer(Transformers.aliasToBean(SalesTransactionHeader.class)).list
   93:  ();
   94:                                  saveSalesTransactionHeaderData.setSaveSalesTransactionHeaderData(salesTranMailDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\IMPL\SALESTRANSACTIONSERVICEIMPL.JAVA
   89:                          if(saveSalesTransactionHeaderData.getReportType().equalsIgnoreCase("email")){
   90:                                  salesTranMailDetails = session.createNativeQuery("select st.Customer_EMail as customerEMail,ifn
   91:  ull(date_format(st.Transaction_Date,'%m/%d/%Y'),'') as transactionDateStr,st.Customer_Name as customerName from sales_transacti
   92:  on_header as st where st.Invoice_Number=:invoiceNumber and st.Is_deleted<>'Y'")
   93:                                                  .setParameter("invoiceNumber", saveSalesTransactionHeaderData.getSaveSalesTrans
   94:  actionHeaderData().get(0).getInvoiceNumber()).setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(SalesTransac
   95:  tionHeader.class)).list();
   96:                                  saveSalesTransactionHeaderData.setSaveSalesTransactionHeaderData(salesTranMailDetails);
*****

```

## com\app\avg\salestransaction\service\SalesTransactionService.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\SalesTransactionService.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\SALESTRANSACTIONSERVICE.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\SalesTransactionService.java
    4:  
    5:  import javax.servlet.http.HttpSession;
    6:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\SALESTRANSACTION\SERVICE\SALESTRANSACTIONSERVICE.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpSession;
    6:  
*****

```

## com\app\avg\users\controller\UserController.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\CONTROLLER\UserController.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\CONTROLLER\USERCONTROLLER.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\CONTROLLER\UserController.java
    4:  
    5:  import javax.servlet.http.HttpServletRequest;
    6:  import javax.servlet.http.HttpSession;
    7:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\CONTROLLER\USERCONTROLLER.JAVA
    4:  
    5:  import jakarta.servlet.http.HttpServletRequest;
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

```

## com\app\avg\users\dao\impl\UserDaoImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java
    6:  
    7:  import javax.servlet.http.HttpSession;
    8:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
    6:  
    7:  import jakarta.servlet.http.HttpSession;
    8:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java
   12:  import org.hibernate.SharedSessionContract;
   13:  import org.hibernate.transform.Transformers;
   14:  import org.springframework.beans.factory.annotation.Autowired;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
   12:  import org.hibernate.SharedSessionContract;
   13:  
   14:  import org.springframework.beans.factory.annotation.Autowired;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java
   24:  
   25:  @Repository
   26:  @Transactional
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
   24:  
   25:  @Repository("userDao")
   26:  @Transactional
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java
   50:                          
   51:                          userDetailsList = (session1).createSQLQuery("select us.User_ID as userId,us.User_Name as userName,us.Us
   52:  er_Login_ID as userLoginID,us.UserEmail as userEmail from users as us where us.User_Login_ID=:username and us.User_Password=AES
   53:  _ENCRYPT(:password,'avgbookstore')")
   54:                                           .setParameter("username", userId).setParameter("password", password.trim())
   55:                                           .setResultTransformer(Transformers.aliasToBean(Users.class)).list();
   56:                          
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
   50:                          
   51:                          userDetailsList = (session1).createNativeQuery("select us.User_ID as userId,us.User_Name as userName,us
   52:  .User_Login_ID as userLoginID,us.UserEmail as userEmail from users as us where us.User_Login_ID=:username and us.User_Password=
   53:  AES_ENCRYPT(:password,'avgbookstore')")
   54:                                           .setParameter("username", userId).setParameter("password", password.trim())
   55:                                           .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(Users.class)).li
   56:  st();
   57:                          
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java
   57:                          /*company Details - For Header details*/
   58:                          storeCompanyDetails = session1.createSQLQuery(SalesTransactionConstant.GET_COMPANY_DETAILS)
   59:                                          .setResultTransformer(Transformers.aliasToBean(CompanyDetails.class)).list();
   60:                          auth.setStoreCompanyDetails(storeCompanyDetails);
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
   58:                          /*company Details - For Header details*/
   59:                          storeCompanyDetails = session1.createNativeQuery(SalesTransactionConstant.GET_COMPANY_DETAILS)
   60:                                          .setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(CompanyDetails.cl
   61:  ass)).list();
   62:                          auth.setStoreCompanyDetails(storeCompanyDetails);
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\IMPL\UserDaoImpl.java
   61:                          storeCompanyDetails = null;
   62:                          BigInteger authCount = (BigInteger) sessionFactory.getCurrentSession().createSQLQuery("select count(*) 
   63:  from  Users u where u.Is_Deleted<>'Y' and u.User_Login_ID='"+userId+"' and u.User_Password=aes_encrypt('"+password+"','avgbooks
   64:  tore') limit 1 ")
   65:                                          .uniqueResult(); 
   66:                          if(authCount.intValue() > 0){
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\IMPL\USERDAOIMPL.JAVA
   63:                          storeCompanyDetails = null;
   64:                          BigInteger authCount = com.app.avg.utility.SystemUtils.bigInt(sessionFactory.getCurrentSession().create
   65:  NativeQuery("select count(*) from  Users u where u.Is_Deleted<>'Y' and u.User_Login_ID='"+userId+"' and u.User_Password=aes_enc
   66:  rypt('"+password+"','avgbookstore') limit 1 ")
   67:                                          .uniqueResult()); 
   68:                          if(authCount.intValue() > 0){
*****

```

## com\app\avg\users\dao\UserDao.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\UserDao.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\USERDAO.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\DAO\UserDao.java
    2:  
    3:  import javax.servlet.http.HttpSession;
    4:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\DAO\USERDAO.JAVA
    2:  
    3:  import jakarta.servlet.http.HttpSession;
    4:  
*****

```

## com\app\avg\users\service\impl\UserServiceImpl.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\UserServiceImpl.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\USERSERVICEIMPL.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\UserServiceImpl.java
    1:  package com.app.avg.users.service.impl;
    2:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\USERSERVICEIMPL.JAVA
    1:  package com.app.avg.users.service.impl;
    2:  import org.springframework.stereotype.Service;
    3:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\UserServiceImpl.java
    4:  
    5:  import javax.servlet.http.HttpSession;
    6:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\USERSERVICEIMPL.JAVA
    5:  
    6:  import jakarta.servlet.http.HttpSession;
    7:  
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\UserServiceImpl.java
   13:  
   14:  public class UserServiceImpl implements UserService {
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\SERVICE\IMPL\USERSERVICEIMPL.JAVA
   14:  
   15:  @Service("userService")
   16:  public class UserServiceImpl implements UserService {
*****

```

## com\app\avg\users\service\UserService.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\SERVICE\UserService.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\SERVICE\USERSERVICE.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\USERS\SERVICE\UserService.java
    2:  
    3:  import javax.servlet.http.HttpSession;
    4:  
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\USERS\SERVICE\USERSERVICE.JAVA
    2:  
    3:  import jakarta.servlet.http.HttpSession;
    4:  
*****

```

## com\app\avg\utility\AliasToBeanTransformer.java  (NEW FILE)
```
Entirely new file added in this migration.
```

## com\app\avg\utility\SystemUtils.java
```diff
Comparing files C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\UTILITY\SystemUtils.java and C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\UTILITY\SYSTEMUTILS.JAVA
***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\UTILITY\SystemUtils.java
    3:  import java.io.IOException;
    4:  import java.util.Scanner;
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\UTILITY\SYSTEMUTILS.JAVA
    3:  import java.io.IOException;
    4:  import java.math.BigInteger;
    5:  import java.util.Scanner;
*****

***** C:\USERS\2249282\APPDATA\LOCAL\TEMP\AVG_BASELINE\JAVA\COM\APP\AVG\UTILITY\SystemUtils.java
    6:  public class SystemUtils {
    7:          public static String hostName = "";
***** C:\USERS\2249282\ONEDRIVE - COGNIZANT\DOCUMENTS\VIBECODE\AVG\BOOKSTORE\AVG\SRC\MAIN\JAVA\COM\APP\AVG\UTILITY\SYSTEMUTILS.JAVA
    7:  public class SystemUtils {
    8:  
    9:          /**
   10:           * Coerce a native-query scalar result to {@link BigInteger}.
   11:           *
   12:           * <p>Hibernate 6 returns {@code Long} (not {@code BigInteger}) for native
   13:           * {@code COUNT(*)} / {@code MAX(...)} on MySQL, which broke the previous
   14:           * {@code (BigInteger)} casts. Routing those results through this helper keeps
   15:           * the callers' declared {@code BigInteger} types (and their {@code .intValue()}
   16:           * usage) working. Returns {@code null} for a {@code null} result.
   17:           */
   18:          public static BigInteger bigInt(Object value) {
   19:                  if (value == null) {
   20:                          return null;
   21:                  }
   22:                  if (value instanceof BigInteger) {
   23:                          return (BigInteger) value;
   24:                  }
   25:                  return BigInteger.valueOf(((Number) value).longValue());
   26:          }
   27:  
   28:          /** Coerce a native-query scalar result to {@link Integer} (see {@link #bigInt}). */
   29:          public static Integer intVal(Object value) {
   30:                  if (value == null) {
   31:                          return null;
   32:                  }
   33:                  if (value instanceof Integer) {
   34:                          return (Integer) value;
   35:                  }
   36:                  return ((Number) value).intValue();
   37:          }
   38:  
   39:          public static String hostName = "";
*****

```

