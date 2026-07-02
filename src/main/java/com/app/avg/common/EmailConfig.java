package com.app.avg.common;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import jakarta.activation.DataSource;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;



import jakarta.activation.*;

import com.app.avg.entity.EmailNotification;
import com.app.avg.entity.PurchaseTransactionHeader;
import com.app.avg.entity.PurchaseTransactionVendorDetails;
import com.app.avg.entity.SalesTransactionHeader;
import com.app.avg.jasperreports.dao.impl.JasperReportDaoImpl;
import com.app.avg.purchase.model.PurchaseVO;
import com.app.avg.salestransaction.model.SalesTransactionVO;

public class EmailConfig {
	
	public static Boolean getEmailConfigTransactionInvoice(SalesTransactionVO saveSalesTransactionHeaderData) {
		Boolean mailSuccess = false;
		String host = "", portNumber = "" ; final String mailFrom,password;
		try{
			SalesTransactionHeader salesDetails  = saveSalesTransactionHeaderData.getSaveSalesTransactionHeaderData().get(0);
			host = "smtp.gmail.com";
			portNumber = "465";
			/*mailFrom = "johnredwings007@gmail.com";//books.cds@arshavidhya.in
			password = "007@johnniresh#";*/
			mailFrom = "books.cds.store@gmail.com";//books.cds.arshavidhya@gmail.com
			password = "avgbookstore@123";
			
			Properties properties = new Properties();
			properties.put("mail.smtp.host", host);
			properties.put("mail.smtp.port", portNumber);
			properties.put("mail.smtp.starttls.enable", "true");
			properties.put("mail.smtp.auth", "true");
			properties.put("mail.smtp.ssl.enable", "true");
			properties.put("mail.user", mailFrom);
			properties.put("mail.password", password);
		/*	
			properties.put("mail.smtp.socketFactory.port", portNumber);
			properties.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
			properties.put("mail.smtp.socketFactory.fallback", "false");*/
			
			Authenticator auth = new Authenticator() {
				@Override
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(mailFrom, password);
				}
			};
			Session session = Session.getInstance(properties, auth);
			MimeMessage m = new MimeMessage(session);
			m.setFrom(new InternetAddress(mailFrom,"AVG Book Store"));
//			String[] strArr={"ravi@msconsortium.co.in","kash@msconsortium.co.in"};
//			String[] strArr={"dhivya@msconsortium.co.in","ahila@msconsortium.co.in"};
			m.setRecipients(Message.RecipientType.TO,  salesDetails.getCustomerEMail());
			m.setSubject("AVG Book Store - Invoice dated "+salesDetails.getTransactionDateStr());
			
			MimeBodyPart messageBodyPart = new MimeBodyPart();
			MimeBodyPart fileBodyPart = new MimeBodyPart();
			Multipart multipart = new MimeMultipart();
			messageBodyPart.setContent("<br><br> Please find the attached PDF for Sales Invoice at AVG book store, Anaikatti, Coimbatore."
					+ " <br><br> Note:  This is an auto-generated email, please do not reply to this mail." , "text/html");
	        String file = saveSalesTransactionHeaderData.getUrl();
	        DataSource source = new FileDataSource(file);
	        String fileName = saveSalesTransactionHeaderData.getFileName();//"attachmentName"
	        fileBodyPart.setDataHandler(new DataHandler(source));
	        fileBodyPart.setFileName(fileName);
	        multipart.addBodyPart(messageBodyPart);
	        multipart.addBodyPart(fileBodyPart);
	        m.setContent(multipart);
			Transport.send(m);
			mailSuccess=true;
		} catch (Exception e){
			e.printStackTrace();
			mailSuccess=false;
		}
		return mailSuccess;
	}
	
	
	public static Boolean sendEmailPurchaseApproved(PurchaseVO purchaseDetailsVo ,HttpServletRequest request,HttpSession userBean,String status) {
		Boolean mailSuccess = false;
		String host = "", portNumber = "", mailFrom = "",password = "";
		try{
			host = "smtp.gmail.com";
			portNumber = "587";
			mailFrom = "books.cds.store@gmail.com";
			password = "avgbookstore@123";
			
			Properties properties = new Properties();
			properties.put("mail.smtp.host", host);
			properties.put("mail.smtp.port", portNumber);
			properties.put("mail.smtp.starttls.enable", "true");
			properties.put("mail.smtp.auth", "true");
			properties.put("mail.user", mailFrom);
			properties.put("mail.password", password);

			final String innerMi = new String(mailFrom);
			final String passwordMi = new String(password);
			Authenticator auth = new Authenticator() {
				@Override
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(innerMi, passwordMi);
				}
			};
			Session session = Session.getInstance(properties, auth);
			MimeMessage m = new MimeMessage(session);
			m.setFrom(new InternetAddress(mailFrom,"AVG Book Store"));
			String orgRequestUrl = request.getRequestURL().toString();
			String[] splitUrl = orgRequestUrl.split("app");
			if(status.equalsIgnoreCase("Prepared")){
				m.setSubject("Pending Purchase Order");
				String recipientMails = "";
				for(EmailNotification mailReceiverDetails : purchaseDetailsVo.getMailReceiverDetails()) {
					recipientMails += mailReceiverDetails.getRecipientEmailAddress()+",";
				}
				m.setRecipients(Message.RecipientType.TO, recipientMails);
				String user = splitUrl[0]+"?status=Prepared";
				String approvelPendingOrders = "";
				for(PurchaseTransactionHeader orderDetails : purchaseDetailsVo.getPurchaseHeaderDetails()) {
					approvelPendingOrders += orderDetails.getInvoiceNumber()+"<br><br>";
				}
				m.setText("<br><br> The following purchase order(s) are pending for approval.<br> <br> "
						+ approvelPendingOrders +"<br><br>"
						+ " Please Approve it by <a target='_blank' id='purchaseApproved_status' attr-purapp='Prepared' href='"+user+"'>clicking here</a> "
						+ " <br><br>Thank You <br><br> "
						+ " <br> Note:  This is an auto-generated email, please do not reply to this mail." ,"UTF-8", "html");	
			}
			if(status.equalsIgnoreCase("Approved")){
				m.setSubject("Purchase Order Approved");
				PurchaseTransactionHeader mailReceiverDetails = purchaseDetailsVo.getPurchaseHeaderDetails().get(0);
				m.setRecipients(Message.RecipientType.TO, mailReceiverDetails.getPurchasePersonMail());
				m.setText("<br><br> The following purchase order(s) are approved. <br><br> "+mailReceiverDetails.getInvoiceNumber()+"<br> <br> "
						+ " Thank You <br><br> "
						+ " <br> Note:  This is an auto-generated email, please do not reply to this mail." ,"UTF-8", "html");	
			}
			if(status.equalsIgnoreCase("email")){
				m.setSubject("Purchase Order Details");
				PurchaseTransactionHeader mailReceiverDetails = purchaseDetailsVo.getSavePurchaseHeaderDetails().get(0);
				m.setRecipients(Message.RecipientType.TO, mailReceiverDetails.getVendorEMail());
				MimeBodyPart messageBodyPart = new MimeBodyPart();
				MimeBodyPart fileBodyPart = new MimeBodyPart();
				Multipart multipart = new MimeMultipart();
				messageBodyPart.setContent("<br><br> We have received a purchase order(s) request from this email address. <br> <br> "
						+ "	Please find attached the invoice for the items purchase order at AVG book store, Anaikatti, Coimbatore."
						+ " <br><br> Note:  This is an auto-generated email, please do not reply to this mail." , "text/html");
		        String file = purchaseDetailsVo.getUrl();
		        DataSource source = new FileDataSource(file);
		        String fileName = purchaseDetailsVo.getFileName();//"attachmentName"
		        fileBodyPart.setDataHandler(new DataHandler(source));
		        fileBodyPart.setFileName(fileName);
		        multipart.addBodyPart(messageBodyPart);
		        multipart.addBodyPart(fileBodyPart);
		        m.setContent(multipart);
			}
			Transport.send(m);
			mailSuccess=true;
		} catch (Exception e){
			e.printStackTrace();
			mailSuccess=false;
		}
		return mailSuccess;
	}
	
	
	public static Boolean sendEmailPurchaseOrder(SalesTransactionVO saveSalesTransactionHeaderData) {
		Boolean mailSuccess = false;
		String host = "", portNumber = "" ; final String mailFrom,password;
		try{
			SalesTransactionHeader salesDetails  = saveSalesTransactionHeaderData.getSaveSalesTransactionHeaderData().get(0);
			host = "smtp.gmail.com";
			portNumber = "587";
			/*mailFrom = "johnredwings007@gmail.com";//books.cds@arshavidhya.in
			password = "007@johnniresh#";*/
			mailFrom = " books.cds.store@gmail.com";//books.cds.arshavidhya@gmail.com
			password = "avgbookstore@123";
			
			Properties properties = new Properties();
			properties.put("mail.smtp.host", host);
			properties.put("mail.smtp.port", portNumber);
			properties.put("mail.smtp.starttls.enable", "true");
			properties.put("mail.smtp.auth", "true");
			properties.put("mail.user", mailFrom);
			properties.put("mail.password", password);
			
			Authenticator auth = new Authenticator() {
				@Override
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(mailFrom, password);
				}
			};
			Session session = Session.getInstance(properties, auth);
			MimeMessage m = new MimeMessage(session);
			m.setFrom(new InternetAddress(mailFrom,"AVG Book Store"));
//			String[] strArr={"ravi@msconsortium.co.in","kash@msconsortium.co.in"};
//			String[] strArr={"dhivya@msconsortium.co.in","ahila@msconsortium.co.in"};
			m.setRecipients(Message.RecipientType.TO,  "john@msconsortium.co.in");
			m.setSubject("AVG Book Store - Invoice dated "+salesDetails.getTransactionDateStr());
			
			MimeBodyPart messageBodyPart = new MimeBodyPart();
			MimeBodyPart fileBodyPart = new MimeBodyPart();
			Multipart multipart = new MimeMultipart();
			messageBodyPart.setContent("<br><br> We have received a purchase order(s) request from this email address. <br> <br> "
					+ "	Please find attached the invoice for the items Sales Invoice at AVG book store, Anaikatti, Coimbatore."
					+ " <br> Note:  This is an auto-generated email, please do not reply to this mail." , "text/html");
	        String file = saveSalesTransactionHeaderData.getUrl();
	        DataSource source = new FileDataSource(file);
	        String fileName = saveSalesTransactionHeaderData.getFileName();//"attachmentName"
	        fileBodyPart.setDataHandler(new DataHandler(source));
	        fileBodyPart.setFileName(fileName);
	        multipart.addBodyPart(messageBodyPart);
	        multipart.addBodyPart(fileBodyPart);
	        m.setContent(multipart);
			Transport.send(m);
			mailSuccess=true;
		} catch (Exception e){
			e.printStackTrace();
			mailSuccess=false;
		}
		return mailSuccess;
	}
}
