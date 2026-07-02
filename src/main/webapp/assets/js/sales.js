var subTotal = 0;
var originalAmtTotal = 0;
var storeItemDetails = [];
var billingStatus = '';
var confirmBillingType = '';
var focusSetter = '';
var invoiceModifyStatus = '';
$(document).on('change','#paymentMode',function(){
	$('.paymentOptionWrapper > div').css({'display':'none'});
	if($(this).val() == 'Card'){
		$('#cardPaymentMode').slideDown(); 
	}else if($(this).val() == 'Cheque/DD'){
		$('#chequeDDPaymentMode').slideDown();
	}else if($(this).val() == 'NEFT'){
		$('#NEFTPaymentMode').slideDown();
	}
	if($(this).val() == 'Cash'){
		$('#payment_receivedMode').slideUp(); 
	}else{
		$('#payment_receivedMode').slideDown(); 
	}
}).on("change","#paymentMode",function(){
	  $(this).find("option[value=" + this.value + "]", this)
	  .attr("selected", true).siblings()
	  .removeAttr("selected")
	}).on('click','.product_search',function(){
	$('.popupContainer').css({'display':'block'}).attr('tabindex','0').focus();
	$('.searchTable').find('input[type="checkbox"]').attr('checked',false);
}).on('click','.sales_productSearch_ok',function(){
	var productChecked = $('#sales_productsearch').find('tbody').find('input[type="checkbox"]:checked').length;
	var rowToAppend = '';
	var productTr = $('#salesBillingTable tbody');
	$.each($('#salesBillingTable tbody').find('tr').find('.product_code'),function(i,num){
//		var currentTRtd = $(this).find('td');
//		var currentTR = $(this);
		var target = $(this).find('input');
		if(target.attr('attr-productid') == '' || target.attr('attr-productid') == undefined){
			target.closest('tr').remove();
		}
		/*$.each($(currentTRtd),function(index){
			if($(this).find('input').val()!= ''){
				return false;
			}else if($(this).find('input').val() == ''){
				if($(productTr).length == index){
					$(currentTR).remove();
				}
			}
		})*/
	});
//	if($('#salesBillingTable tbody').find('tr').length > 0){
//		$.each($('#sales_productsearch tbody').find('tr td').find('input[type="checkbox"]:checked'), function(i,num) {
//			var target = $(this);
//			$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
//				var billingTarget = $(this).find('.product_code input').attr('attr-productid');
//				if(billingTarget == target.closest('tr').find('.search_salesCode').attr('attr-productid')){
//					return false;
//				}else{
//					rowToAppend += '<tr><td class="product_code"><input type="text" class="textValueControl" attr-maxdisc='+target.closest('tr').find('.search_salesCode').attr('attr-maxdisc')+' attr-productid='+target.closest('tr').find('.search_salesCode').attr('attr-productid')+' value='+target.closest('tr').find('.search_salesCode').html()+'></td>'
//					rowToAppend +=	'<td class="product_desc"><input type="text" class="textValueControl" value="'+target.closest('tr').find('.search_salesDesc').html()+'" readonly></td>'
//					rowToAppend +=	'<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value='+target.closest('tr').find('.search_salesPrice').text()+' readonly></td>'
//					rowToAppend +=	'<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty='+target.closest('tr').find('.search_salesCode').attr('attr-avlqty')+' value='+target.closest('tr').find('.search_salesCode').attr('attr-avlqty')+' readonly></td>'
//					rowToAppend +=	'<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>'
//					rowToAppend +=	'<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>'
//					rowToAppend +=	'<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>'	
//					rowToAppend += '<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td></tr>';
//				}
//			});
//		});
//	}else{
		var serialNumber =  $('#salesBillingTable').find('tbody').find('tr').length;
		if(serialNumber > 0){
			serialNumber = (serialNumber +1);
		}else{
			serialNumber = 1;
		}
		$.each($('#sales_productsearch tbody').find('tr td').find('input[type="checkbox"]:checked'), function(i,num) {
			var target = $(this);
			if (target.checked) {
				target.removeAttr("disabled");
			  } else {
				  target.attr("disabled", true);
			  }
			rowToAppend += '<tr><td class="product_SNo"><input type="number" class="textValueControl" value='+(serialNumber + i)+' disabled></td>'
			rowToAppend += '<td class="product_code"><input type="text" class="textValueControl" attr-change='+target.closest('tr').find('.search_salesCode').attr('attr-change')+' attr-maxdisc='+target.closest('tr').find('.search_salesCode').attr('attr-maxdisc')+' attr-productid='+target.closest('tr').find('.search_salesCode').attr('attr-productid')+' value='+target.closest('tr').find('.search_salesCode').html()+'></td>'
			rowToAppend +=	'<td class="product_desc"><input type="text" class="textValueControl" value="'+target.closest('tr').find('.search_salesDesc').html()+'" readonly></td>'
			rowToAppend +=	'<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value='+target.closest('tr').find('.search_salesPrice').html()+' readonly></td>'
			rowToAppend +=	'<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty='+target.closest('tr').find('.search_salesCode').attr('attr-avlqty')+' value='+target.closest('tr').find('.search_salesCode').attr('attr-avlqty')+' readonly></td>'
			rowToAppend +=	'<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers" attr-minord='+target.closest('tr').find('.search_salesOrdQty input').attr('attr-minord')+' attr-maxord='+target.closest('tr').find('.search_salesOrdQty input').attr('attr-maxord')+' value="'+target.closest('tr').find('.search_salesOrdQty input').val()+'"></td>'
			rowToAppend +=	'<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>'
			rowToAppend +=	'<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>'	
			rowToAppend += '<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td></tr>';
		});
//	}
	if(rowToAppend != ""){
//		$('#salesBillingTable tbody').html('');
		$('#salesBillingTable').find('tbody').append(rowToAppend);
		
	}
	
	$('#salesProduct_search').fadeOut();
	$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
		var orderQty = $(this).find('.product_qty input').val();
		if(orderQty == ""){
			$(this).find('.product_qty input').focus();
			return false;
		}else{
			$(this).first().find('.product_qty input').focus();
			return false;
		}
	});
//	$('#salesBillingTable').find('tbody tr').eq(0).find('.product_qty input').focus();
}).on('keypress keyup blur','.allowOnly_Numbers',function(event){ 
    if ((event.which < 48 || event.which > 57)) {
        event.preventDefault();
    }
}).on('keypress keyup blur','.allowOnly_DotNumbers',function(event){ 
	 if(event.which != 46 && (event.which < 47 || event.which > 59)){
        event.preventDefault();
        if ((event.which == 46) && ($(this).indexOf('.') != -1)) {
            event.preventDefault();
        }
	  }
}).on('focusout','.product_qty input',function(event){ 
	/*var bookPrice = $(this).closest('tr').find('.product_price input').val();
	var bookQty = $(this).closest('tr').find('.product_qty input').val();
    var availableQty = $(this).closest('tr').find('.product_actqty input').attr('attr-orgqty');
	var bookDis = $(this).closest('tr').find('.product_disc input').val();
	var totalAmt = 0.00;
	if(bookDis == ""){
		totalAmt = bookQty * bookPrice;
	}else{
		totalAmt = (bookQty * bookPrice) - (bookQty * bookPrice * bookDis) / 100;
	}
	 $(this).closest('tr').find('.product_actqty input').val(Number(availableQty - bookQty));
	 $(this).closest('tr').find('.product_value input').val(totalAmt);
		$(this).closest('tr').find('.product_disc input').focus();*/
	focusSetter = event.target;
	var target = $(this);
	var productCode = target.closest('tr').find('.product_code input').val();
	var orderQty  = Number(target.val());
	var minOrdQty = Number($(this).closest('tr').find('.product_qty input').attr('attr-minord'));
	var maxOrdQty = Number($(this).closest('tr').find('.product_qty input').attr('attr-maxord'));
	if(orderQty > 0){
		if(minOrdQty > 0){
	    	if(minOrdQty > orderQty){
		    	showAlertBox("Information","Code ' "+productCode+" '  Min. Order Quantity : "+minOrdQty);
		    	target.val('');
		    	return false;
		    }
	    }
	    if(maxOrdQty > 0){
	    	 if(maxOrdQty < orderQty){
	 	    	showAlertBox("Information","Code ' "+productCode+" '  Max. Order Quantity : "+maxOrdQty);
	 	    	target.val('');
	 	    	return false;
	 	    }
	    }
	}
}).on('change keyup blur','.product_disc input',function(event){ 
	if($(this).closest('tr').find('.product_qty input').val() == "" || $(this).closest('tr').find('.product_qty input').val() == undefined){
		focusSetter = event.target;
//		console.log('checks:'+focusSetter);
		if($(this).closest('tr').find('.product_code input').attr('attr-productid') != "" || $(this).closest('tr').find('.product_code input').attr('attr-productid') == undefined){
			showAlertBox("Validation","Please Enter Quantity");
			$(this).closest('tr').find('.product_disc input').val('');
			$(this).closest('tr').find('.product_discPrice input').val('');
			$(this).closest('tr').find('.product_value input').val('');
		}
	}else{
		var grossTotal = 0;
		var netAmount = 0;
		
		$(this).closest('tr').find('.product_value input').val('');
		var bookPrice = $(this).closest('tr').find('.product_price input').val();
		var bookQty = $(this).closest('tr').find('.product_qty input').val();
		var bookDis = $(this).closest('tr').find('.product_disc input').val();
		var totalAmt = 0.00;
		var discAmt = 0.00;
		totalAmt = (bookQty * bookPrice) - (bookQty * bookPrice * bookDis) / 100;
		discAmt = (bookQty * bookPrice) - ((bookQty * bookPrice) - (bookQty * bookPrice * bookDis) / 100);
	 
		$(this).closest('tr').find('.product_discPrice input').val(discAmt.toFixed(2));	
		$(this).closest('tr').find('.product_value input').val(totalAmt.toFixed(2));
		
		$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
			var targetAmount = $(this).find('.product_value input').val();
			grossTotal += Number($(this).find('.product_price input').val() * $(this).find('.product_qty input').val());
			netAmount += Number(targetAmount);
		});
		$('.bookPrice_SubTotal').val(grossTotal.toFixed(2));
		$('.bookPrice_Discount').val(Number(grossTotal-netAmount).toFixed(2));
		var deliveryCharge = Number( $('.bookDelivery_Charge').val() );
		if(deliveryCharge != "" || deliveryCharge != undefined){
			netAmount = netAmount + deliveryCharge;
		}
		$('.bookTotal_Amount').val(netAmount.toFixed());
	}
})/*.on('change keyup blur','.product_value input',function(event){ 
	subTotal = 0;
	originalAmtTotal = 0;
	$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
		var targetAmount = $(this).find('.product_value input').val();
		originalAmtTotal += Number($(this).find('.product_price input').val() * $(this).find('.product_qty input').val());
		subTotal += Number(targetAmount);
	});
	$('.bookPrice_SubTotal').val(originalAmtTotal.toFixed(2));
	$('.bookPrice_Discount').val(Number(originalAmtTotal-subTotal).toFixed(2));
	var deliveryCharge = Number( $('.bookDelivery_Charge').val() );
	if(deliveryCharge != "" || deliveryCharge != undefined){
		netAmount = Number(subTotal + deliveryCharge);
	}
	$('.bookTotal_Amount').val(subTotal.toFixed(2));
})*/.on('change keyup blur','.bookDelivery_Charge',function(event){ 
	var deliveryCharge = Number($('.bookDelivery_Charge').val());
//	var taxAmount = Number($('.bookDelivery_TaxAmt').val());
	var totalAmount;
//	if(taxAmount != "" || taxAmount != 0){
//		totalAmount = Number(subTotal + deliveryCharge + taxAmount);
//	}else{
		totalAmount = Number(subTotal + deliveryCharge);
//	}
	$('.bookTotal_Amount').val(totalAmount.toFixed());
}).on('change keyup blur','.bookDelivery_TaxAmt',function(event){ 
	$('.bookTotal_Amount').val('');
	var deliveryCharge = Number($('.bookDelivery_Charge').val());
	var taxAmount = Number($('.bookDelivery_TaxAmt').val());
	var totalAmount = Number(subTotal + deliveryCharge + taxAmount);
	$('.bookTotal_Amount').val(totalAmount.toFixed());
}).on('click','#saveBookSellDetails,#saveAndPrintSellDetails,#saveAndCloseSellDetails,#saveAndEmailSellDetails',function(){
	billingStatus = $(this).attr('attr-status');
	confirmBillingType = $(this).attr('attr-reporttype');
	var returnStatus = "true";
	if(confirmBillingType == "email"){
		if($('#customer_Email').val() == ""){
			returnStatus =  "false";
		}
	}
	if(returnStatus == "false"){
		showAlertBox("Information","Customer Mail Id is Required for Sending Email");
		return false;
	}
	var customerList = [];
	var transactionList = [];
	var customerItms = {};
	var customerDetails = [];
	var customer = {};
	var customerSaveAlert = [];
	var customerTrasAlert = [];
	var valueReturn = "true";
	if($('#customer_Name').val() == ""){
		customerSaveAlert.push("Name");
	} if($('#customer_Phone').val() == ""){
		customerSaveAlert.push("Phone");
	}
	if($('#customer_Address').val() == ""){
		customerSaveAlert.push("Address");
	}
	if($('#booksSell_Date').val() == ""){
		customerSaveAlert.push("Date");
	}
	/*if($('#customer_Email').val() == ""){
		customerSaveAlert.push("Email");
	}*/
	if($('#customer_Email').val() != ""){
		var emailValitaion = /^([a-zA-Z0-9_\.\-\+])+\@(([a-zA-Z0-9\-])+\.)+([a-zA-Z0-9]{2,4})+$/;
		if(!emailValitaion.test($('#customer_Email').val())){
			customerSaveAlert.push("Please Enter Valid Email");
		}
	}
	if($('#paymentMode').val() == ""){
		customerSaveAlert.push("Select Payment Mode");
	} 
	if($('#st_deliveryMode').val() == ""){
		customerSaveAlert.push("Select Delivery Mode");
	} 
	if(customerSaveAlert.length > 0){
		showAlertBox("Validation","Please Enter the Values for : "+customerSaveAlert.join());
		return false;
	} 
	if($('#paymentMode option:selected').attr('attr-metaid') == "2"){
		if($('.cardHolder_Name').val().trim() == ""){
			customerTrasAlert.push("Card Holder Name");
		}
		if($('#st_cardType').val().trim() == ""){
			customerTrasAlert.push("Card Type");		
		}
		if($('.cardLast_4Digits').val().trim() == ""){
			customerTrasAlert.push("Last 4 Digits");
		}
		if($('.cardExpiry_Date').val().trim() == ""){
			customerTrasAlert.push("Expiry");
		}
	}else if($('#paymentMode option:selected').attr('attr-metaid') == "3"){
		if($('.chequeDD_Number').val().trim() == ""){
			customerTrasAlert.push("Cheque / DD Number");
		}
		if($('.chequeProceed_Date').val().trim() == ""){
			customerTrasAlert.push("Cheque Date");
		}
	}else if($('#paymentMode option:selected').attr('attr-metaid') == "4"){
		if($('.NEFT_RefNumber').val().trim() == ""){
			customerTrasAlert.push("NEFT Ref. No.");
		}
		if($('.NEFTProceed_Date').val().trim() == ""){
			customerTrasAlert.push("NEFT Date");
		}
	} 
	if($('#st_deliveryMode option:selected').attr('attr-metaid') != "0"){
		if($('.bookShippTo_Name').val().trim() == ""){
			customerTrasAlert.push("Ship To Name");
		}
		if($('.bookShippTo_Address').val().trim() == ""){
			customerTrasAlert.push("Ship To Address");
		}
		if($('.bookShippTo_City').val().trim() == ""){
			customerTrasAlert.push("Ship To City");
		}
		if($('.bookShippTo_State').val().trim() == ""){
			customerTrasAlert.push("Ship To State");
		}
		if($('.bookShippTo_Country').val().trim() == ""){
			customerTrasAlert.push("Ship To Country");
		}
		if($('.bookShippTo_PinCode').val().trim() == ""){
			customerTrasAlert.push("Ship To PinCode");
		}
		if($('.bookShippTo_Phone').val().trim() == ""){
			customerTrasAlert.push("Ship To Phone");
		}
	}
	if($('#salesBillingTable tbody').find('tr:first').find('.product_code input').attr('attr-productid') == '' || $('#salesBillingTable tbody').find('tr:first').find('.product_code input').attr('attr-productid') == null ){
		showAlertBox("Information","Please Add Book Details");
		return false;
	}
//	if($('.bookPrice_SubTotal').val() == "" || $('.bookPrice_SubTotal').val() == 0 ||  $('.bookTotal_Amount').val() == "" || $('.bookTotal_Amount').val() == 0){
//		$('#salesBillingTable tbody').children('tr:first').find('.product_value input').focus();
//		return false;
//	}
	if(customerTrasAlert.length > 0){
		showAlertBox("Validation","Please Enter the Values for : "+customerTrasAlert.join());
		return false;
	} else {
			customerItms["transactionId"] = 0;
			customerItms["customerName"] = $('#customer_Name').val();
			customerItms["invoiceNumber"] = $('#customer_Name').attr('attr-invoicenumber');
			customerItms["customerAddress"] = $('#customer_Address').val();
			customerItms["customerCity"] = $('#customer_City').val();
			customerItms["customerState"] = $('#customer_State').val();
			customerItms["customerCountry"] = $('#customer_Country').val();
			customerItms["customerZipCode"] = $('#customer_PinCode').val();
			customerItms["customerEMail"] = $('#customer_Email').val();
			customerItms["customerPhone"] = $('#customer_Phone').val();
			customerItms["transactionDateStr"] = $('#booksSell_Date').val();
			customerItms["orderNumber"] = $('#booksSell_orderNo').val();
			customerItms["shippToName"] = $('.bookShippTo_Name').val();
			customerItms["shippToAddress"] = $('.bookShippTo_Address').val();
			customerItms["shippToPhone"] = $('.bookShippTo_Phone').val();
			customerItms["shippToCity"] = $('.bookShippTo_City').val();
			customerItms["shippToState"] = $('.bookShippTo_State').val();
			customerItms["shippToCountry"] = $('.bookShippTo_Country').val();
			customerItms["shippToZipCode"] = $('.bookShippTo_PinCode').val();
			
			customer["customerName"] = $('#customer_Name').val();
			customer["customerAddress"] = $('#customer_Address').val();
			customer["customerCity"] = $('#customer_City').val();
			customer["customerState"] = $('#customer_State').val();
			customer["customerCountry"] = $('#customer_Country').val();
			customer["customerZipCode"] = $('#customer_PinCode').val();
			customer["customerEMail"] = $('#customer_Email').val();
			customer["customerPhone"] = $('#customer_Phone').val();
			customer["lastTransactionDateStr"] = $('#booksSell_Date').val();
			customerDetails.push(customer);
			
			customerItms["transactionPaymentMode"] = $('#paymentMode option:selected').attr('attr-metaid');
			if($('#paymentMode option:selected').attr('attr-metaid') == "2"){
				customerItms["transactionCardHolderName"] = $('.cardHolder_Name').val();
				customerItms["transactionCardType"] = $('#st_cardType option:selected').attr('attr-metaid');
				customerItms["transactionCardLastdigits"] = $('.cardLast_4Digits').val();
				customerItms["transactionCardExpiry"] = $('.cardExpiry_Date').val();
//				customerItms["transactionReferenceNumber"] = $('.cardLast_4Digits').val();
			}else if($('#paymentMode option:selected').attr('attr-metaid') == "3"){
				customerItms["chequeDDNumber"] = $('.chequeDD_Number').val();
				customerItms["chequeDateStr"] = $('.chequeProceed_Date').val();
				customerItms["transactionBank"] = $('.cheque_bankName').val();
				customerItms["transactionReferenceNumber"] = $('.chequeDD_Number').val();
			}else if($('#paymentMode option:selected').attr('attr-metaid') == "4"){
				customerItms["chequeDDNumber"] = $('.NEFT_RefNumber').val();
				customerItms["chequeDateStr"] = $('.NEFTProceed_Date').val();
				customerItms["transactionBank"] = $('.NEFT_bankName').val();
				customerItms["transactionReferenceNumber"] = $('.NEFT_RefNumber').val();
			}
			if($('#paymentMode option:selected').attr('attr-metaid') != "1"){
				customerItms["receiptNumber"] = $('.receipt_number').val();
				customerItms["receiptDateStr"] = $('.receipt_Date').val();
			}
			customerItms["transactionDeliveryMode"] = $('#st_deliveryMode option:selected').attr('attr-metaid');
			var totalNetAmount = 0;
			$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
				var target = $(this);
					var bookPrice = target.find('.product_price input').val();
					var bookQty = target.find('.product_qty input').val();
					var bookDis = target.find('.product_disc input').val();
					var transactionItms = {};
					if(target.find('.product_code input').attr('attr-productid') == '' || target.find('.product_code input').attr('attr-productid') == null){
						target.remove();	
					}else{
						if(target.find('.product_qty input').val() == "" || target.find('.product_qty input').val() == 0){
							valueReturn = "false";
							showAlertBox("Information","Please Enter Order Quantity for All Fields");
							target.find('.product_qty input').focus();
						}else{
							transactionItms["itemID"] =target.find('.product_code input').attr('attr-productid');
							transactionItms["inventoryItemID"] =target.find('.product_code input').attr('attr-productid');
//							transactionItms["itemISBNCode"] = target.find('.product_code input').val();
							transactionItms["itemCode"] =  target.find('.product_code input').val();
							transactionItms["transactionRate"] = target.find('.product_price input').val();
							transactionItms["availableQty"] = Number( target.find('.product_actqty input').val() - target.find('.product_qty input').val() );
							transactionItms["transactionQuantity"] = target.find('.product_qty input').val();
							transactionItms["transactionDiscountPercentage"] = target.find('.product_disc input').val();
							transactionItms["transactionDiscountAmount"] = (bookPrice * bookQty) - ((bookQty * bookPrice) - (bookQty * bookPrice * bookDis) / 100);
							transactionItms["transcationValue"] = (bookPrice * bookQty);
							transactionItms["transactionAmount"] = target.find('.product_value input').val();
							transactionList.push(transactionItms);
							totalNetAmount += Number(target.find('.product_value input').val());
						}
					}
			});
			if(valueReturn == "false"){
				return false;
			}
			/*if(totalNetAmount != $('.bookTotal_Amount').val()){
				$('#salesBillingTable tbody').children('tr:last').find('.product_value input').focus();
				return false;
			}*/
			var deliveryCharge = Number($('.bookDelivery_Charge').val());
//			var taxAmount = Number($('.bookDelivery_TaxAmt').val());
			var totalBookAmount = Number($('.bookTotal_Amount').val());
			
			customerItms["bookPrice_SubTotal"] = $('.chequeDD_Number').val();
			customerItms["transactionGrossValue"] = $('.bookPrice_SubTotal').val();
			customerItms["transactionTotalDiscount"] = $('.bookPrice_Discount').val();
			customerItms["transactionDeliveryCharges"] = deliveryCharge.toFixed(2);
//			customerItms["transactionTax"] = taxAmount.toFixed(2);
			customerItms["transactionNetAmount"] = totalBookAmount.toFixed(2);
			customerItms["salesInvoiceBillingStatus"] = billingStatus;
			customerList.push(customerItms);
			
			var saveBookSellDetailsList = { "saveSalesTransactionHeaderData" : customerList,"saveSalesTransactionDetailsData" : transactionList,"saveCustomerDeatils" : customerDetails};
//			console.log('saveBookSellDetailsList > '+JSON.stringify(saveBookSellDetailsList));
			saveBookSellDetails(saveBookSellDetailsList);
	}
}).on('click','#printBookSellDetails,#sendEmail_sellingDetails',function(){
	var reportType = $(this).attr('attr-reporttype');
	confirmBillingType = $(this).attr('attr-reporttype');
	var returnStatus = "true";
	if(confirmBillingType == "email"){
		if($('#customer_Email').val() == ""){
			returnStatus =  "false";
		}
	}
	if(returnStatus == "false"){
		showAlertBox("Information","Customer Mail Id is Required for Sending Email");
		return false;
	}
	var customerList = [];
	var transactionList = [];
	var customerItms = {};
	/*company details*/
	$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
		var target = $(this);
		customerItms = {};
		var bookPrice = target.find('.product_price input').val();
		var bookQty = target.find('.product_qty input').val();
		var bookDis = target.find('.product_disc input').val();
		customerItms["itemDescription"] = target.find('.product_desc input').val();
		customerItms["transactionRate"] = target.find('.product_price input').val();
		customerItms["transactionQuantity"] = target.find('.product_qty input').val();
		customerItms["transcationValue"] = target.find('.product_value input').val();
		customerItms["companyName"] = $('.avgCompanyName').html().split(',')[0];
		customerItms["trustName"] = $('.avgCompanyName').html().split(',')[1];
		customerItms["deptName"] = $('.avgCompanyName').html().split(',')[2].replace(/&amp;/g, '&');;
		customerItms["comapnyAddressLine1"] = $('.avgCompanyDetails').html().split(',')[0].trim()+","+$('.avgCompanyDetails').html().split(',')[1].trim()+" - "+$('.avgCompanyDetails').html().split(',')[3].trim()+","+$('.avgCompanyDetails').html().split(',')[2].trim();
//		customerItms["companyCity"] = $('.avgCompanyDetails').html().split(',')[1].trim();
//		customerItms["companyState"] = $('.avgCompanyDetails').html().split(',')[2].trim();
//		customerItms["companyPincode"] = $('.avgCompanyDetails').html().split(',')[3].trim();
		customerItms["companyEmail"] = $('.avgCompanyDetails').attr('attr-email');
		customerItms["companyMobileNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[0];
		customerItms["companyPhoneNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[1];
		customerItms["transcationDiscount"] = (bookPrice * bookQty) - ((bookQty * bookPrice) - (bookQty * bookPrice * bookDis) / 100);
		
		var deliveryCharge = Number($('.bookDelivery_Charge').val());
		var taxAmount = Number($('.bookDelivery_TaxAmt').val());
		var totalBookAmount = Number($('.bookTotal_Amount').val());
		var grossValue = Number($('.bookPrice_SubTotal').val());
		var discountAmt = Number($('.bookPrice_Discount').val());
		
		/*transaction details*/
		customerItms["invoiceNumber"] = $('#customer_Name').attr("attr-invoicenumber");
		customerItms["transactionDateStr"] = $('#booksSell_Date').val();
		customerItms["customerName"] = $('#customer_Name').val();
		customerItms["customerAddress"] = $('#customer_Address').val();
		customerItms["customerCity"] = $('#customer_City').val();
		customerItms["customerState"] = $('#customer_State').val();
		customerItms["customerCountry"] = $('#customer_Country').val();
		customerItms["customerZipCode"] = $('#customer_PinCode').val();
		customerItms["customerEMail"] = $('#customer_Email').val();
		customerItms["customerPhone"] = $('#customer_Phone').val();
		
		customerItms["transactionPaymentMode"] = $('#paymentMode option:selected').val();
		customerItms["transactionGrossValue"] = grossValue.toFixed(2);
		customerItms["transactionNetAmount"] = totalBookAmount.toFixed(2);
//		customerItms["transactionTax"] = taxAmount.toFixed(2);
		customerItms["transactionDeliveryCharges"] = deliveryCharge.toFixed(2);
		customerItms["transactionTotalDiscount"] = discountAmt.toFixed(2);
		if($('#paymentMode option:selected').attr('attr-metaid') == "2"){
//			customerItms["transactionReferenceNumber"] = $('.cardLast_4Digits').val();
			customerItms["transactionReferenceNumber"] = "";
		}else if($('#paymentMode option:selected').attr('attr-metaid') == "3"){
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
			customerItms["transactionReferenceNumber"] = $('.chequeDD_Number').val()+"/"+ $('.cheque_bankName').val()+"/"+today;
		}else if($('#paymentMode option:selected').attr('attr-metaid') == "4"){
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
			customerItms["transactionReferenceNumber"] = $('.NEFT_RefNumber').val()+"/"+ $('.NEFT_bankName').val()+"/"+today;
		}
		customerList.push(customerItms);
	});
	
	var saveBookSellDetailsList = { "saveSalesTransactionHeaderData" : customerList ,"reportType": reportType};
	viewSalesReport(saveBookSellDetailsList);
}).on('click','.viewCustomerSalesDetails',function(){
	invoiceModifyStatus = $(this).html();
	var transactionID = $(this).closest('tr').find('.invoice_num').attr('attr-transid');
	var salesInvoiceStatus = $(this).closest('tr').find('.invoice_status').attr('attr-status');
	if(transactionID != ""){
		//console.log("transactionID---"+transactionID);
	
		getCustomerSalesDetails(transactionID,salesInvoiceStatus);
		

	}
}).on('keypress','#customer_Phone,.bookShippTo_Phone,.publisher_Phone',function(event){ 
    if($(this).val().length >= 10){
    	return false;
    }
}).on('keypress','.cardLast_4Digits',function(event){ 
    if($(this).val().length >= 4){
    	return false;
    }
}).on('keypress change','#customer_Phone',function(event){ 
	var customerPhone = $('#customer_Phone').val();
	if(customerPhone.length >= 10){
		console.log('this.length > '+customerPhone.length);
		var cusPhoneNo = $('#customer_Phone').val();
		$('#customer_Name').val('');
		$('#customer_Address').val('');
		$('#customer_Email').val('');
		$('#customer_City').val('');
		$('#customer_State').val('');
		$('#customer_Country').val('');
		$('#customer_PinCode').val('');
		if(cusPhoneNo != ""){
			getCustomerDetails(cusPhoneNo);
		}
	}
})/*.on('keypress','.product_disc input',function(event){ 
	console.log("Disc > "+$(this).val());
	
})*/.on('change keyup blur','.product_qty input',function(event){ 
	/*$(this).closest('tr').find('.product_disc input').val('');
	$(this).closest('tr').find('.product_discPrice input').val('');*/
	$(this).closest('tr').find('.product_code input').attr('attr-change','true');
//	$('.bookPrice_Discount').val('');
	var target = $(this);
	var orderQty = Number(target.val());
	var avilableQty = Number($(this).closest('tr').find('.product_actqty input').attr('attr-orgqty'));
	var order;
	if(orderQty > 0){
		subTotal = 0;
		originalAmtTotal = 0;
		var bookPrice_Discount = 0;
		$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
			var targetAmount = $(this).find('.product_value input').val();
			originalAmtTotal += Number($(this).find('.product_price input').val() * $(this).find('.product_qty input').val());
			subTotal += Number(targetAmount);
		});
	    if(avilableQty < orderQty){
	    	showAlertBox("Information","Available Quantity : "+avilableQty);
	    	target.val('');
	    	return false;
	    }
	    var bookPrice = Number(target.closest('tr').find('.product_price input').val());
		var bookQty = Number(target.val());
		var discountPercentage = Number(target.closest('tr').find('.product_disc input').val());
		var discountPercAmt = Number(target.closest('tr').find('.product_discPrice input').val());
//		var totalAmt = bookQty * bookPrice;
		var totalAmt = Number(bookQty * bookPrice);
		/*if(discountPercentage > 0){
			totalAmt = (totalAmt) - ((totalAmt) - (totalAmt * discountPercentage) / 100);
			console.log('discountPercentage > '+discountPercentage);
		}*/
		if(discountPercAmt > 0){
//			totalAmt = (totalAmt - discountPercAmt);
			discountPercAmt = (totalAmt) - ((totalAmt) - (totalAmt * discountPercentage) / 100);
			totalAmt =  (totalAmt) - (totalAmt * discountPercentage) / 100;
		}
		target.closest('tr').find('.product_discPrice input').val(discountPercAmt.toFixed(2));
		target.closest('tr').find('.product_value input').val(totalAmt.toFixed(2));
		$('.bookPrice_SubTotal').val(originalAmtTotal.toFixed(2));
		
		$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
			bookPrice_Discount += Number($(this).find('.product_discPrice input').val());
		});
		if(bookPrice_Discount > 0){
			$('.bookPrice_Discount').val(bookPrice_Discount.toFixed(2));
		}
		
		var disCountAmt = Number($('.bookPrice_Discount').val());
		var deliveryCharge = Number( $('.bookDelivery_Charge').val() );
		if(deliveryCharge != "" || deliveryCharge != undefined){
			originalAmtTotal = (originalAmtTotal + deliveryCharge) - disCountAmt;
		}
//		$('.bookPrice_Discount').val(Number(originalAmtTotal-subTotal).toFixed(2));
		$('.bookTotal_Amount').val(originalAmtTotal.toFixed());
	}
}).on('change keyup blur','.product_discPrice input',function(event){ 
	var bookPrice = $(this).closest('tr').find('.product_price input').val();
	var bookQty = $(this).closest('tr').find('.product_qty input').val();
	var discountPrice = $(this).val();
	var toalPrice = (bookQty * bookPrice);
	if($(this).closest('tr').find('.product_qty input').val() == "" || $(this).closest('tr').find('.product_qty input').val() == undefined){
		/*showAlertBox("Validation","Please Enter Quantity");
		$(this).closest('tr').find('.product_discPrice input').val('');*/
		if($(this).closest('tr').find('.product_code input').attr('attr-productid') != "" || $(this).closest('tr').find('.product_code input').attr('attr-productid') == undefined){
			showAlertBox("Validation","Please Enter Quantity");
			$(this).closest('tr').find('.product_disc input').val('');
			$(this).closest('tr').find('.product_discPrice input').val('');
			$(this).closest('tr').find('.product_value input').val('');
		}
	}else{
		if(Number(discountPrice) > Number(toalPrice)){
			$(this).closest('tr').find('.product_discPrice input').val('');
			showAlertBox("Information","Discount Amount is higher than the Total Amount");
		}else{
			var totalAmt = ((bookQty * bookPrice) - discountPrice);
			var discPerc = (discountPrice / (bookQty * bookPrice)) * 100;
			var grossTotal = 0;
			var netAmount = 0;
			if(isNaN(discPerc)){
				$(this).closest('tr').find('.product_disc input').val(0);
			}else{
				$(this).closest('tr').find('.product_disc input').val(discPerc.toFixed(2));
			}
			$(this).closest('tr').find('.product_value input').val(totalAmt.toFixed(2));
		}
	}
	$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
		var targetAmount = $(this).find('.product_value input').val();
		grossTotal += Number($(this).find('.product_price input').val() * $(this).find('.product_qty input').val());
		netAmount += Number(targetAmount);
	});
	
	$('.bookPrice_SubTotal').val(grossTotal.toFixed(2));
	$('.bookPrice_Discount').val(Number(grossTotal - netAmount).toFixed(2));
	var deliveryCharge = Number( $('.bookDelivery_Charge').val());
	if(deliveryCharge != 0 || deliveryCharge != ""){
		netAmount = Number(netAmount + deliveryCharge);
	}
	$('.bookTotal_Amount').val(netAmount.toFixed());
})/*.on('focusout','.product_disc input',function(e){
	$(this).closest('tr').find('.product_value input').focus();
})*/.on('change','#sales_productsearch thead th input[type="checkbox"]',function(){
	var state = $(this).prop('checked');
	var inputBoxCheck = $('#sales_productsearch').find('tbody').find('tr:visible').find('.tableCheckmarker input[type="checkbox"]');
	if(state == true){
		inputBoxCheck.prop('checked',true);
//		inputBoxCheck.prop('checked',true).closest('.tableCheckmarker').closest('tr').find('.search_salesOrdQty input').focus();
//		$('#sales_productsearch').find('tbody').find('tr:visible').find('.tableCheckmarker input').attr('thischeck','true');
	}else if(state == false){
		inputBoxCheck.prop('checked',false);
//		$('#sales_productsearch').find('tbody').find('tr:visible').find('.tableCheckmarker input').attr('thischeck','false');
	}
}).on('change','#st_deliveryMode',function(){
	var deliveryMode = $(this).find('option:selected').attr('attr-metaid');
	//JOHN : Change New Requirement
	if(deliveryMode != "0"){
		$('.salesPayment_addressContainer,.shippingAddress_confirmation').css({'display':'block'});
	}else{
		$('.salesPayment_addressContainer,.shippingAddress_confirmation').css({'display':'none'});
	}
}).on('change keyup blur','.cardExpiry_Date',function(){
	var expiryDate = $(this).val();
	if($(this).val().length == 2){
		if($(this).val() > 31){
			showAlertBox("Information","Enter Valid Date");
		}else{
			$(this).val($(this).val() + "/");
		}
	}
}).on('click','#shippingAddressAbove',function(){
	if($(this).prop("checked") == true){
		$('.bookShippTo_Name').val($('#customer_Name').val());
		$('.bookShippTo_Phone').val($('#customer_Phone').val());
		$('.bookShippTo_Address').val($('#customer_Address').val());
		$('.bookShippTo_City').val($('#customer_City').val());
		$('.bookShippTo_State').val($('#customer_State').val());
		$('.bookShippTo_Country').val($('#customer_Country').val());
		$('.bookShippTo_PinCode').val($('#customer_PinCode').val());
    }else if($(this).prop("checked") == false){
    	$('.bookShippTo_Name').val('');
		$('.bookShippTo_Phone').val('');
		$('.bookShippTo_Address').val('');
		$('.bookShippTo_City').val('');
		$('.bookShippTo_State').val('');
		$('.bookShippTo_Country').val('');
		$('.bookShippTo_PinCode').val('');
    }
}).on('focusout','.product_code input',function(){
	var target = $(this).closest('tr');
	var searchItemCode = $(this).val();
	var attrProductid = $(this).attr('attr-productid');
	var itemCodeRepeatLength = 0;
	var returnValue = "false";
	if($(this).val() == "" ||  $(this).val() == null || $(this).attr('attr-change') == "true"){
		return false;
	}else{
		if($(this).val() != '' || $(this).val() != null){
			$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
				var targetItemCode = $(this).find('.product_code input').val();
				if(searchItemCode == targetItemCode){
					itemCodeRepeatLength = itemCodeRepeatLength+1;
				}
				if(itemCodeRepeatLength >= 2){
					if(storeItemDetails.length > 0){ 
						for(var i=0;i<storeItemDetails.length;i++){
							if(storeItemDetails[i].itemCode == searchItemCode){
								target.find('.product_code input').attr('attr-productid','');
//								target.find('.product_code input').val('');
								target.find('.product_desc input').val('');
								target.find('.product_price input').val('');
								target.find('.product_actqty input').val('');
								target.find('.product_actqty input').attr('attr-orgqty','');
								target.find('.product_qty input').attr('attr-minord','');
								target.find('.product_qty input').attr('attr-maxord','');
								target.find('.product_qty input').val('');
								target.find('.product_disc input').val('');
								target.find('.product_discPrice input').val('');
								target.find('.product_value input').val('');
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
								target.find('.product_code input').attr('attr-productid',storeItemDetails[i].itemID);
								target.find('.product_code input').attr('attr-maxdisc',storeItemDetails[i].maximumDiscount);
								target.find('.product_desc input').val(storeItemDetails[i].itemDescription);
								target.find('.product_price input').val((storeItemDetails[i].itemSellPrice).toFixed(2));
								target.find('.product_actqty input').val(storeItemDetails[i].itemAvailableQuantity);
								target.find('.product_actqty input').attr('attr-orgqty',storeItemDetails[i].itemAvailableQuantity);
								target.find('.product_qty input').attr('attr-minord',storeItemDetails[i].minOrderQty);
								target.find('.product_qty input').attr('attr-maxord',storeItemDetails[i].maxOrderQty);
								target.find('.product_qty input').val('');
								target.find('.product_disc input').val('');
								target.find('.product_discPrice input').val('');
								target.find('.product_value input').val('');
								elseCount++;
								$.each($('#sales_productsearch tbody').find('tr'), function(a,num) {
									var target = $(this);
									if(target.find('.search_salesCode').attr('attr-productid') == storeItemDetails[i].itemID){
										if (target.checked) {
											target.find('.tableCheckmarker input').removeAttr("disabled");
										} else {
											target.find('.tableCheckmarker input').prop("disabled", true);
									    }
									}
								});
							}
						}
						if(elseCount == 0){
							target.find('.product_code input').attr('attr-productid','');
//							target.find('.product_code input').val('');
							target.find('.product_desc input').val('');
							target.find('.product_price input').val('');
							target.find('.product_actqty input').val('');
							target.find('.product_actqty input').attr('attr-orgqty','');
							target.find('.product_qty input').attr('attr-minord','');
							target.find('.product_qty input').attr('attr-maxord','');
							target.find('.product_qty input').val('');
							target.find('.product_disc input').val('');
							target.find('.product_discPrice input').val('');
							target.find('.product_value input').val('');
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
	
}).on('change keyup blur','.product_disc input',function(event){ 
	var maxdiscount = $(this).closest('tr').find('.product_code input').attr('attr-maxdisc');
	var disPerc = Number($(this).val());
	if(maxdiscount > 0 ){
		if(maxdiscount < disPerc){
			showAlertBox("Information","Please Enter the Discount Less than : "+maxdiscount);
			$(this).val('0.00');
			return false;
		}
	}
	if($(this).val().charAt(1) == '.'){
		$(this).val($(this).val());
	}else if($(this).val().length == 2){
		$(this).val($(this).val() + ".");
	}
}).on('change keyup blur','.search_salesOrdQty input',function(event){ 
	var avilableQty = Number($(this).attr('attr-avlqty'));
	var orderQty = Number($(this).val());
    if(avilableQty < orderQty){
    	showAlertBox("Information","Available Quantity : "+avilableQty);
    	$(this).val('');
    	return false;
    }else{
    	 $(this).closest('tr').find('.search_salesCode').attr('attr-change','true');
    }
}).on('change','.product_code input',function(){
	$(this).attr('attr-change','false');
});

/*Enter click - Next Field High Lighter*/
$(document).on('keydown','#salesBillingTable tbody td input',function(e){
	var target = e.target;
	var tdtarget = $(target).closest('td');
	var trTarget = $(this).closest('tr');
	var tdIndex = $(this).closest('td').index();
	
	//if(e.which == "13"){
		//console.log|('Enter clicked');
	//}
	if(e.which == "13"){
//		if($(tdtarget).next().is('td')){
//			$(tdtarget).next().find('input').focus();
//		}else{
//			$(trTarget).next().find('td').first().find('input').focus();
//		}
		if(tdIndex < 3){
			$(trTarget).find('.product_qty').find('input').focus();
		}else if($(tdtarget).hasClass('product_discPrice')){
			$(trTarget).next('tr').find('.product_code').find('input').focus();
			if(e.keyCode == 8 && $(trTarget).next('tr').find('.product_code').find('input').length != 0){
				$(trTarget).next('tr').find('.product_code').find('input').attr('attr-change','true');	
			}
		}else if($(tdtarget).hasClass('product_code')){
			$(trTarget).next('tr').find('.product_qty').find('input').focus();
		}else{
			$(tdtarget).next('td').find('input').focus();
		}
	}	
		
}).on('keydown','.customerDetValue input',function(e){
	var targetTd = $(this).closest('.customerDetSubRow');
	var targetTr = $(this).closest('.customerDetailSubDiv');
	
	if(e.which == "13"){
		/*if($(targetTd).next().is('.customerDetSubRow')){
			$(targetTd).next().find('input').focus();
		}else{
			$(targetTr).next('.customerDetailSubDiv').find('.customerDetSubRow').first().find('input').focus();
		}*/
		if($(this).closest('.customerDetSubRow > div').hasClass('splitThrice')){
			if($(this).closest('.splitDouble,.splitThrice').next().is('.splitDouble,.splitThrice')){
				$(this).closest('.splitDouble,.splitThrice').next('.splitDouble,.splitThrice').find('input').focus();
			}else{
				targetTr.next('.customerDetailSubDiv').find('.customerDetSubRow:first-child').find('input').focus();
			}
		}else{
			
			if($(targetTd).next().hasClass('custDetSplitRowWrapper')){
				$(targetTd).next().find('.splitDouble,.splitThrice').first().find('input').focus();
			}else if($(targetTd).next().is('.customerDetSubRow')){
				$(targetTd).next().find('input').focus();
			}else{
				$(targetTr).next('.customerDetailSubDiv').find('.customerDetSubRow').first().find('input').focus();
			}
		} 
	}
})/*.on('change','.salesPaymentSection .salesPay_value select',function(){
	var targetTd = $(this).closest('.salesPaymentRow');
	var targetTr = $(this).closest('.salesPaymentSection');
	
	if($(targetTd).next().is('.salesPaymentRow')){
		targetTd.next().find('.salesPay_value').find('select,input').focus();
	}else{
		targetTr.nextAll('.salesPaymentSection:visible').first().find('.cardPaymentMode:visible').find('.salesPaymentRow').first().find('input , select').focus();
	}
})*/.on('keydown','#AvgSalesPage',function(e){
	if(e.ctrlKey && e.which == 65 ){
		if(invoiceModifyStatus == "Modify" || invoiceModifyStatus == "New"){
			e.preventDefault();
			var rowToAppend = '<tr>'+
					'<td class="product_SNo"><input type="number" class="textValueControl" value='+($('#salesBillingTable').find('tbody').find('tr').length + 1)+'  disabled></td>'+
					'<td class="product_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>'+
					'<td class="product_desc"><input type="text" class="textValueControl" readonly=""></td>'+
					'<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>'+
					'<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>'+
					'<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>'+
					'<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>'+
					'<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>'+
					'<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>'+
				'</tr>';
			
			$('#salesBillingTable').find('tbody').append(rowToAppend).promise().done(function(){
				$('#salesBillingTable').find('tbody').find('tr').last().find('td').first().find('input').focus();
			});
		}
	}
}).on('keydown','#salesBillingTable tbody td',function(e){
	var target = e.target;
	if(e.ctrlKey && e.which == 68 ){
		if(invoiceModifyStatus == "Modify" || invoiceModifyStatus == "New"){
			e.preventDefault();
			var discAmt  = Number($(target).closest('tr').find('.product_discPrice input').val());
			var totalAmt = Number($(target).closest('tr').find('.product_value input').val());
			var grossTot = totalAmt + discAmt;
			var subTot = Number($('.bookPrice_SubTotal').val()) - grossTot ;
			var disCountTot= Number($('.bookPrice_Discount').val()) - discAmt ;
			/*console.log('subTot > '+subTot);
			console.log('disCountTot > '+disCountTot);
			$('.bookPrice_SubTotal').val(subTot);
			$('.bookPrice_Discount').val(disCountTot);
			if($('.bookDelivery_Charge').val() == ""){
				$('.bookTotal_Amount').val(subTot - disCountTot);
			}else{
				$('.bookTotal_Amount').val(Number((subTot - disCountTot) + $('.bookDelivery_Charge').val()));
			}*/
			$(target).closest('tr').prev('tr').find('.product_qty input').focus();
			$(target).closest('tr').remove();
			var productID = $(target).closest('tr').find('.product_code input').attr('attr-productid');
			if(productID != "" || productID != undefined){
				$.each($('#salesBillingTable tbody').find('tr'), function(a,num) {
					var target = $(this);
					target.find('.product_SNo input').val(a + 1);
					if(target.find('.search_salesCode').attr('attr-productid') == productID ){
						if (target.checked) {
							target.find('.tableCheckmarker input').removeAttr("disabled");
						} else {
							target.find('.tableCheckmarker input').prop("disabled", false);
					    }
					}
				});
			}
			$('.bookPrice_SubTotal').val(subTot);
			$('.bookPrice_Discount').val(disCountTot);
			if($('.bookDelivery_Charge').val() == ""){
				$('.bookTotal_Amount').val(subTot - disCountTot);
			}else{
				$('.bookTotal_Amount').val((subTot - disCountTot) + Number($('.bookDelivery_Charge').val()));
			}
		}
	}
}).on('click','.closereorderPopup,.reorderlevelpopup_ok',function(){
	$(this).closest('.reorderlevel_container').fadeOut();
}).on('keydown','.reorderlevel_container',function(e){
	if(e.which == 27){
		$(this).fadeOut();
	}
}).on('keydown','#AvgSalesPage',function(e){
	if(e.ctrlKey && e.which == 83){
		if(invoiceModifyStatus == "New" || invoiceModifyStatus == "Modify"){
			e.preventDefault();
			$('.product_search').trigger('click');
		}
	}
}).on('click','.buttonPageChanger',function(){
	invoiceModifyStatus = $(this).html();
}).on('click','#printSalesInvoiceDetails',function(){
	var customerList = [];
	var transactionList = [];
	var customerItms = {};
	/*company details*/
	$.each($('#salesBillingTable tbody').find('tr'), function(i,num) {
		var target = $(this);
		customerItms = {};
		var bookPrice = target.find('.product_price input').val();
		var bookQty = target.find('.product_qty input').val();
		var bookDis = target.find('.product_disc input').val();
		customerItms["itemDescription"] = target.find('.product_desc input').val();
		customerItms["transactionRate"] = target.find('.product_price input').val();
		customerItms["transactionQuantity"] = target.find('.product_qty input').val();
		customerItms["transcationValue"] = target.find('.product_value input').val();
		customerItms["companyName"] = $('.avgCompanyName').html().split(',')[0];
		customerItms["trustName"] = $('.avgCompanyName').html().split(',')[1];
		customerItms["deptName"] = $('.avgCompanyName').html().split(',')[2].replace(/&amp;/g, '&');;
		customerItms["comapnyAddressLine1"] = $('.avgCompanyDetails').html().split(',')[0].trim()+","+$('.avgCompanyDetails').html().split(',')[1].trim()+" - "+$('.avgCompanyDetails').html().split(',')[3].trim()+","+$('.avgCompanyDetails').html().split(',')[2].trim();
//		customerItms["companyCity"] = $('.avgCompanyDetails').html().split(',')[1].trim();
//		customerItms["companyState"] = $('.avgCompanyDetails').html().split(',')[2].trim();
//		customerItms["companyPincode"] = $('.avgCompanyDetails').html().split(',')[3].trim();
		customerItms["companyEmail"] = $('.avgCompanyDetails').attr('attr-email');
		customerItms["companyMobileNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[0];
		customerItms["companyPhoneNumber"] = $('.avgCompanyDetails').attr("attr-phoneNumber").split(',')[1];
		customerItms["transcationDiscount"] = (bookPrice * bookQty) - ((bookQty * bookPrice) - (bookQty * bookPrice * bookDis) / 100);
		
		var deliveryCharge = Number($('.bookDelivery_Charge').val());
		var taxAmount = Number($('.bookDelivery_TaxAmt').val());
		var totalBookAmount = Number($('.bookTotal_Amount').val());
		var grossValue = Number($('.bookPrice_SubTotal').val());
		var discountAmt = Number($('.bookPrice_Discount').val());
		
		/*transaction details*/
		customerItms["invoiceNumber"] = $('#customer_Name').attr("attr-invoicenumber");
		customerItms["transactionDateStr"] = $('#booksSell_Date').val();
		customerItms["customerName"] = $('#customer_Name').val();
		customerItms["customerAddress"] = $('#customer_Address').val();
		customerItms["customerCity"] = $('#customer_City').val();
		customerItms["customerState"] = $('#customer_State').val();
		customerItms["customerCountry"] = $('#customer_Country').val();
		customerItms["customerZipCode"] = $('#customer_PinCode').val();
		customerItms["customerEMail"] = $('#customer_Email').val();
		customerItms["customerPhone"] = $('#customer_Phone').val();
		
		customerItms["transactionPaymentMode"] = $('#paymentMode option:selected').val();
		customerItms["transactionGrossValue"] = grossValue.toFixed(2);
		customerItms["transactionNetAmount"] = totalBookAmount.toFixed(2);
//		customerItms["transactionTax"] = taxAmount.toFixed(2);
		customerItms["transactionDeliveryCharges"] = deliveryCharge.toFixed(2);
		customerItms["transactionTotalDiscount"] = discountAmt.toFixed(2);
		if($('#paymentMode option:selected').attr('attr-metaid') == "2"){
//			customerItms["transactionReferenceNumber"] = $('.cardLast_4Digits').val();
			customerItms["transactionReferenceNumber"] = "";
		}else if($('#paymentMode option:selected').attr('attr-metaid') == "3"){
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
			customerItms["transactionReferenceNumber"] = $('.chequeDD_Number').val()+"/"+ $('.cheque_bankName').val()+"/"+today;
		}else if($('#paymentMode option:selected').attr('attr-metaid') == "4"){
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
			customerItms["transactionReferenceNumber"] = $('.NEFT_RefNumber').val()+"/"+ $('.NEFT_bankName').val()+"/"+today;
		}
		customerList.push(customerItms);
	});
	
	confirmBillingType = "pdf";
	var saveBookSellDetailsList = { "saveSalesTransactionHeaderData" : customerList ,"reportType": "pdf"};
	viewSalesReport(saveBookSellDetailsList);
});

function saveBookSellDetails(saveBookSellDetailsList){
	$.ajax({
	type: "POST",
	url: contextPath +'/app/salesTransaction/saveSalesTrasantionDetails.do?',
	data:JSON.stringify(saveBookSellDetailsList),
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
		$('#customer_Name').attr('attr-invoiceNumber',res.url);
//		$('#printBookSellDetails').trigger('click');
		if(billingStatus == "Billed"){
			$('.textValueControl').attr('disabled',true);
			$('.select_Field').attr('disabled',true);
//			$('#saveBookSellDetails').attr('disabled',true);
//			$('#saveBookSellDetails').css({"cursor":"not-allowed"});
			$('.product_search').css({'display':"none"});
			$('#saveBookSellDetails').css({'display':"none"});
			$('#saveAndPrintSellDetails').css({'display':"none"});
			$('#saveAndEmailSellDetails').css({'display':"none"});
			$('#saveAndCloseSellDetails').css({'display':"none"});
			$('#sendEmail_sellingDetails').css({'display':'inline-block'});
			$('#printBookSellDetails').css({'display':'inline-block'});
		}
		var reorderLevelDetails = res.reorderLevelDetails;
		/*if(reorderLevelDetails.length > 0){
			$('.reorderlevel_container').css({'display':'block'});
			var loadreorderDetails = '';
			for(var i=0;i<reorderLevelDetails.length;i++){
				loadreorderDetails += '<tr><td class="reorder_salesCode">'+reorderLevelDetails[i].itemCode+'</td>'
				loadreorderDetails += '	<td class="reorder_salesDesc">'+reorderLevelDetails[i].itemDescription+'</td>'
				loadreorderDetails += '	<td class="reorder_salesreorderlevel">'+reorderLevelDetails[i].itemReorderLevel+'</td>'
				loadreorderDetails += '	<td class="search_salesavailablequantity">'+reorderLevelDetails[i].itemAvailableQuantity+'</td></tr>'
			}
			$('#reorderProductDetails tbody').html(loadreorderDetails);
		}*/
		if(confirmBillingType == "pdf"){
			$('#printBookSellDetails').trigger('click');
		}else if(confirmBillingType == "email"){
			$('#sendEmail_sellingDetails').trigger('click');
		}else if(confirmBillingType == "close"){
			$('.cancel_btn').trigger('click');
		}else if(confirmBillingType == "save"){
			showAlertBox("Success","Sales Details Successfully Saved");
		}
//		setTimeout(function(){
//			$('.cancel_btn').trigger('click');
//		},500);
//		$('#printBookSellDetails').trigger('click');
//		setTimeout(function(){
//			$('.cancel_btn').trigger('click');
//			showAlertBox("Success","Sales Details Successfully Saved");
//		},700);
	} else {
		showAlertBox("Failure","Sales Data not saved : ",res.responseMsg);
	}
	} ,error : function(xhr, textStatus, errorThrown){
		showAlertBox("Exception",errorThrown);
	}
	});
};

function viewSalesReport(saveBookSellDetailsList){
	$.ajax({
		type: "POST",
		url: contextPath +'/app/salesTransaction/viewSalesReport.do?',
		data:JSON.stringify(saveBookSellDetailsList),
		contentType: 'application/json; charset=utf-8',
		dataType: 'json',
//		beforeSend: function() {
//			$('.Busyloader_container').fadeIn().css({"display":"flex"}); 
//		},
//		complete: function() {
//			$('.Busyloader_container').css({"display":"none"});
//		},
		success : function(res) {			
			if(res.valid){
//				$('.alertClose').trigger('click');
				if(confirmBillingType == "pdf"){
					if(res.url != ""){
						var temp = res.url;
						openPrintDialog ( temp );
						showAlertBox("Success","Sales Details Pdf Generated Successfully");
					}
				}else if(confirmBillingType == "email"){
					showAlertBox("Success","Sales Details Send Email Successfully");
				}
//				showAlertBox("Success","Pdf Generated successfully");
			}else {
				showAlertBox("Failure",res.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
//}else{
////	showAlertBox("Information","No Records Found");
//}
}

function getSalesDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/salesTransaction/getSalesDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
				var salesDetails = res.salesDetails;
				if(salesDetails.length > 0){
					var loadSalesDetails = '';
					for(var i=0;i<salesDetails.length;i++){
						loadSalesDetails += '<tr><td class="invoice_num" attr-transid='+salesDetails[i].transactionId+'>'+salesDetails[i].invoiceNumber+'</td>'
						loadSalesDetails += '<td class="invoice_date">'+salesDetails[i].transactionDateStr+'</td>'
						loadSalesDetails += '<td class="invoice_custname">'+salesDetails[i].customerName+'</td>'
						loadSalesDetails += '<td class="invoice_value">'+(salesDetails[i].transactionNetAmount).toFixed(2)+'</td>'
						loadSalesDetails += '<td class="invoice_status" attr-status='+salesDetails[i].salesInvoiceBillingStatus+'>'+salesDetails[i].salesInvoiceBillingStatus+'</td>'
						loadSalesDetails += '<td class="invoice_viewsub linker titleRemove"><a class="viewCustomerSalesDetails" data-page="avgsalespage">View</a></td>'
						if(salesDetails[i].salesInvoiceBillingStatus == "Draft"){
							loadSalesDetails += '<td class="invoice_viewsub linker titleRemove"><a class="viewCustomerSalesDetails" data-page="avgsalespage">Modify</a></td></tr>'
						}else{
							loadSalesDetails += '<td class="invoice_viewsub titleRemove"><a class="cursorNotAllowed">Modify</a></td></tr>'
						}
					}
					$('#salesBillingViewTable tbody').html(loadSalesDetails);
					$('.total_Records').html(salesDetails.length);
					$('.cursorNotAllowed').css({"cursor": "not-allowed"});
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

function getCustomerSalesDetails(transactionId,salesInvoiceStatus){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/salesTransaction/getCustomerSalesDetails.do?',
		data : {"uniqueId" : transactionId,"idType" : "transactionId"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				var salesHeaderDetails = res.salesHeaderDetails;
				var salesTransactionDetails = res.salesTransactionDetails;
				setTimeout(function(){
					if(salesHeaderDetails.length > 0){
						for(var i=0;i<salesHeaderDetails.length;i++){
							$('#customer_Name').val(salesHeaderDetails[0].customerName);
							$('#customer_Name').attr('attr-invoiceNumber',salesHeaderDetails[0].invoiceNumber);
							$('#customer_Phone').val(salesHeaderDetails[0].customerPhone);
							$('#booksSell_Date').val(salesHeaderDetails[0].transactionDateStr);
							$('#customer_Address').val(salesHeaderDetails[0].customerAddress);
							$('#customer_Email').val(salesHeaderDetails[0].customerEMail);
							$('#customer_City').val(salesHeaderDetails[0].customerCity);
							$('#customer_State').val(salesHeaderDetails[0].customerState);
							$('#customer_Country').val(salesHeaderDetails[0].customerCountry);
							$('#customer_PinCode').val(salesHeaderDetails[0].customerZipCode);
							$('#booksSell_orderNo').val(salesHeaderDetails[0].orderNumber);
							$('#booksSell_invoiceNo').val(salesHeaderDetails[0].invoiceNumber);
							$('#paymentMode option[attr-metaid='+salesHeaderDetails[0].transactionPaymentMode+']').attr('selected',true);
							if(salesHeaderDetails[0].transactionPaymentMode != 1){
								$('#payment_receivedMode').slideDown(); 
								$('.receipt_number').val(salesHeaderDetails[0].receiptNumber);
								$('.receipt_Date').val(salesHeaderDetails[0].receiptDateStr);
							}
							if(salesHeaderDetails[0].transactionPaymentMode == 2){
								$('.paymentOptionWrapper > div').css({'display':'none'});
								$('#cardPaymentMode').slideDown();
								$('.cardHolder_Name').val(salesHeaderDetails[0].transactionCardHolderName);
								$('#st_cardType option[attr-metaid='+salesHeaderDetails[0].transactionCardType+']').attr('selected',true);
								$('.cardLast_4Digits').val(salesHeaderDetails[0].transactionCardLastdigits);
								$('.cardExpiry_Date').val(salesHeaderDetails[0].transactionCardExpiry);
							}else if(salesHeaderDetails[0].transactionPaymentMode == 3){
								$('.paymentOptionWrapper > div').css({'display':'none'});
//								$('#NEFTPaymentMode').css({'display':'none'});
//								$('#chequeDDPaymentMode').css({'display':'block'});
								$('#chequeDDPaymentMode').slideDown();
								$('.cheque_bankName').val(salesHeaderDetails[0].transactionBank);
								$('.chequeDD_Number').val(salesHeaderDetails[0].chequeDDNumber);
								$('.chequeProceed_Date').val(salesHeaderDetails[0].chequeDateStr);
							}else if(salesHeaderDetails[0].transactionPaymentMode == 4){
								$('.paymentOptionWrapper > div').css({'display':'none'});
//								$('#chequeDDPaymentMode').css({'display':'none'});
//								$('#NEFTPaymentMode').css({'display':'block'});
								$('#NEFTPaymentMode').slideDown();
								$('.NEFT_bankName').val(salesHeaderDetails[0].transactionBank);
								$('.NEFT_RefNumber').val(salesHeaderDetails[0].chequeDDNumber);
								$('.NEFTProceed_Date').val(salesHeaderDetails[0].chequeDateStr);
							}
							$('#st_deliveryMode option[attr-metaid='+salesHeaderDetails[0].transactionDeliveryMode+']').attr('selected',true);
							$('#st_deliveryMode').trigger('change');
							if(salesHeaderDetails[0].transactionDeliveryMode != 0){
								$('.salesPayment_addressContainer').css({'display':'block'});
								$('.bookShippTo_Name').val(salesHeaderDetails[0].shippToName);
								$('.bookShippTo_Phone').val(salesHeaderDetails[0].shippToPhone);
								$('.bookShippTo_Address').val(salesHeaderDetails[0].shippToAddress);
								$('.bookShippTo_City').val(salesHeaderDetails[0].shippToCity);
								$('.bookShippTo_State').val(salesHeaderDetails[0].shippToState);
								$('.bookShippTo_Country').val(salesHeaderDetails[0].shippToCountry);
								$('.bookShippTo_PinCode').val(salesHeaderDetails[0].shippToZipCode);
							}
							$('.bookPrice_SubTotal').val((salesHeaderDetails[0].transactionGrossValue).toFixed(2));
							$('.bookPrice_Discount').val((salesHeaderDetails[0].transactionTotalDiscount).toFixed(2));
							$('.bookDelivery_Charge').val((salesHeaderDetails[0].transactionDeliveryCharges).toFixed(2));
							$('.bookDelivery_TaxAmt').val((salesHeaderDetails[0].transactionTax).toFixed(2));
							$('.bookTotal_Amount').val((salesHeaderDetails[0].transactionNetAmount).toFixed());
						}
					}
					
					if(salesTransactionDetails.length > 0){
						$('#salesBillingTable tbody').html('');
						var loadTransactionDetails = '';
						for(var i=0;i<salesTransactionDetails.length;i++){
							loadTransactionDetails += '<tr><td class="product_SNo"><input type="number" class="textValueControl" value='+(i+1)+'></td><td class="product_code"><input type="text" class="textValueControl" attr-change="true" attr-maxdisc='+salesTransactionDetails[i].maxDiscount+' attr-productid='+salesTransactionDetails[i].itemID+' value='+salesTransactionDetails[i].itemCode+'></td>'
							loadTransactionDetails +=	'<td class="product_desc"><input type="text" class="textValueControl" value="'+salesTransactionDetails[i].itemDescription+'"></td>'
							loadTransactionDetails +=	'<td class="product_price"><input type="text" class="textValueControl allowOnly_Numbers" value='+(salesTransactionDetails[i].transactionRate).toFixed(2)+' readonly></td>'
							if(salesInvoiceStatus == "Draft"){
								loadTransactionDetails +=	'<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty='+salesTransactionDetails[i].availableQty+' value='+salesTransactionDetails[i].availableQty+' readonly></td>'	
							}else{
								loadTransactionDetails +=	'<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" readonly></td>'
							}
							loadTransactionDetails +=	'<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers" value='+salesTransactionDetails[i].transactionQuantity+'></td>'
							loadTransactionDetails +=	'<td class="product_disc"><input type="text" class="textValueControl allowOnly_Numbers" value='+(salesTransactionDetails[i].transactionDiscountPercentage).toFixed(2)+'></td>'
							loadTransactionDetails +=	'<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_Numbers" value='+(salesTransactionDetails[i].transactionDiscountAmount).toFixed(2)+'></td>'
							loadTransactionDetails += '<td class="product_value"><input type="text" class="textValueControl allowOnly_Numbers" value='+(salesTransactionDetails[i].transcationValue).toFixed(2)+' readonly></td></tr>';
							$.each($('#sales_productsearch tbody').find('tr'), function(a,num) {
								var target = $(this);
								if(target.find('.search_salesCode').attr('attr-productid') == salesTransactionDetails[i].itemID){
									if (target.checked) {
										target.find('.tableCheckmarker input').removeAttr("disabled");
									} else {
										target.find('.tableCheckmarker input').prop("disabled", true);
								    }
								}
							});
						}
						$('#salesBillingTable tbody').html(loadTransactionDetails).promise().done(function(){
							$('#salesBillingTable').find('tbody').find('tr:last-child').find('.product_discPrice').find('input').focus();
						});
					}
					if(salesInvoiceStatus == "Billed"){
						$('#saveBookSellDetails').css({'display':"none"});
						$('#saveAndPrintSellDetails').css({'display':"none"});
						$('#saveAndEmailSellDetails').css({'display':"none"});
						$('#saveAndCloseSellDetails').css({'display':"none"});
//						$('#saveBookSellDetails').attr('disabled',true);
//						$('#saveBookSellDetails').css({"cursor":"not-allowed"});
						$('#sendEmail_sellingDetails').css({'display':'inline-block'});
						$('#printBookSellDetails').css({'display':'inline-block'});
//						$('#printBookSellDetails').css({"cursor": "pointer"});
						$('.textValueControl').attr('disabled',true);
						$('.select_Field').attr('disabled',true);
						$('.product_search').css({'display':"none"});
						
						$('#saveBookSellDetails').css({'display':"none"});
						$('#avg_cancelbtn').css({'display':"none"});
					}else{
						$('.customerDetailSection').find('.textValueControl').attr('disabled',true);
						$('#sendEmail_sellingDetails').css({'display':"none"});
						$('#printBookSellDetails').css({'display':"none"});
					}
					if(invoiceModifyStatus == "View"){
						$('#saveBookSellDetails').css({'display':"none"});
						$('#saveAndPrintSellDetails').css({'display':"none"});
						$('#saveAndEmailSellDetails').css({'display':"none"});
						$('#saveAndCloseSellDetails').css({'display':"none"});
						$('#sendEmail_sellingDetails').css({'display':'none'});
						$('#printBookSellDetails').css({'display':'none'});
						$('#avg_cancelbtn').css({'display':'none'});
						$("#printSalesInvoiceDetails").css({'display':'block'});
					}
					
					$('#customer_Email').focus();
				},1000);
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};


function getCustomerDetails(phoneNo){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/salesTransaction/getCustomerSalesDetails.do?',
		data : {"uniqueId" : phoneNo,"idType" : "phoneNo"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				var salesHeaderDetails = res.salesHeaderDetails;
				if(salesHeaderDetails.length > 0){
					for(var i=0;i<salesHeaderDetails.length;i++){
						$('#customer_Name').val(salesHeaderDetails[0].customerName);
						$('#customer_Phone').val(salesHeaderDetails[0].customerPhone);
//						$('#booksSell_Date').val(salesHeaderDetails[0].lastTransactionDateStr);
						$('#customer_Address').val(salesHeaderDetails[0].customerAddress);
						$('#customer_Email').val(salesHeaderDetails[0].customerEMail);
						$('#customer_City').val(salesHeaderDetails[0].customerCity);
						$('#customer_State').val(salesHeaderDetails[0].customerState);
						$('#customer_Country').val(salesHeaderDetails[0].customerCountry);
						$('#customer_PinCode').val(salesHeaderDetails[0].customerZipCode);
					}
				}
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getStoreCompanyDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/salesTransaction/getStoreCompanyDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.Busyloader_container').fadeIn().css({"display":"flex"}); 
		},
		complete: function() {
			$('.Busyloader_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
//				var storeCompanyDetails = res.storeCompanyDetails;
//				if(storeCompanyDetails.length > 0){
//					var loadCompanyDetails = '';
////					$('.invoive_header').html(storeCompanyDetails[0].companyName+','+storeCompanyDetails[0].companyCity+','+storeCompanyDetails[0].companyState+','+storeCompanyDetails[0].companyZipCode+','+storeCompanyDetails[0].companyContactEmail+','+storeCompanyDetails[0].companyContactPhone);
//					for(var i=0;i<storeCompanyDetails.length;i++){
//						loadCompanyDetails += '<div class="avgCompanyName">'+storeCompanyDetails[0].companyName+',</div>'
//						loadCompanyDetails += '<div class="avgCompanyDetails" attr-email="'+storeCompanyDetails[0].companyContactEmail+'" attr-phoneNumber="'+storeCompanyDetails[0].companyContactPhone+'">'+storeCompanyDetails[0].companyAddressLine1+', '+storeCompanyDetails[0].companyCity+', '+storeCompanyDetails[0].companyState+', '+storeCompanyDetails[0].companyZipCode+', India.</div>'
//					}
//					$('.showStoreAddressDetails').html(loadCompanyDetails);
//				} else {
//					alert("No company details to show.");
//				}
				var customerProductsDescriptionList = res.customerProductsDescriptionList;
				storeItemDetails = res.customerProductsDescriptionList;
				var customerProductsDescriptionListLength = customerProductsDescriptionList.length;
				var sp = ''; var sc='';
				if(customerProductsDescriptionList.length > 0){
					for(var p=0;p<customerProductsDescriptionListLength;p++){
						sp += '<tr><td class="tableCheckmarker"><input type="checkbox"></td><td class="search_salesCode" attr-change="false" attr-avlqty='+customerProductsDescriptionList[p].itemAvailableQuantity+' attr-productid='+customerProductsDescriptionList[p].itemID+' attr-maxdisc='+customerProductsDescriptionList[p].maximumDiscount+'>'+customerProductsDescriptionList[p].itemCode+'</td>';
						sp += '<td class="search_salesOrdQty"><input type="number" class="textValueControl" attr-minord='+customerProductsDescriptionList[p].minOrderQty+' attr-maxord='+customerProductsDescriptionList[p].maxOrderQty+' attr-avlqty='+customerProductsDescriptionList[p].itemAvailableQuantity+'></td><td class="search_salesDesc">'+customerProductsDescriptionList[p].itemDescription+'</td><td class="search_salesPrice" style="display:none">'+(customerProductsDescriptionList[p].itemSellPrice).toFixed(2)+'</td>';
						sp += '<td class="search_salesPrice">'+customerProductsDescriptionList[p].itemSellPrice+'</td><td class="search_salesPublisher">'+customerProductsDescriptionList[p].itemPublishedBy+'</td></tr>';
					}
				}
				var salesTransactionMetadataList = res.salesTransactionMetadataList;
				var salesTransactionMetadataListLength = salesTransactionMetadataList.length;
				var pmHtml = '<option attr-metaid="0" value="">Select Payment Mode</option>';
				var dmHtml = '<option attr-metaid="0" value="">Select Delivery Mode</option>';
				var ctHtml = '<option attr-metaid="0" value="">Select Card Type</option>'
				if(salesTransactionMetadataListLength > 0){
					for(var m=0;m<salesTransactionMetadataListLength;m++){
						if(salesTransactionMetadataList[m].metadataType == "PaymentMode"){
							pmHtml += '<option attr-metaid='+salesTransactionMetadataList[m].metadataId+' value="'+salesTransactionMetadataList[m].metadataName+'">'+salesTransactionMetadataList[m].metadataName+'</option>';
						}
						if(salesTransactionMetadataList[m].metadataType == "DeliveryMode"){
							dmHtml += '<option attr-metaid='+salesTransactionMetadataList[m].metadataId+' value="'+salesTransactionMetadataList[m].metadataName+'">'+salesTransactionMetadataList[m].metadataName+'</option>';
						}
						if(salesTransactionMetadataList[m].metadataType == "CardType"){
							ctHtml += '<option attr-metaid='+salesTransactionMetadataList[m].metadataId+' value="'+salesTransactionMetadataList[m].metadataName+'">'+salesTransactionMetadataList[m].metadataName+'</option>';
						}
					}
				}
				$('#sales_productsearch tbody').html(sp);
				$('#paymentMode').html(pmHtml);
				$('#st_deliveryMode').html(dmHtml);
				$('#st_cardType').html(ctHtml);
				
				$('#paymentMode option[attr-metaid="1"]').attr('selected',true);
				$('#st_deliveryMode option[attr-metaid="1"]').attr('selected',true);
				$('#st_deliveryMode').trigger('change');
			} else {
				showAlertBox("Failure",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

