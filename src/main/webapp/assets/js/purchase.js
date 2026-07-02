var storeItemDetails = [];
var purchaseModifyStatus = "";
var purchaseList = [];
var puchaseDetails = [];
var productItms = {};
var venderDetails = [];
var vender = {};
var venterSaveAlert = [];
var customerPurchaseAlert = [];
var inventoryDetails = [];
var grnDetails = [];
var publisherDetails = [];
var publisherApprovedDetails = [];
var billingStatus = "";
var modifyBillingStatus = "";
$(document).on('keydown','#purchaseBillingTable tbody td input',function(e){
	var target = e.target;
	var tdtarget = $(target).closest('td');
	var trTarget = $(this).closest('tr');
	if(e.which == "13"){
		if($(tdtarget).next().is('td')){
			$(trTarget).find('.purproduct_qty input').focus();
		}
		if($(tdtarget).is('.purproduct_qty')){
			$(trTarget).next().find('.purproduct_code input').focus();
		}else if($(tdtarget).is('.purproduct_code')){
			$(tdtarget).find('.purproduct_qty input').focus();
		}
	}	
		
}).on('click','.purchaseInvoiceNew',function(){
	purchaseModifyStatus = "new";
}).on('change','#purchasePaymentMode',function(){
//	var metaId = $(this).find('option:selected').attr('attr-metaid');
//	console.log('metaId > '+metaId);
//	$('#purchasePaymentMode option').attr('selected',false);
//	$('#purchasePaymentMode option[attr-metaid='+metaId+']').attr('selected',true);
	
	$('.paymentOptionWrapper > div').css({'display':'none'});
	if($(this).val() == 'Card'){
		$('#cardPaymentMode_purchase').slideDown(); 
	}else if($(this).val() == 'Cheque/DD'){
		$('#chequeDDPaymentMode_purchase').slideDown();
	}else if($(this).val() == 'NEFT'){
		$('#NEFTPaymentMode_purchase').slideDown();
	}
}).on("change","#purchasePaymentMode",function(){
  $(this).find("option[value=" + this.value + "]", this)
  .attr("selected", true).siblings()
  .removeAttr("selected")
}).on('click','.product_search',function(){
	$('.popupContainer').css({'display':'block'}).attr('tabindex','0').focus();
	$('.searchTable').find('input[type="checkbox"]').attr('checked',false);
}).on('click','.purchase_productSearch_ok',function(){
	var productChecked = $('#purchase_productsearch').find('tbody').find('input[type="checkbox"]:checked').length;
	var productTr = $('#purchaseBillingTable').find('tbody').find('tr');
	
	$.each($('#purchaseBillingTable tbody').find('tr').find('.purproduct_code'),function(i,num){
		var target = $(this).find('input');
		if(target.attr('attr-productid') == '' || target.attr('attr-productid') == undefined){
			target.closest('tr').remove();
		}
	});
	/*$(productTr).each(function(trIndex){
		//var empty= $(this).find('td').find('input').val().length != 0;
		//if (empty ==$(this).find('td').length)
		//$(this).remove();
		var prodTr = $(this);
		var prodTd = $(this).find('td');
		$(prodTd).each(function(tdIndex){
			//console.log('Tr :'+trIndex+'Td :'+tdIndex+'Length:'+$(prodTd).length - 1);
			if($(this).find('input').val()!= ''){
				return false;
			}else{
				if(($(prodTd).length - 1) == tdIndex){
					$(prodTr).remove();
				}
			}
		});
	});*/
	/*$.each($(productTr),function(){
		var currentTRtd = $(this).find('td');
		var currentTR = $(this);
		$.each($(currentTRtd),function(index){
			if($(this).find('input').val()!= ''){
				return false;
			}else if($(this).find('input').val() == ''){
			//	console.log($(productTr).length);
				if($(productTr).length == index){
					$(currentTR).remove();
				}
			}
		})
	});*/
	var serialNumber =  $('#purchaseBillingTable').find('tbody').find('tr').length;
	if(serialNumber > 0){
		serialNumber = (serialNumber +1);
	}else{
		serialNumber = 1;
	}
	var rowToAppend = '';
	$.each($('#purchase_productsearch tbody').find('tr td').find('input[type="checkbox"]:checked'), function(i,num) {
		var target = $(this);
		if (target.checked) {
			target.removeAttr("disabled");
		  } else {
			  target.attr("disabled", true);
		  }
		rowToAppend += '<tr><td class="purproduct_SNo"><input type="text" class="textValueControl" value='+(serialNumber + i)+' disabled></td><td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc='+target.closest('tr').find('.search_salesCode').attr('attr-maxdisc')+' attr-productid='+target.closest('tr').find('.search_salesCode').attr('attr-productid')+' value='+target.closest('tr').find('.search_salesCode').html()+'></td>'
		rowToAppend +=	'<td class="purproduct_desc"><input type="text" class="textValueControl" value="'+target.closest('tr').find('.search_salesDesc').html()+'" readonly></td>'
		rowToAppend +=	'<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value='+target.closest('tr').find('.search_salesCode').attr('attr-costprice')+' readonly></td>'
		rowToAppend +=	'<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty='+target.closest('tr').find('.search_salesCode').attr('attr-avlqty')+' value='+target.closest('tr').find('.search_salesCode').attr('attr-avlqty')+' readonly></td>'
		rowToAppend +=	'<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>'
		rowToAppend += '<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td></tr>';
	});
	if(rowToAppend != ""){
		$('#purchaseBillingTable').find('tbody').append(rowToAppend);
	}
	$('#purchaseProduct_search').fadeOut();
//	$('#purchaseBillingTable').find('tbody').find('tr:first').find('.purproduct_qty input').focus();
	$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
		var orderQty = $(this).find('.purproduct_qty input').val();
		if(orderQty == ""){
			$(this).find('.purproduct_qty input').focus();
			return false;
		}
	});
}).on('focusout','.purproduct_code input',function(){
	var target = $(this).closest('tr');
	var searchItemCode = $(this).val();
	var attrProductid = $(this).attr('attr-productid');
	var itemCodeRepeatLength = 0;
	var returnValue = "false";
	if($(this).val() == "" ||  $(this).val() == null || $(this).attr('attr-change') == "true"){
		return false;
	}else{
		if($(this).val() != '' || $(this).val() != null){
			$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
				var targetItemCode = $(this).find('.purproduct_code input').val();
				if(searchItemCode == targetItemCode){
					itemCodeRepeatLength = itemCodeRepeatLength+1;
				}
				if(itemCodeRepeatLength >= 2){
					if(storeItemDetails.length > 0){ 
						for(var i=0;i<storeItemDetails.length;i++){
							if(storeItemDetails[i].itemCode == searchItemCode){
								target.find('.purproduct_code input').attr('attr-productid','');
								target.find('.purproduct_desc input').val('');
								target.find('.purproduct_price input').val('');
								target.find('.purproduct_actqty input').val('');
								target.find('.purproduct_actqty input').attr('attr-orgqty','');
								target.find('.purproduct_qty input').val('');
								target.find('.purproduct_value input').val('');
							}
						}
					}
					showAlertBox("Information","This Book is Already Added in the List.");
					returnValue =  "false";
				}else{
					if(storeItemDetails.length > 0){
						var elseCount = 0;
						for(var i=0;i<storeItemDetails.length;i++){
							if(storeItemDetails[i].itemCode == searchItemCode){
								target.find('.purproduct_code input').attr('attr-productid',storeItemDetails[i].itemID);
								target.find('.purproduct_code input').attr('attr-maxdisc',storeItemDetails[i].maximumDiscount);
								target.find('.purproduct_desc input').val(storeItemDetails[i].itemDescription);
								target.find('.purproduct_price input').val((storeItemDetails[i].itemSellPrice).toFixed(2));
								target.find('.purproduct_actqty input').val(storeItemDetails[i].itemAvailableQuantity);
								target.find('.purproduct_actqty input').attr('attr-orgqty',storeItemDetails[i].itemAvailableQuantity);
								target.find('.purproduct_qty input').val('');
								target.find('.purproduct_value input').val('');
								target.find('.purproduct_qty input').focus();
								elseCount++;
								$.each($('#purchase_productsearch tbody').find('tr'), function(a,num) {
									var target = $(this);
									if(target.find('.search_salesCode').attr('attr-productid') == storeItemDetails[i].itemID){
										if (target.checked) {
											target.find('.tableCheckmarker input').removeAttr("disabled");
										} else {
											target.find('.tableCheckmarker input').prop("disabled", true);
									    }
									}
									if(target.find('.search_salesCode').attr('attr-productid') == attrProductid){
										if (target.checked) {
											target.find('.tableCheckmarker input').removeAttr("disabled");
										} else {
											target.find('.tableCheckmarker input').prop("disabled", false);
									    }
									}
								});
							}
						}
						if(elseCount == 0){
							target.find('.purproduct_code input').attr('attr-productid','');
							target.find('.purproduct_desc input').val('');
							target.find('.purproduct_price input').val('');
							target.find('.purproduct_actqty input').val('');
							target.find('.purproduct_actqty input').attr('attr-orgqty','');
							target.find('.purproduct_qty input').val('');
							target.find('.purproduct_value input').val('');
							showAlertBox("Information","This Book is Not Available.");
						}
					}
				}
			});
			if(returnValue == "false"){
				return false;
			}
		}
	}
	
}).on('keydown','#purchaseBillingTable tbody td',function(e){
	var target = e.target;
	if(e.ctrlKey && e.which == 68 ){
		e.preventDefault();
		var productID = $(target).closest('tr').find('.purproduct_code input').attr('attr-productid');
		if(productID != "" || productID != undefined){
			$.each($('#purchase_productsearch tbody').find('tr'), function(a,num) {
				var target = $(this);
				if(target.find('.search_salesCode').attr('attr-productid') == productID ){
					if (target.checked) {
						target.find('.tableCheckmarker input').removeAttr("disabled");
					} else {
						target.find('.tableCheckmarker input').prop("disabled", false);
				    }
				}
			});
		}
	}
}).on('change keyup blur','.purproduct_qty input',function(event){ 
	var target = $(this);
	var orderQty = Number($(this).closest('tr').find('.purproduct_qty input').val());
	var costPrice = Number($(this).closest('tr').find('.purproduct_price input').val());
	var totalAmount = costPrice * orderQty;
	var netAmount = 0;
	$(this).closest('tr').find('.purproduct_value input').val(totalAmount.toFixed(2));
	$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
		netAmount += Number($(this).find('.purproduct_value input').val());
	});
	$('.purchaseNet_Amount').val(netAmount.toFixed(2));
	target.closest('tr').find('.purproduct_code input').attr('attr-change','true');
}).on('click','#save_purchaseDetails',function(){
//	billingStatus = $(this).attr('attr-status');
	inventoryDetails = [];
	grnDetails = [];
	purchaseList = [];
	puchaseDetails = [];
	venderDetails = []; 
	venterSaveAlert = [];
	customerPurchaseAlert = [];
	
	var valueReturn = "true";
	if($('#purchase_VenderName').val() == "Select Vendor"){
		venterSaveAlert.push("Select Vendor");
	} /*if($('#purchase_VenderPhone').val() == ""){
		venterSaveAlert.push("Phone");
	} */
	if($('#booksSell_Date').val() == ""){
		venterSaveAlert.push("Date");
	} 
	if($('#purchase_VenderEmail').val() != ""){
		var emailValitaion = /^([a-zA-Z0-9_\.\-\+])+\@(([a-zA-Z0-9\-])+\.)+([a-zA-Z0-9]{2,4})+$/;
		if(!emailValitaion.test($('#purchase_VenderEmail').val())){
			venterSaveAlert.push("Enter Valid Email");
		}
	}
	if($('#purchasePaymentMode').val() == ""){
		venterSaveAlert.push("Select Payment Mode");
	} 
	if(venterSaveAlert.length > 0){
		showAlertBox("Validation","Please "+venterSaveAlert.join());
		return false;
	} 
	if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "2"){
		if($('.cardHolder_Name').val().trim() == ""){ 
			customerPurchaseAlert.push("Card Holder Name");
		}
		if($('#purchase_cardType').val().trim() == ""){
			customerPurchaseAlert.push("Card Type");		
		}
		if($('.cardLast_4Digits').val().trim() == ""){
			customerPurchaseAlert.push("Last 4 Digits");
		}
		if($('.cardExpiry_Date').val().trim() == ""){
			customerPurchaseAlert.push("Expiry");
		}
	}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "3"){
		if($('.chequeDD_Number').val().trim() == ""){
			customerPurchaseAlert.push("Cheque / DD Number");
		}
		if($('.chequeProceed_Date').val().trim() == ""){
			customerPurchaseAlert.push("Cheque Date");
		}
	}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "4"){
		if($('.NEFT_RefNumber').val().trim() == ""){
			customerPurchaseAlert.push("NEFT Ref. No.");
		}
		if($('.NEFTProceed_Date').val().trim() == ""){
			customerPurchaseAlert.push("NEFT Date");
		}
	} 
	if($('#purchaseBillingTable tbody').find('tr').length == 0){
		showAlertBox("Information","Please Add Book Details");
		return false;
	}
	if(customerPurchaseAlert.length > 0){
		showAlertBox("Validation","Please Enter the Values for : "+customerPurchaseAlert.join());
		return false;
	} else {
		if(purchaseModifyStatus == "new"){
			productItms["purchaseID"] = $('#purchase_VenderName').attr('attr-purchaseid');
			productItms["vendorName"] = $('#purchase_VenderName option:selected').val();
			productItms["publisherID"] = $('#purchase_VenderName option:selected').attr('attr-pubid');
			productItms["invoiceNumber"] = $('#purchase_VenderName').attr('attr-invoicenumber');
			productItms["vendorAddress"] = $('#purchase_VenderAddress').val();
			productItms["vendorCity"] = $('#purchase_VenderCity').val();
			productItms["vendorState"] = $('#purchase_VenderState').val();
			productItms["vendorZipCode"] = $('#purchase_VenderPinCode').val();
			productItms["vendorEMail"] = $('#purchase_VenderEmail').val();
			productItms["vendorPhone"] = $('#purchase_VenderPhone').val();
			productItms["purchaseDateStr"] = $('#purchase_Date').val();
				
			vender["vendorName"] = $('#purchase_VenderName option:selected').val();
			vender["vendorAddress"] = $('#purchase_VenderAddress').val();
			vender["vendorCity"] = $('#purchase_VenderCity').val();
			vender["vendorState"] = $('#purchase_VenderState').val();
			vender["vendorZipCode"] = $('#purchase_VenderPinCode').val();
			vender["vendorEMail"] = $('#purchase_VenderEmail').val();
			vender["vendorPhone"] = $('#purchase_VenderPhone').val();
			vender["lastPurchaseDateStr"] = $('#purchase_Date').val();
			venderDetails.push(vender);
				
				productItms["transactionPaymentMode"] = $('#purchasePaymentMode option:selected').attr('attr-metaid');
				if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "2"){
					productItms["transactionCardHolderName"] = $('.cardHolder_Name').val();
					productItms["transactionCardType"] = $('#purchase_cardType option:selected').attr('attr-metaid');
					productItms["transactionCardLastdigits"] = $('.cardLast_4Digits').val();
					productItms["transactionCardExpiry"] = $('.cardExpiry_Date').val();
					productItms["transactionReferenceNumber"] = $('.cardLast_4Digits').val();
				}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "3"){
					productItms["chequeDDNumber"] = $('.chequeDD_Number').val();
					productItms["chequeDateStr"] = $('.chequeProceed_Date').val();
					productItms["transactionBank"] = $('.cheque_bankName').val();
					productItms["transactionReferenceNumber"] = $('.chequeDD_Number').val();
				}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "4"){
					productItms["chequeDDNumber"] = $('.NEFT_RefNumber').val();
					productItms["chequeDateStr"] = $('.NEFTProceed_Date').val();
					productItms["transactionBank"] = $('.NEFT_bankName').val();
					productItms["transactionReferenceNumber"] = $('.NEFT_RefNumber').val();
				}
				var totalNetAmount = 0;
				$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
					var target = $(this);
						var bookCostPrice = target.find('.purproduct_price input').val();
						var bookQty = target.find('.purproduct_qty input').val();
						var purchaseItms = {};
						if(target.find('.purproduct_code input').attr('attr-productid') == '' || target.find('.purproduct_code input').attr('attr-productid') == null){
							target.remove();	
						}else{
							if(target.find('.purproduct_qty input').val() == "" || target.find('.purproduct_qty input').val() == 0){
								target.find('.purproduct_qty input').focus();
								valueReturn = "false";
								showAlertBox("Information","Please Enter Order Quantity for All Fields");
							}else{
								purchaseItms["itemID"] =target.find('.purproduct_code input').attr('attr-productid');
								purchaseItms["purchaseDetailsID"] =target.find('.purproduct_code input').attr('attr-purdetid');
								purchaseItms["invoiceNumber"] = $('#purchase_VenderName').attr('attr-invoicenumber');
								purchaseItms["inventoryItemID"] =target.find('.purproduct_code input').attr('attr-productid');
								purchaseItms["itemCode"] =  target.find('.purproduct_code input').val();
								purchaseItms["productCostPrice"] = target.find('.purproduct_price input').val();
								purchaseItms["availableQuantity"] = target.find('.purproduct_actqty input').val();
								purchaseItms["purchaseQuantity"] = target.find('.purproduct_qty input').val();
								purchaseItms["purchaseAmount"] = target.find('.purproduct_value input').val();
								if(modifyBillingStatus != "Prepared" || modifyBillingStatus != "Not Approved"){
									purchaseItms["receivingQuantity"] = target.find('.purproduct_recqty input').val();
								}
								puchaseDetails.push(purchaseItms);
							}
						}
				});
				if(valueReturn == "false"){
					return false;
				}
				productItms["purchaseAmount"] = $('.purchaseNet_Amount').val();
				productItms["purchaseBillingStatus"] = billingStatus;
				purchaseList.push(productItms);
//				var saveProductPurchaseList = {"savePurchaseHeaderDetails" : purchaseList,"savePurchaseDetails" : puchaseDetails,"saveVenderDeatils" : venderDetails,"saveInventoryDetails":inventoryDetails,"saveGRN_Details":grnDetails};
		}else if(purchaseModifyStatus == "modify"){
			$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
				var target = $(this);
				var inventoryItms = {};
				inventoryItms["puchaseId"] =target.find('.purproduct_code input').attr('attr-purdetid');
				inventoryItms["itemID"] =target.find('.purproduct_code input').attr('attr-productid');
				inventoryItms["orderQty"] =target.find('.purproduct_qty input').val();
				inventoryItms["receivingQty"] =target.find('.purproduct_recqty input').val();
				inventoryItms["itemAvailableQuantity"] = target.find('.purproduct_actqty input').val();
				inventoryDetails.push(inventoryItms);
			});
			$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
				var inventoryItms = {};
				var grnItms = {};
				var target = $(this);
				var inventoryItms = {};
				var grnDateStr = target.find('.purproduct_recqty input').attr('attr-grndate');
				if(target.find('.purproduct_code input').attr('change-recvqty') == "true"){
					inventoryItms["puchaseId"] =target.find('.purproduct_code input').attr('attr-purdetid');
					inventoryItms["itemID"] =target.find('.purproduct_code input').attr('attr-productid');
					inventoryItms["orderQty"] =target.find('.purproduct_qty input').val();
					inventoryItms["receivingQty"] = target.find('.purproduct_recqty input').attr('attr-recvqty');
					inventoryItms["itemAvailableQuantity"] = target.find('.purproduct_recqty input').attr('attr-invavlqty');
					inventoryItms["grnDateStr"] = grnDateStr;
					inventoryDetails.push(inventoryItms);
					
					grnItms["purchaseId"]		= target.find('.purproduct_code input').attr('attr-purdetid');
					grnItms["receivedQty"] 	= target.find('.purproduct_recqty input').attr('attr-recvqty');
					grnItms["grnDateString"] 	= grnDateStr;
					grnItms["itemId"]       = target.find('.purproduct_code input').attr('attr-productid');
					grnItms["invoiceNumber"] = $('#purchase_VenderName').attr('attr-invoicenumber');
					grnDetails.push(grnItms);
				}
			});
		}
	}
	var saveProductPurchaseList = {"savePurchaseHeaderDetails" : purchaseList,"savePurchaseDetails" : puchaseDetails,"saveVenderDeatils" : venderDetails,"saveInventoryDetails":inventoryDetails,"saveGRN_Details":grnDetails};
//	console.log('saveProductPurchaseList > '+JSON.stringify(saveProductPurchaseList));
	savePurchaseDetails(saveProductPurchaseList);
}).on('click','.modifyPurchaseProductDetails',function(){
	var purchaseID = $(this).closest('tr').find('.purinvoice_num').attr('attr-purchaseid');
	modifyBillingStatus = $(this).closest('tr').find('.purinvoice_status').html();
	getPurchaseProductList(purchaseID);
	purchaseModifyStatus = "view";
}).on('focusout','#purchase_VenderPhone',function(event){ 
	var venPhoneNo = $('#purchase_VenderPhone').val();
	if(venPhoneNo != ""){
		getVenderDetails(venPhoneNo);
	}
}).on('click','.purchaseInvoicePrint,.purchaseInvoiceEmail',function(){ //dhivya
	var reportType = $(this).attr('attr-reptype');
	var purchaseList = [];
	var purchaseTransactionList = [];
	var purchaseItms = {};
	/*purchase details*/
	var returnStatus = "true";
	if(reportType == "email"){
		if($('#purchase_VenderEmail').val() == ""){
			returnStatus =  "false";
		}
	}
	if(returnStatus == "false"){
		showAlertBox("Information","Vendor Mail Id is Required for Sending Email");
		return false;
	}
	$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
		var target = $(this);
		purchaseItms = {};
		purchaseItms["companyName"] = $('.avgCompanyName').html().split(',')[0];
		purchaseItms["trustName"] = $('.avgCompanyName').html().split(',')[1];
		purchaseItms["deptName"] = $('.avgCompanyName').html().split(',')[2].replace(/&amp;/g, '&');
		purchaseItms["comapnyAddressLine1"] = $('.avgCompanyDetails').html().split(',')[0].trim()+","+$('.avgCompanyDetails').html().split(',')[1].trim()+" - "+$('.avgCompanyDetails').html().split(',')[3].trim()+","+$('.avgCompanyDetails').html().split(',')[2].trim();
		purchaseItms["companyMobileNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[0];
		purchaseItms["companyPhoneNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[1];
		purchaseItms["companyEmail"] = $('.avgCompanyDetails').attr('attr-email');
		
		purchaseItms["invoiceNumber"] = $('#purchase_VenderName').attr("attr-invoicenumber");
		purchaseItms["purchaseDateStr"] = $('#purchase_Date').val();
		purchaseItms["vendorName"] = $('#purchase_VenderName').val();
		purchaseItms["vendorEMail"] = $('#purchase_VenderEmail').val();
		purchaseItms["transactionPaymentMode"] = $('#purchasePaymentMode option:selected').val();
		if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "2"){
			purchaseItms["transactionReferenceNumber"] = "";
		}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "3"){
			/*set current date*/
			var today = new Date($('.chequeProceed_Date').val());
			var dd = today.getDate();
			var mm = today.getMonth()+1; //January is 0!
			var yyyy = today.getFullYear();
			if(dd<10){
			    dd='0'+dd;
			} 
			if(mm<10){
			    mm='0'+mm;
			} 
			var today = dd+'-'+mm+'-'+yyyy;
			purchaseItms["transactionReferenceNumber"] = $('.chequeDD_Number').val()+"/"+ $('.cheque_bankName').val()+"/"+today;
		}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "4"){
			/*set current date*/
			var today = new Date($('.NEFTProceed_Date').val());
			var dd = today.getDate();
			var mm = today.getMonth()+1; //January is 0!
			var yyyy = today.getFullYear();
			if(dd<10){
			    dd='0'+dd;
			} 
			if(mm<10){
			    mm='0'+mm;
			} 
			var today = dd+'-'+mm+'-'+yyyy;
			purchaseItms["transactionReferenceNumber"] = $('.NEFT_RefNumber').val()+"/"+ $('.NEFT_bankName').val()+"/"+today;
		}
//		purchaseItms["itemID"] =target.find('.purproduct_code input').attr('attr-productid');
//		purchaseItms["itemCode"] =  target.find('.purproduct_code input').val();
		purchaseItms["itemDescription"] = target.find('.purproduct_desc input').val();
		purchaseItms["productCostPrice"] = target.find('.purproduct_price input').val();
		purchaseItms["availableQuantity"] = target.find('.purproduct_actqty input').val();
		purchaseItms["purchaseQuantity"] = target.find('.purproduct_qty input').val();
		purchaseItms["purchaseAmount"] = target.find('.purproduct_value input').val();
		purchaseItms["purchaseNetAmount"] = $('.purchaseNet_Amount').val();
		purchaseList.push(purchaseItms);
	});
	var saveProductPurchaseList = { "savePurchaseHeaderDetails" : purchaseList,"reportType":reportType};
	viewTransactionReport(saveProductPurchaseList,reportType);
}).on('keydown','#AvgPurchasePage',function(e){
	if(e.ctrlKey && e.which == 65 ){
		e.preventDefault();
		if(purchaseModifyStatus == "new" || purchaseModifyStatus == "modify"){
			var rowToAppend = '<tr><td class="purproduct_SNo"><input type="text" class="textValueControl" value='+($('#purchaseBillingTable').find('tbody').find('tr').length + 1)+' disabled></td>'+
			'<td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>'+
			'<td class="purproduct_desc"><input type="text" class="textValueControl" readonly=""></td>'+
			'<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>'+
			'<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>'+
			'<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>'+
//			'<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers"></td>'+
			'<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>'+
			'</tr>';
		
			$('#purchaseBillingTable').find('tbody').append(rowToAppend).promise().done(function(){
				$('#purchaseBillingTable').find('tbody').find('tr:last').find('.purproduct_qty:first input').focus();
			});
		}
	}
}).on('keydown','#purchaseBillingTable tbody td',function(e){
	var target = e.target;
	if(purchaseModifyStatus == "new" || purchaseModifyStatus == "modify"){
		if(e.ctrlKey && e.which == 68 ){
			e.preventDefault();
			var productAmount  = Number($(target).closest('tr').find('.purproduct_value input').val());
			var subTot = Number($('.purchaseNet_Amount').val()) - productAmount ;
			$(target).closest('tr').prev('tr').find('td').last().find('input').focus();
			$(target).closest('tr').remove();
			var productID = $(target).closest('tr').find('.purproduct_code input').attr('attr-productid');
			if(productID != "" || productID != undefined){
				$.each($('#purchaseBillingTable tbody').find('tr'), function(a,num) {
					var target = $(this);
					target.find('.purproduct_SNo input').val(a + 1);
					if(target.find('.search_salesCode').attr('attr-productid') == productID ){
						if (target.checked) {
							target.find('.tableCheckmarker input').removeAttr("disabled");
						} else {
							target.find('.tableCheckmarker input').prop("disabled", false);
					    }
					}
				});
			}
			$('.purchaseNet_Amount').val(subTot.toFixed(2));
		}
	}
}).on('click','#purchaseRegisterReportView',function(){
	var fromDate = $('.purchaseRegisterFromDate').val();
	var toDate = $('.purchaseRegisterToDate').val();
	var startDate = new Date(fromDate);
	var endDate = new Date(toDate);

	if(fromDate != "" || toDate != ""){
		if(fromDate == toDate){
			getPurchaseReportDetails(fromDate,toDate);
		}else if (startDate < endDate){
			getPurchaseReportDetails(fromDate,toDate);
		}else{
			showAlertBox("Information","Must be greater than From Date.");
		}
	}else{
		showAlertBox("Information","Please Fill - From Date or To Date");
	}
}).on('focus','.purchaseRegisterFromDate,.purchaseRegisterToDate',function(){
	$('#printPurchaseRegisterDetails').attr('disabled',true);
	$('#excelPurchaseRegisterDetails').attr('disabled',true);
	$('#printPurchaseRegisterDetails').css({"cursor": "not-allowed"});
	$('#excelPurchaseRegisterDetails').css({"cursor": "not-allowed"});
	$('#purchaseRegisterDetails tbody').html('');
})/*.on('click','.purchaseInvoiceEmail',function(){
	var purchaseList = [];
	var purchaseTransactionList = [];
	var purchaseItms = {};
	purchase details
	$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
		var target = $(this);
		purchaseItms = {};
		purchaseItms["companyName"] = $('.avgCompanyName').html().split(',')[0];
		purchaseItms["trustName"] = $('.avgCompanyName').html().split(',')[1];
		purchaseItms["deptName"] = $('.avgCompanyName').html().split(',')[2].replace(/&amp;/g, '&');
		purchaseItms["comapnyAddressLine1"] = $('.avgCompanyDetails').html().split(',')[0].trim()+","+$('.avgCompanyDetails').html().split(',')[1].trim()+" - "+$('.avgCompanyDetails').html().split(',')[3].trim()+","+$('.avgCompanyDetails').html().split(',')[2].trim();
		purchaseItms["companyMobileNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[0];
		purchaseItms["companyPhoneNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[1];
		purchaseItms["companyEmail"] = $('.avgCompanyDetails').attr('attr-email');
		purchaseItms["invoiceNumber"] = $('#purchase_VenderName').attr("attr-invoicenumber");
		purchaseItms["purchaseDateStr"] = $('#purchase_Date').val();
		purchaseItms["vendorName"] = $('#purchase_VenderName').val();
		purchaseItms["vendorEMail"] = $('#purchase_VenderEmail').val();
		purchaseItms["transactionPaymentMode"] = $('#purchasePaymentMode option:selected').val();
		if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "2"){
			purchaseItms["transactionReferenceNumber"] = "";
		}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "3"){
			set current date
			var today = new Date($('.chequeProceed_Date').val());
			var dd = today.getDate();
			var mm = today.getMonth()+1; //January is 0!
			var yyyy = today.getFullYear();
			if(dd<10){
			    dd='0'+dd;
			} 
			if(mm<10){
			    mm='0'+mm;
			} 
			var today = dd+'-'+mm+'-'+yyyy;
			purchaseItms["transactionReferenceNumber"] = $('.chequeDD_Number').val()+"/"+ $('.cheque_bankName').val()+"/"+today;
		}else if($('#purchasePaymentMode option:selected').attr('attr-metaid') == "4"){
			set current date
			var today = new Date($('.NEFTProceed_Date').val());
			var dd = today.getDate();
			var mm = today.getMonth()+1; //January is 0!
			var yyyy = today.getFullYear();
			if(dd<10){
			    dd='0'+dd;
			} 
			if(mm<10){
			    mm='0'+mm;
			} 
			var today = dd+'-'+mm+'-'+yyyy;
			purchaseItms["transactionReferenceNumber"] = $('.NEFT_RefNumber').val()+"/"+ $('.NEFT_bankName').val()+"/"+today;
		}
		purchaseItms["itemDescription"] = target.find('.purproduct_desc input').val();
		purchaseItms["productCostPrice"] = target.find('.purproduct_price input').val();
		purchaseItms["availableQuantity"] = target.find('.purproduct_actqty input').val();
		purchaseItms["purchaseQuantity"] = target.find('.purproduct_qty input').val();
		purchaseItms["purchaseAmount"] = target.find('.purproduct_value input').val();
		purchaseItms["purchaseNetAmount"] = $('.purchaseNet_Amount').val();
		purchaseList.push(purchaseItms);
	});
	var saveProductPurchaseList = { "savePurchaseHeaderDetails" : purchaseList};
	purchaseIvoiceEmail(saveProductPurchaseList);
	var transInvEmailAlert = [];
	if($('#commVolEmail').val() == ""){
		transInvEmailAlert.push("Email");
	}if(transInvEmailAlert.length > 0){
		showAlertBox("Validation","Please Enter the Values for Required Fields : "+transInvEmailAlert.join());
		return false;
	} else{
		var transInvEmail = $('#purchase_VenderEmail').val();
		var regex = /^([a-zA-Z0-9_.+-])+\@(([a-zA-Z0-9-])+\.)+([a-zA-Z0-9]{2,4})+$/;
		if (regex.test(transInvEmail)){
			var transInvEmailList = [];
			var transInvEmailItms = {};
			transInvEmailItms["vendorEMail"] = $('#purchase_VenderEmail').val();
			transInvEmailItms["vendorName"] = $('#purchase_VenderName').val();
			transInvEmailItms["feedBackType"] = "TransactionInvoice";
			transInvEmailList.push(transInvEmailItms);
			var emailTransactionReportList = {"emailTransactionReportList" : transInvEmailList};
//			console.log("saveCommVolunteerList > "+JSON.stringify(saveCommVolunteerList));
			purchaseIvoiceEmail(emailTransactionReportList);
		} else {
			showAlertBox("Validation",'Please Enter Valid Email Id');
			return false;
		}
	} 
})*/.on('click','#excelPurchaseRegisterDetails',function(){
	var fromDate = $('.purchaseRegisterFromDate').val();
	var toDate = $('.purchaseRegisterToDate').val();
	var startDate = new Date(fromDate);
	var endDate = new Date(toDate);

	if(fromDate != "" || toDate != ""){
		if(fromDate == toDate){
			getPurchaseExcelDetails(fromDate,toDate);
		}else if (startDate < endDate){
			getPurchaseExcelDetails(fromDate,toDate);
		}else{
			showAlertBox("Information","Must be greater than From Date.");
		}
	}else{
		showAlertBox("Information","Please Fill - From Date or To Date");
	}
}).on('click','#printPurchaseRegisterDetails',function(){
	var fromDate = $('.purchaseRegisterFromDate').val();
	var toDate = $('.purchaseRegisterToDate').val();
	var startDate = new Date(fromDate);
	var endDate = new Date(toDate);

	if(fromDate != "" || toDate != ""){
		if(fromDate == toDate){
			viewDateWisePurchaseInvoiceReports(fromDate,toDate);
		}else if (startDate < endDate){
			viewDateWisePurchaseInvoiceReports(fromDate,toDate);
		}else{
			showAlertBox("Information","Must be greater than From Date.");
		}
	}else{
		showAlertBox("Information","Please Fill - From Date or To Date");
	}
}).on('keypress','#purchase_VenderPhone',function(event){ 
    if($(this).val().length >= 10){
    	return false;
    }
}).on('click','.changePurchaseProductDetails',function(event){ 
	var purchaseID = $(this).closest('tr').find('.purinvoice_num').attr('attr-purchaseid');
	modifyBillingStatus = $(this).closest('tr').find('.purinvoice_status').html();
	billingStatus = $(this).closest('tr').find('.purinvoice_status').html();
	getPurchaseProductList(purchaseID);
	if(modifyBillingStatus == "Prepared" || modifyBillingStatus == "Not Approved"){
		purchaseModifyStatus = "new";
	}else{
		purchaseModifyStatus = "modify";
	}
}).on('click','.buttonPageChanger',function(){
	billingStatus = "Prepared";
	modifyBillingStatus = "Prepared";
}).on('change','#purchase_productsearch thead th input[type="checkbox"]',function(){
	var state = $(this).prop('checked');
	if(state == true){
		$('#purchase_productsearch').find('tbody').find('tr:visible').find('.tableCheckmarker input[type="checkbox"]').prop('checked',true);
	}else if(state == false){
		$('#purchase_productsearch').find('tbody').find('tr:visible').find('.tableCheckmarker input[type="checkbox"]').prop('checked',false);
	}
}).on('click','.closeReceQtyPopup,.ReceQtypopup_cancel',function(){
	$(this).closest('.receivedQty_container').fadeOut();
}).on('keydown','.receivedQty_container',function(e){
	if(e.which == 27){
		$(this).fadeOut();
	}
}).on('click','.purproduct_recqty',function(){
	$('.receivedQty_container').css({'display':'block'});
	var receivingQty = $(this).find('input').attr('attr-recvqty');
	var grnDate = $(this).find('input').attr('attr-grndate');
	var invAvailableQty = $(this).find('input').attr('attr-invavlqty');
	var orderQty = $(this).closest('tr').find('.purproduct_qty input').val();
	var availableQty = $(this).closest('tr').find('.purproduct_actqty input').val();
	var purchaseId = $(this).closest('tr').find('.purproduct_code input').attr('attr-purdetid');
	var ItemId = $(this).closest('tr').find('.purproduct_code input').attr('attr-productid');
	$('.updateReceivingQty').removeAttr('disabled');
	$('.updateQtyReceivingDate').removeAttr('disabled');
	if(receivingQty <= 0){
		receivingQty = ''
	}
	$('.updateOrderQty').val(orderQty);
	$('.updateReceivingQty').val('');
	$('.updateQtyReceivingDate').val('');
	$('.updateReceivingQty').val(receivingQty);
	$('.updateQtyReceivingDate').val(grnDate);
	$('.updateReceivingQty').attr('attr-invavlqty',invAvailableQty);
	$('.updateReceivingQty').attr('attr-ordqty',orderQty);
	$('.updateReceivingQty').attr('attr-purdetid',purchaseId);
	$('.updateReceivingQty').attr('attr-productid',ItemId);
	$('.updateReceivingQty').attr('attr-actqty',availableQty);
	
	$('.ReceQtypopup_save').attr('disabled',true);
	$('.ReceQtypopup_save').css({"cursor":"not-allowed"});
}).on('change keyup','.updateReceivingQty',function(){
	
	if(Number($(this).val()) >= 0){
		$('.ReceQtypopup_save').removeAttr('disabled');
		$('.ReceQtypopup_save').css({"cursor":"pointer"});
	}else{
		$(this).val(0);
	}
		
	if($(this).val() == 0){
		$('.ReceQtypopup_save').attr('disabled',true);
		$('.ReceQtypopup_save').css({"cursor":"not-allowed"});
	}
	
	/*$('.ReceQtypopup_save').attr('disabled',true);
	$('.ReceQtypopup_save').css({"cursor":"not-allowed"});
	var updateRecvQty = Number($(this).val());
	var orderQty =Number( $('.updateOrderQty').val());
	var recvQty = Number($(this).attr('attr-recvqty'));
	if(updateRecvQty > orderQty){
		if(recvQty == "" || recvQty == undefined){
			$('.updateReceivingQty').val('');
		}else{
			$('.updateReceivingQty').val(recvQty);
		}
		showAlertBox("Information","Please Enter Receiving Quantity less or equal for Order Quantity");
		return false;
	}
	if(updateRecvQty <= recvQty){
		$('.ReceQtypopup_save').attr('disabled',true);
		$('.ReceQtypopup_save').css({"cursor":"not-allowed"});
	}else{
		$('.ReceQtypopup_save').removeAttr('disabled');
		$('.ReceQtypopup_save').css({"cursor":"pointer"});
	}*/
}).on('click','.ReceQtypopup_save',function(){
	/*inventoryDetails = [];
	grnDetails = [];
	purchaseList = [];
	puchaseDetails = [];
	venderDetails = [];
		var inventoryItms = {};
		var grnItms = {};
		inventoryItms["puchaseId"]		= $('.updateReceivingQty').attr('attr-purdetid');
		inventoryItms["itemID"] 		= $('.updateReceivingQty').attr('attr-productid');
		inventoryItms["orderQty"]		= $('.updateReceivingQty').attr('attr-ordqty');
		inventoryItms["receivingQty"] 	= $('.updateReceivingQty').val();
		inventoryItms["itemAvailableQuantity"] = $('.updateReceivingQty').attr('attr-invavlqty');
		inventoryItms["grnDateStr"] 	= $('.updateQtyReceivingDate').val();
		inventoryDetails.push(inventoryItms);
		
		grnItms["purchaseId"]		= $('.updateReceivingQty').attr('attr-purdetid');
		grnItms["receivedQty"] 	= $('.updateReceivingQty').val();
		grnItms["grnDateStr"] 	= $('.updateQtyReceivingDate').val();
		grnDetails.push(grnItms);
	var saveProductPurchaseList = {"savePurchaseHeaderDetails" : purchaseList,"savePurchaseDetails" : puchaseDetails,"saveVenderDeatils" : venderDetails,"saveInventoryDetails":inventoryDetails,"saveGRN_Details":grnDetails};
	//console.log('saveProductPurchaseList > '+JSON.stringify(saveProductPurchaseList));
	savePurchaseDetails(saveProductPurchaseList);*/
	var avlReceivedQty;
	$.each($('#purchaseBillingTable tbody').find('tr'), function(i,num) {
		var target = $(this);
		if(target.find('.purproduct_code input').attr('attr-productid') == $('.updateReceivingQty').attr('attr-productid')){
			avlReceivedQty  =  Number(target.find('.purproduct_recqty input').attr('attr-itemavlqty'));
			avlReceivedQty =  Number($('.updateReceivingQty').val()) + avlReceivedQty;
			target.find('.purproduct_recqty input').val(avlReceivedQty);
			target.find('.purproduct_code input').attr('change-recvqty','true');
			target.find('.purproduct_recqty input').attr('attr-recvqty',$('.updateReceivingQty').val());
			target.find('.purproduct_recqty input').attr('attr-grnDate',$('.updateQtyReceivingDate').val());
		}
	});
	$('.updateReceivingQty').attr('attr-productid','')
	$('.updateReceivingQty').val('');
	$('.updateQtyReceivingDate').val('');
	$('.ReceQtypopup_cancel').trigger('click');
}).on('change','#purchase_VenderName',function(){
	var publisherId = $('#purchase_VenderName option:selected').attr('attr-pubid');
	$('#purchase_VenderAddress').val('');
	$('#purchase_VenderCity').val('');
	$('#purchase_VenderState').val('');
	$('#purchase_VenderPinCode').val('');
	$('#purchase_VenderPhone').val('');
	$('#purchase_VenderEmail').val('');
	if(publisherDetails.length > 0){
		for(var i=0;i<publisherDetails.length;i++){
			if(publisherDetails[i].publisherID == publisherId){	
				$('#purchase_VenderAddress').val(publisherDetails[i].publisherAddressLine1);
				$('#purchase_VenderCity').val(publisherDetails[i].publisherCity);
				$('#purchase_VenderState').val(publisherDetails[i].publisherState);
				$('#purchase_VenderPinCode').val(publisherDetails[i].publisherZipCode);
				$('#purchase_VenderPhone').val(publisherDetails[i].publisherContactPhone);
				$('#purchase_VenderEmail').val(publisherDetails[i].publisherContactEmail);
			}
		}
	}
	
	if(publisherId != "" || publisherId != undefined){
		getVenderDetails(publisherId);
	}
}).on('click','.changePurchaseApproved',function(event){ 
	var purchaseID = $(this).closest('tr').find('.purapproved_num').attr('attr-purchaseid');
//	modifyBillingStatus = $(this).closest('tr').find('.purinvoice_status').html();
	getPurchaseAppProduct(purchaseID);
//	purchaseModifyStatus = "modify";
}).on('click','#purchaseProductApproved',function(){
	var purchaseID = $('#purchaseApp_VenderName').attr('attr-purchaseid');
	var approvedStatus = $('#purchaseAppStatus_Check').find('input:checked').prop('value');
//	var notApproved = "";
//	purchaseProductAppStatus(purchaseID,approvedStatus,notApproved);
	var notApproved = $('#purchaseRejectResons option:selected').val();
	if(approvedStatus == "Not Approved"){
		if(notApproved == ""){
			showAlertBox("Information","Select Reason");
		}else{
			purchaseProductAppStatus(purchaseID,approvedStatus,notApproved);
		}
	}else{
		purchaseProductAppStatus(purchaseID,approvedStatus,"");
	}
}).on('change','.purproduct_recqty input',function(){
	console.log("Receiving Qty Change");
}).on('click','.setFocusPurchase',function(event){
	focusSetter = event.target;
}).on('keydown','#AvgPurchasePage',function(e){
	if(e.ctrlKey && e.which == 83){
		if(purchaseModifyStatus == "new" || purchaseModifyStatus == "modify"){
			e.preventDefault();
			$('.product_search').trigger('click');
		}
	}
}).on('change','.purproduct_code input',function(){
	$(this).attr('attr-change','false');
}).on('click','#printPurchaseInvoiceDetails',function(){
	//var purchaseID = $(this).closest('tr').find('.purinvoice_num').attr('attr-purchaseid');
	//modifyBillingStatus = $(this).closest('tr').find('.purinvoice_status').html();
	
	var purchaseID = $('#purchase_VenderName').attr('attr-purchaseid');
	viewPurchaseDetailsReport(purchaseID );
	
	
});

function getPurchaseDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.Busyloader_container').fadeIn().css({"display":"flex"}); 
		},
		complete: function() {
			$('.Busyloader_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
//				var customerProductsDescriptionList = res.customerProductsDescriptionList;
				publisherDetails = res.publisherDetails;
				
				storeItemDetails = res.customerProductsDescriptionList;
//				var customerProductsDescriptionListLength = customerProductsDescriptionList.length;
				var sp = ''; var sc='';
				/*if(customerProductsDescriptionList.length > 0){
					for(var p=0;p<customerProductsDescriptionListLength;p++){
						sp += '<tr><td class="tableCheckmarker"><input type="checkbox"></td><td class="search_salesCode" attr-avlqty='+customerProductsDescriptionList[p].itemAvailableQuantity+' attr-productid='+customerProductsDescriptionList[p].itemID+' attr-maxdisc='+customerProductsDescriptionList[p].maximumDiscount+' attr-costprice='+customerProductsDescriptionList[p].itemCostPrice+'>'+customerProductsDescriptionList[p].itemCode+'</td>';
						sp += '<td class="search_salesDesc">'+customerProductsDescriptionList[p].itemDescription+'</td><td class="search_salesPrice" style="display:none">'+(customerProductsDescriptionList[p].itemSellPrice).toFixed(2)+'</td>';
						sp += '<td class="search_salesPublisher">'+customerProductsDescriptionList[p].itemPublishedBy+'</td></tr>';
					}
				}*/
				var salesTransactionMetadataList = res.salesTransactionMetadataList;
				var salesTransactionMetadataListLength = salesTransactionMetadataList.length;
				var pmHtml = '';
				var ctHtml = '<option attr-metaid="0" value="">Select Card Type</option>'
				if(salesTransactionMetadataListLength > 0){
					for(var m=0;m<salesTransactionMetadataListLength;m++){
						if(salesTransactionMetadataList[m].metadataType == "PaymentMode"){
							pmHtml += '<option attr-metaid='+salesTransactionMetadataList[m].metadataId+' value="'+salesTransactionMetadataList[m].metadataName+'">'+salesTransactionMetadataList[m].metadataName+'</option>';
						}
						if(salesTransactionMetadataList[m].metadataType == "CardType"){
							ctHtml += '<option attr-metaid='+salesTransactionMetadataList[m].metadataId+' value="'+salesTransactionMetadataList[m].metadataName+'">'+salesTransactionMetadataList[m].metadataName+'</option>';
						}
					}
				}
				if(publisherDetails.length > 0){
					var loadPublisherDetails = '<option>Select Vendor</option>';
					for(var i=0;i<publisherDetails.length;i++){
						loadPublisherDetails += '<option attr-pubid='+publisherDetails[i].publisherID+'>'+publisherDetails[i].publisherName+'</option>';
					}
					$('#purchase_VenderName').append(loadPublisherDetails);
				}
				
//				$('#purchase_productsearch tbody').html(sp);
				$('#purchasePaymentMode').html(pmHtml);
				$('#purchase_cardType').html(ctHtml);
			} else {
				showAlertBox("Failure",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function savePurchaseDetails(saveProductPurchaseList){
	$.ajax({
	type: "POST",
	url: contextPath +'/app/purchase/savePurchaseDetails.do?',
	data:JSON.stringify(saveProductPurchaseList),
	contentType: 'application/json; charset=utf-8',
	dataType: 'json',
	beforeSend: function() {
		$('.loading_container').css({"display":"block"}); 
	},
	complete: function() {
		$('.loading_container').css({"display":"none"});
	},
	success : function(res) {
	if(res.valid){
		$('#purchase_VenderName').attr('attr-invoiceNumber',res.url);
//		$('.cancel_btn').trigger('click');
		
		if(modifyBillingStatus == "Prepared" || modifyBillingStatus == "Not Approved"){
			$('.purproduct_recqty').css({'display':'none'});
			$('.customerDetailSection').find('.selectValueControl').attr('disabled',true);
			$('.customerDetailSection').find('.textValueControl').attr('disabled',true);
			$('.customerDetailSection').find('.select_Field').attr('disabled',true);
			$('.purchaseInvoicePrint').css({'display':'none'});
			$('.purchaseInvoiceEmail').css({'display':'none'});
		}else{
			$('.product_search').css({'display':"none"});
			$('.purproduct_recqty').css({'display':'inline'});
			$('.selectValueControl').attr('disabled',true);
			$('.textValueControl').attr('disabled',true);
			$('.select_Field').attr('disabled',true);
			/*$('#save_purchaseDetails').attr('disabled',true);
			$('#save_purchaseDetails').css({"cursor":"not-allowed"});*/
			$('.purchaseInvoicePrint').css({'display':'block'});
			$('.purchaseInvoiceEmail').css({'display':'block'});
		}
		
		/*$('.purchaseInvoicePrint').css({'display':'block'});
		$('.purchaseInvoiceEmail').css({'display':'block'});
		$('.purchaseInvoiceEmail').css({'cursor':'not-allowed'});*/
		
		$('.ReceQtypopup_cancel').trigger('click');
		var purchaseID = $('#purchase_VenderName').attr('attr-purchaseid');
		getPurchaseProductList(purchaseID);
//		getPurchaseProductDetails();
		showAlertBox("Success","Purchase Order Details Successfully Saved");
	} else {
		showAlertBox("Failure","Purchase Details not saved : ",res.responseMsg);
	}
	} ,error : function(xhr, textStatus, errorThrown){
		showAlertBox("Exception",errorThrown);
	}
	});
};

function getPurchaseProductDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseProductDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
				var purchaseProductDetails = res.purchaseProductDetails;
				if(purchaseProductDetails.length > 0){
					var loadPurchaseProductDetails = '';
					for(var i=0;i<purchaseProductDetails.length;i++){
						loadPurchaseProductDetails += '<tr><td class="purinvoice_num" attr-purchaseid='+purchaseProductDetails[i].purchaseID+'>'+purchaseProductDetails[i].invoiceNumber+'</td>'
						loadPurchaseProductDetails += '<td class="purinvoice_date">'+purchaseProductDetails[i].purchaseDateStr+'</td>'
						loadPurchaseProductDetails += '<td class="purinvoice_custname">'+purchaseProductDetails[i].vendorName+'</td>'
						loadPurchaseProductDetails += '<td class="purinvoice_value">'+(purchaseProductDetails[i].purchaseAmount).toFixed(2)+'</td>'
						loadPurchaseProductDetails += '<td class="purinvoice_status">'+purchaseProductDetails[i].purchaseBillingStatus+'</td>'
						loadPurchaseProductDetails += '<td class="purinvoice_viewsub linker titleRemove"><a class="modifyPurchaseProductDetails" data-page="avgpurchasepage">View</a></td><td class="purinvoice_viewsub linker titleRemove"><a class="changePurchaseProductDetails" data-page="avgpurchasepage">Modify</a></td></tr>'
					}
					$('#purchaseBillingViewTable tbody').html(loadPurchaseProductDetails);
					$('.total_Records').html(purchaseProductDetails.length);
				} else {
					showAlertBox("Information","No Records");
				}
			} else {
				showAlertBox("Failure",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getPurchaseProductList(purchaseID){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseProductList.do?',
		data : {"uniqueId" : purchaseID,"idType" : "purchaseId"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				var purchaseHeaderDetails = res.purchaseHeaderDetails;
				var purchaseProductList = res.purchaseProductList;
				getVenderDetails(purchaseHeaderDetails[0].publisherID);
				setTimeout(function(){
					if(purchaseHeaderDetails.length > 0){
						for(var i=0;i<purchaseHeaderDetails.length;i++){
							$('#purchase_VenderName').val(purchaseHeaderDetails[0].vendorName);
							$('#purchase_VenderName').attr('attr-purchaseid',purchaseHeaderDetails[0].purchaseID);
							$('#purchase_VenderName').attr('attr-invoiceNumber',purchaseHeaderDetails[0].invoiceNumber);
							$('#purchase_VenderPhone').val(purchaseHeaderDetails[0].vendorPhone);
							$('#purchase_Date').val(purchaseHeaderDetails[0].purchaseDateStr);
							$('#purchase_VenderAddress').val(purchaseHeaderDetails[0].vendorAddress);
							$('#purchase_VenderEmail').val(purchaseHeaderDetails[0].vendorEMail);
							$('#purchase_VenderCity').val(purchaseHeaderDetails[0].vendorCity);
							$('#purchase_VenderState').val(purchaseHeaderDetails[0].vendorState);
							$('#purchase_VenderPinCode').val(purchaseHeaderDetails[0].vendorZipCode);
							$('#purchasePaymentMode option[attr-metaid='+purchaseHeaderDetails[0].transactionPaymentMode+']').attr('selected',true);
							if(purchaseHeaderDetails[0].transactionPaymentMode == 2){
								$('.paymentOptionWrapper > div').css({'display':'none'});
								$('#cardPaymentMode_purchase').slideDown();
								$('.cardHolder_Name').val(purchaseHeaderDetails[0].transactionCardHolderName);
								$('#purchase_cardType option[attr-metaid='+purchaseHeaderDetails[0].transactionCardType+']').attr('selected',true);
								$('.cardLast_4Digits').val(purchaseHeaderDetails[0].transactionCardLastdigits);
								$('.cardExpiry_Date').val(purchaseHeaderDetails[0].transactionCardExpiry);
							}else if(purchaseHeaderDetails[0].transactionPaymentMode == 3){
								$('.paymentOptionWrapper > div').css({'display':'none'});
								$('#chequeDDPaymentMode_purchase').slideDown();
								$('.cheque_bankName').val(purchaseHeaderDetails[0].transactionBank);
								$('.chequeDD_Number').val(purchaseHeaderDetails[0].chequeDDNumber);
								$('.chequeProceed_Date').val(purchaseHeaderDetails[0].chequeDateStr);
							}else if(purchaseHeaderDetails[0].transactionPaymentMode == 4){
								$('.paymentOptionWrapper > div').css({'display':'none'});
								$('#NEFTPaymentMode_purchase').slideDown();
								$('.NEFT_bankName').val(purchaseHeaderDetails[0].transactionBank);
								$('.NEFT_RefNumber').val(purchaseHeaderDetails[0].chequeDDNumber);
								$('.NEFTProceed_Date').val(purchaseHeaderDetails[0].chequeDateStr);
							}
							$('.purchaseNet_Amount').val((purchaseHeaderDetails[0].purchaseAmount).toFixed(2));
							var purcBillStatus = purchaseHeaderDetails[0].purchaseBillingStatus;
							if( purcBillStatus == "Not Approved"){
								purcBillStatus = (purcBillStatus + ' : - <span>'+purchaseHeaderDetails[0].reasonForNotApproved+'</span>')
								$('#purchaseOrderStatus').html(purcBillStatus);
							}else{
								$('#purchaseOrderStatus').html(purcBillStatus);
							}
						}
					}
					
					if(purchaseProductList.length > 0){
						$('.purproduct_recqty').css({'display':'inline'});
						$('#purchaseBillingTable tbody').html('');
						var loadPurchaseDetails = '';
						for(var i=0;i<purchaseProductList.length;i++){
							loadPurchaseDetails += '<tr><td class="purproduct_SNo"><input type="text" class="textValueControl" value='+(i+1)+' disabled></td><td class="purproduct_code"><input type="text" class="textValueControl" attr-change="true" attr-productid='+purchaseProductList[i].itemID+' attr-purdetid='+purchaseProductList[i].purchaseDetailsID+' value='+purchaseProductList[i].itemCode+'></td>'
							loadPurchaseDetails +=	'<td class="purproduct_desc"><input type="text" class="textValueControl" value="'+purchaseProductList[i].itemDescription+'" readonly></td>'
							loadPurchaseDetails +=	'<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_Numbers" value='+(purchaseProductList[i].productCostPrice).toFixed(2)+' readonly></td>'
							loadPurchaseDetails +=	'<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" value='+purchaseProductList[i].availableQuantity+' readonly></td>'
							loadPurchaseDetails +=	'<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers" value='+purchaseProductList[i].purchaseQuantity+'></td>'
//							if(purchaseModifyStatus == "modify" ){
//								if(purchaseProductList[i].purchaseQuantity <= purchaseProductList[i].receivingQuantity){
//									loadPurchaseDetails +=	'<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-invavlqty='+purchaseProductList[i].inventoryAvailableQty+' attr-itemavlqty='+purchaseProductList[i].receivingQty+' value='+purchaseProductList[i].receivingQty+' readonly></td>'
//								}else{
//									loadPurchaseDetails +=	'<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-recvqty='+purchaseProductList[i].receivingQuantity+' value='+purchaseProductList[i].receivingQuantity+'></td>'
//								}
//							}
							if(purchaseProductList[i].purchaseBillingStatus != "Prepared" || purchaseProductList[i].purchaseBillingStatus != "Not Approved"){
								loadPurchaseDetails +=	'<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-invavlqty='+purchaseProductList[i].inventoryAvailableQty+' attr-itemavlqty='+purchaseProductList[i].receivingQty+' value='+purchaseProductList[i].receivingQty+' readonly></td>'
							}		
							loadPurchaseDetails += '<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_Numbers" value='+(purchaseProductList[i].purchaseAmount).toFixed(2)+' readonly></td></tr>';
							$.each($('#purchase_productsearch tbody').find('tr'), function(a,num) {
								var target = $(this);
								if(purchaseProductList[i].itemID == target.find('.search_salesCode').attr('attr-productid')){
									if (target.checked) {
										target.find('.tableCheckmarker input').removeAttr("disabled");
									} else {
										target.find('.tableCheckmarker input').prop("disabled", true);
								    }
								}
							});
						}
						$('#purchaseBillingTable tbody').append(loadPurchaseDetails).promise().done(function(){
							$('#purchaseBillingTable').find('tbody').find('tr').last().find('.purproduct_qty').find('input').focus();
						});
					}
					if(modifyBillingStatus == "Prepared" || modifyBillingStatus == "Not Approved"){
						$('.purproduct_recqty').css({'display':'none'});
						$('.customerDetailSection').find('.selectValueControl').attr('disabled',true);
						$('.customerDetailSection').find('.textValueControl').attr('disabled',true);
						$('.customerDetailSection').find('.select_Field').attr('disabled',true);
						$('.purchaseInvoicePrint').css({'display':'none'});
						$('.purchaseInvoiceEmail').css({'display':'none'});
					}else{
						$('.product_search').css({'display':"none"});
						$('.purproduct_recqty').css({'display':'inline'});
						$('.selectValueControl').attr('disabled',true);
						$('.textValueControl').attr('disabled',true);
						$('.select_Field').attr('disabled',true);
						
						$('.purchaseInvoicePrint').css({'display':'block'});
						$('.purchaseInvoiceEmail').css({'display':'block'});
					}
					if(purchaseModifyStatus == "new" || purchaseModifyStatus == "modify"){
//						$('.purproduct_recqty input').removeAttr('disabled');
					}else if(purchaseModifyStatus == "view"){
//						$('.purproduct_recqty').css({'display':'none'});
//						$('#save_purchaseDetails').attr('disabled',true);
//						$('#save_purchaseDetails').css({"cursor":"not-allowed"});
						$('#save_purchaseDetails').css({'display':'none'});
						$('#avg_cancelbtn').css({'display':'none'});
						$('.purchaseInvoicePrint').css({'display':'none'});
						$('.purchaseInvoiceEmail').css({'display':'none'});
						$("#printPurchaseInvoiceDetails").css({'display':'block'});
					}
				},1000);
				
				
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function viewTransactionReport(saveProductPurchaseList,reportType){
	$.ajax({
		type: "POST",
		url: contextPath +'/app/purchase/viewTransactionReport.do?',
		data:JSON.stringify(saveProductPurchaseList),
		contentType: 'application/json; charset=utf-8',
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				$('.alertClose').trigger('click');
				if(reportType == "pdf"){
					if(res.url != ""){
						var temp = res.url;
						openPrintDialog ( temp );
					}
					showAlertBox("Success","Purchase Order Details Pdf Generated Successfully");
				}else if(reportType == "email"){
					showAlertBox("Success","Purchase Order Details Email Sent Successfully");
				}
//				showAlertBox("Success","Pdf Generated successfully");
			}else {
				showAlertBox("Failure",res.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getVenderDetails(publisherId){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseProductList.do?',
		data : {"uniqueId" : publisherId,"idType" : "publisherProductDetails"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
//				var venderDetails = res.venderDetails;
				/*if(venderDetails.length > 0){
					for(var i=0;i<venderDetails.length;i++){
						$('#purchase_VenderName').val(venderDetails[0].vendorName);
						$('#purchase_VenderPhone').val(venderDetails[0].vendorPhone);
						$('#purchase_VenderAddress').val(venderDetails[0].vendorAddress);
						$('#purchase_VenderEmail').val(venderDetails[0].vendorEMail);
						$('#purchase_VenderCity').val(venderDetails[0].vendorCity);
						$('#purchase_VenderState').val(venderDetails[0].vendorState);
						$('#purchase_VenderPinCode').val(venderDetails[0].vendorZipCode);
					}
				}*/
				
				var customerProductsDescriptionList = res.customerProductsDescriptionList;
				storeItemDetails = res.customerProductsDescriptionList;
				if(customerProductsDescriptionList.length > 0){
					var sp = '';
					for(var p=0;p<customerProductsDescriptionList.length;p++){
						sp += '<tr><td class="tableCheckmarker"><input type="checkbox"></td><td class="search_salesCode" attr-avlqty='+customerProductsDescriptionList[p].itemAvailableQuantity+' attr-productid='+customerProductsDescriptionList[p].itemID+' attr-maxdisc='+customerProductsDescriptionList[p].maximumDiscount+' attr-costprice='+customerProductsDescriptionList[p].itemCostPrice+'>'+customerProductsDescriptionList[p].itemCode+'</td>';
						sp += '<td class="search_salesDesc">'+customerProductsDescriptionList[p].itemDescription+'</td><td class="search_salesPrice" style="display:none">'+(customerProductsDescriptionList[p].itemSellPrice).toFixed(2)+'</td>';
						sp += '<td class="search_salesPublisher">'+customerProductsDescriptionList[p].itemPublishedBy+'</td></tr>';
					}
					$('#purchase_productsearch tbody').html(sp);
				}
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getPurchaseReportDetails(registerfromDate,registertoDate){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseReportDetails.do?',
		data:{fromDate : registerfromDate , toDate : registertoDate},
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {			
			if(res.valid){
				var salesRegisterList = res.salesRegisterList;
				$('#purchaseRegisterDetails tbody').html('');
				if(salesRegisterList.length > 0){
					$('#printPurchaseRegisterDetails').removeAttr('disabled');
					$('#excelPurchaseRegisterDetails').removeAttr('disabled');
					$('#printPurchaseRegisterDetails').css({"cursor": "pointer"});
					$('#excelPurchaseRegisterDetails').css({"cursor": "pointer"});
					
					var loadSalesRegisterList = '';
					for(var i=0;i<salesRegisterList.length;i++){
						loadSalesRegisterList += '<tr><td class="purchReg_ordDate">'+salesRegisterList[i].transactionDate+'</td>'
						loadSalesRegisterList += '<td class="purchReg_ordNo">'+salesRegisterList[i].invoiceNo+'</td><td class="purchReg_payMode">'+salesRegisterList[i].transactionPaymentMode+'</td>'
						loadSalesRegisterList += '<td class="purchReg_payRef">'+salesRegisterList[i].transactionPaymentReferenceNumber+'</td><td class="purchReg_ttl_amt">'+salesRegisterList[i].totalAmount+'</td>'
						loadSalesRegisterList += '</td><td class="purchReg_books">'+salesRegisterList[i].books_Total+'</td>'
						loadSalesRegisterList += '<td class="purchReg_photos">'+salesRegisterList[i].photos_Total+'</td><td class="purchReg_cds">'+salesRegisterList[i].cd_Total+'</td>'
						loadSalesRegisterList += '<td class="purchReg_beeds">'+salesRegisterList[i].beeds+'</td></tr>'
					}
					$('#purchaseRegisterDetails tbody').append(loadSalesRegisterList);
				}
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function purchaseIvoiceEmail(saveProductPurchaseList){
	$.ajax({
		type: "POST",
		url: contextPath +'/app/purchase/emailTransactionReport.do?',
		data:JSON.stringify(saveProductPurchaseList),
		contentType: 'application/json; charset=utf-8',
		dataType: 'json',
		success : function(res) {
			if(res.valid){
				showAlertBox("Success","Email Sent Successfully");
			} else {
				showAlertBox("Failure","Data not saved : "+res.responseMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});

};

function getPurchaseExcelDetails(fromDate,toDate){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/jasperReports/getPurchaseExcelDetails.do?',
		data:{fromDate : fromDate , toDate : toDate},
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {			
			if(res.valid){
				$('#tiggerPurchaseExcelFileAngerTag').prop('href',contextPath+'/assets/purchaseRegisterExcel/'+res.url);
				$('#tiggerPurchaseExcelFileAngerTag')[0].click();
				setTimeout(function(){
					deleteSalesRegisterDetails(res.url,"Purcahse");
				},5000);
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function viewDateWisePurchaseInvoiceReports(registerfromDate,registertoDate){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/jasperReports/viewDateWisePurchaseInvoiceReports.do?',
		data:{fromDate : registerfromDate , toDate : registertoDate,reportType : "pdf"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				if(res.url != ""){
					var temp = res.url;
					openPrintDialog ( temp );
//					showAlertBox("Success","Pdf Generated successfully");
				}
			}else {
				showAlertBox("Failure",res.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getPurchaseApprovedDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseApprovedDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.Busyloader_container').fadeIn().css({"display":"flex"}); 
		},
		complete: function() {
			$('.Busyloader_container').css({"display":"none"});
		},
		success : function(res) {			
			if(res.valid){
				var purchaseApprovedDetails = res.purchaseApprovedDetails;
				if(purchaseApprovedDetails.length > 0){
					var sp = '';
					for(var i=0;i<purchaseApprovedDetails.length;i++){
						sp += ' <tr><td class="purapproved_num" attr-purchaseid='+purchaseApprovedDetails[i].purchaseID+'>'+purchaseApprovedDetails[i].invoiceNumber+'</td><td class="purapproved_date">'+purchaseApprovedDetails[i].purchaseDateStr+'</td>'
						sp += ' <td class="purapproved_custname">'+purchaseApprovedDetails[i].vendorName+'</td><td class="purapproved_value">'+purchaseApprovedDetails[i].purchaseAmount+'</td>'
						sp += ' <td class="purapproved_status">'+purchaseApprovedDetails[i].purchaseBillingStatus+'</td>'
						//sp += ' <td class="purapproved_viewsub linker titleRemove"><a class="" data-page="purchaseapprovedview">View</a></td>'
						sp += ' <td class="purapproved_view linker titleRemove"><a class="changePurchaseApproved" data-page="purchaseapprovedview">Modify</a></td></tr>' 
					}
					$('#purchaseApprovedViewTable tbody').append(sp);
					$('.total_Records').html(purchaseApprovedDetails.length);
				}
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getPurchaseAppVenDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.Busyloader_container').fadeIn().css({"display":"flex"}); 
		},
		complete: function() {
			$('.Busyloader_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
				publisherApprovedDetails = res.publisherDetails;
				if(publisherApprovedDetails.length > 0){
					var loadPublisherDetails = '<option>Select Vendor</option>';
					for(var i=0;i<publisherApprovedDetails.length;i++){
						loadPublisherDetails += '<option attr-pubid='+publisherApprovedDetails[i].publisherID+'>'+publisherApprovedDetails[i].publisherName+'</option>';
					}
					$('#purchaseApp_VenderName').append(loadPublisherDetails);
				}
				
				var salesTransactionMetadata = res.salesTransactionMetadataList;
				var salesTransactionMetadataListLength = salesTransactionMetadata.length;
				var RRHtml = '<option attr-metaid="0" value="">Select Reason</option>'
				if(salesTransactionMetadataListLength > 0){
					for(var m=0;m<salesTransactionMetadataListLength;m++){
						if(salesTransactionMetadata[m].metadataType == "OrderRejectReason"){
							RRHtml += '<option attr-metaid='+salesTransactionMetadata[m].metadataId+' value="'+salesTransactionMetadata[m].metadataName+'">'+salesTransactionMetadata[m].metadataName+'</option>';
						}
					}
					$('#purchaseRejectResons').append(RRHtml);
				}
			} else {
				showAlertBox("Failure",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};
function getPurchaseAppProduct(purchaseID){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/getPurchaseProductList.do?',
		data : {"uniqueId" : purchaseID,"idType" : "purchaseId"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				var purchaseHeaderDetails = res.purchaseHeaderDetails;
				var purchaseProductList = res.purchaseProductList;
				setTimeout(function(){
					if(purchaseHeaderDetails.length > 0){
						for(var i=0;i<purchaseHeaderDetails.length;i++){
							$('#purchaseApp_VenderName').val(purchaseHeaderDetails[0].vendorName);
							$('#purchaseApp_VenderName').attr('attr-purchaseid',purchaseHeaderDetails[0].purchaseID);
							$('#purchaseApp_VenderName').attr('attr-invoiceNumber',purchaseHeaderDetails[0].invoiceNumber);
							$('#purchaseApp_VenderPhone').val(purchaseHeaderDetails[0].vendorPhone);
							$('#purchaseApp_VenderAddress').val(purchaseHeaderDetails[0].vendorAddress);
							$('#purchaseApp_VenderEmail').val(purchaseHeaderDetails[0].vendorEMail);
							$('#purchaseApp_VenderCity').val(purchaseHeaderDetails[0].vendorCity);
							$('#purchaseApp_VenderState').val(purchaseHeaderDetails[0].vendorState);
							$('#purchaseApp_VenderPinCode').val(purchaseHeaderDetails[0].vendorZipCode);
							$('#purchaseApp_Date').val(purchaseHeaderDetails[0].purchaseDateStr);
							$('.purchaseAppView_Amount').val((purchaseHeaderDetails[0].purchaseAmount).toFixed(2));
						}
					}
					
					if(purchaseProductList.length > 0){
						$('.purproduct_recqty').css({'display':'inline'});
						$('#purchaseBillingTable tbody').html('');
						var loadPurchaseDetails = '';
						for(var i=0;i<purchaseProductList.length;i++){
							loadPurchaseDetails += '<tr><td class="apprproduct_SNo"><input type="number" class="textValueControl" value='+(i+1)+' disabled></td><td class="apprproduct_code"><input type="text" class="textValueControl" attr-productid='+purchaseProductList[i].itemID+' attr-purdetid='+purchaseProductList[i].purchaseDetailsID+' value='+purchaseProductList[i].itemCode+'></td>'
							loadPurchaseDetails +=	'<td class="apprproduct_desc"><input type="text" class="textValueControl" value="'+purchaseProductList[i].itemDescription+'" readonly></td>'
							loadPurchaseDetails +=	'<td class="apprproduct_price"><input type="text" class="textValueControl allowOnly_Numbers" value='+(purchaseProductList[i].productCostPrice).toFixed(2)+' readonly></td>'
							loadPurchaseDetails +=	'<td class="apprproduct_avlqty"><input type="text" class="textValueControl allowOnly_Numbers" value='+purchaseProductList[i].availableQuantity+' readonly></td>'
							loadPurchaseDetails +=	'<td class="apprproduct_ordqty"><input type="text" class="textValueControl allowOnly_Numbers" value='+purchaseProductList[i].purchaseQuantity+'></td>'
							loadPurchaseDetails += '<td class="apprproduct_value"><input type="text" class="textValueControl allowOnly_Numbers" value='+(purchaseProductList[i].purchaseAmount).toFixed(2)+' readonly></td></tr>';
						}
						$('#purchaseApproved_tableView tbody').html(loadPurchaseDetails);
					}
					$('.selectValueControl').attr('disabled',true);
					$('.textValueControl').attr('disabled',true);
					$('.select_Field').attr('disabled',true);
					$('#purchaseRejectResons').removeAttr('disabled');
				},1000);
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};


function purchaseProductAppStatus(purchaseID,approvedStatus,notApproved){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/purchaseProductAppStatus.do?',
		data : {"purchaseID" : purchaseID, "approvedStatus":approvedStatus,"notApprovedReason": notApproved},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				$('.cancel_btn').trigger('click');
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};


function viewPurchaseDetailsReport(purchaseId){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/purchase/viewPurchaseDetailsReport.do?',
		data: {"uniqueId" : purchaseId},
		contentType: 'application/json; charset=utf-8',
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
					///$('.alertClose').trigger('click');
				if(res.url != ""){
					var temp = res.url;
					openPrintDialog ( temp );
				}
				showAlertBox("Success","Purchase Order Details Pdf Generated Successfully");
//				showAlertBox("Success","Pdf Generated successfully");
			}else {
				showAlertBox("Failure",res.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};
