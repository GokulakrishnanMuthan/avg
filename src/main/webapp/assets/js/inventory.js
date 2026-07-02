var pulishersDetails = [];
var inventoryDetails = [];
var itemTypeList = [];
var uomList = [];
var languageList = [];
var vendorDetails = [];
$(document).on('click','#saveInventoryDetails',function(){
	var inventoryDetails = [];
	var inventoryItem = {};
	var inventorySaveAlert = [];
	
	/*if($('.inventory_companyName').val() == ""){
		inventorySaveAlert.push("Company Name");
	} 
	if($('.inventory_itemCode').val() == ""){
		inventorySaveAlert.push("Item Code");
	}*/
	/*if($('.inventory_ISBNCode').val() == ""){
		inventorySaveAlert.push(" ISBN Code ");
	}
	if($('.inventory_UOMCode').val() == ""){
		inventorySaveAlert.push(" UOM Code ");
	}
	if($('.inventory_itemType').val() == ""){
		inventorySaveAlert.push(" Type ");
	}
	if($('.inventory_puplishedBy').val() == ""){
		inventorySaveAlert.push(" Published By ");
	}
	if($('.inventory_publishedCode').val() == ""){
		inventorySaveAlert.push(" Published Code ");
	}
	if($('.inventory_itemEditionNo').val() == ""){
		inventorySaveAlert.push(" Edition Number ");
	}
	if($('.inventory_itemPriceBatch').val() == ""){
		inventorySaveAlert.push(" Price Batch ");
	}
	if($('.inventory_itemCostPrice').val() == ""){
		inventorySaveAlert.push(" Cost Price ");
	}
	if($('.inventory_itemSellPrice').val() == ""){
		inventorySaveAlert.push(" Sell Price ");
	}
	if($('.inventory_itemAvailablelQty').val() == ""){
		inventorySaveAlert.push(" Available Quantity ");
	}
	if($('.inventory_itemStorageLoca').val() == ""){
		inventorySaveAlert.push(" Storage Location ");
	}
	if($('.inventory_itemReorderLevel').val() == ""){
		inventorySaveAlert.push(" Reorder Level ");
	}*/
	
	/*if(inventorySaveAlert.length > 0){
		showAlertBox("Validation","Please Enter Item : "+inventorySaveAlert.join());
		return false;
	} else {*/
		/*	inventoryItem["itemCode"] = $('.inventory_companyName').attr('attr-itemcode');*/
			inventoryItem["itemCode"] = $('.inventory_itemCode').val();
			inventoryItem["itemID"] = $('.inventory_ISBNCode').attr('attr-itemcode');
			inventoryItem["itemISBNCode"] = $('.inventory_ISBNCode').val();
			inventoryItem["itemShortDescription"] = $('.inventory_shortDesc').val();
			inventoryItem["itemDescription"] = $('.inventory_desc').val();
			inventoryItem["itemUOMCode"] =$('.inventory_UOMCode option:selected').attr('attr-metaid');
			inventoryItem["itemType"] = $('.inventory_itemType option:selected').attr('attr-metaid');
			inventoryItem["itemPublishedBy"] = $('#inventory_puplishedBy option:selected').attr('attr-publisher');
			inventoryItem["language"] = $('#inven_lang').attr('attr-metaid');
			inventoryItem["author"] = $('.inventory_author').val();
			inventoryItem["itemCategory"] = $('.inventory_subCategory').val();
			inventoryItem["maximumDiscount"] = $('.inventory_itemMaxDisPerc').val();
			inventoryItem["minOrderQty"] = $('.inventory_itemMinOrder').val();
			inventoryItem["maxOrderQty"] = $('.inventory_itemMaxOrder').val();
			inventoryItem["itemCostPrice"] = $('.inventory_itemCostPrice').val();
			inventoryItem["itemSellPrice"] =$('.inventory_itemSellPrice').val();
			inventoryItem["itemAvailableQuantity"] = $('.inventory_itemAvailablelQty').val();
			inventoryItem["itemStorageLocation"] = $('.inventory_itemStorageLoca').val();
			inventoryItem["itemReorderLevel"] = $('.inventory_itemReorderLevel').val();
			inventoryItem["isdeleted"] = $('.inventory_active option:selected').val();
			inventoryDetails.push(inventoryItem);
			
			var saveDetails = {"saveInventoryDetails" : inventoryDetails};
//			console.log('saveBookSellDetailsList > '+JSON.stringify(saveDetails));
			saveInventoryDetails(saveDetails);
//	}
}).on('click','#save_PublisherDetails',function(){
	var vendorDetailsList = [];
	var vendorItem = {};
	var vendorSaveAlert = [];
	
	if($('.publisher_Code').val() == ""){
		vendorSaveAlert.push(" Code ");
	} 
	if($('.publisher_Name').val() == ""){
		vendorSaveAlert.push(" Name ");
	}
	if($('.publisher_Address1').val() == ""){
		vendorSaveAlert.push(" Address 1 ");
	}
	/*if($('.publisher_Address2').val() == ""){
		vendorSaveAlert.push(" Address 2 ");
	}
	if($('.publisher_Address3').val() == ""){
		vendorSaveAlert.push(" Address 3 ");
	}
	if($('.publisher_City').val() == ""){
		vendorSaveAlert.push(" City");
	}
	if($('.publisher_State').val() == ""){
		vendorSaveAlert.push(" State ");
	}
	if($('.publisher_Pin').val() == ""){
		vendorSaveAlert.push(" Pin Code ");
	}*/
	if($('.publisher_Phone').val() == ""){
		vendorSaveAlert.push(" Phone ");
	}
	if($('.publisher_Email').val() == ""){
		vendorSaveAlert.push(" Email ");
	}
	if($('.publisher_Email').val() != ""){
		var emailValitaion = /^([a-zA-Z0-9_\.\-\+])+\@(([a-zA-Z0-9\-])+\.)+([a-zA-Z0-9]{2,4})+$/;
		if(!emailValitaion.test($('.publisher_Email').val())){
			vendorSaveAlert.push("Please Enter Valid Email");
		}
	}
	
	if(vendorSaveAlert.length > 0){
		showAlertBox("Validation","Please Enter Publisher : "+vendorSaveAlert.join());
		return false;
	} else {
			vendorItem["publisherID"] = $('.publisher_Code').attr('attr-pubid');
			vendorItem["publisherCode"] = $('.publisher_Code').val();
			vendorItem["publisherName"] = $('.publisher_Name').val();
			vendorItem["publisherAddressLine1"] = $('.publisher_Address1').val();
			vendorItem["publisherAddressLine2"] = $('.publisher_Address2').val();
			vendorItem["publisherAddressLine3"] = $('.publisher_Address3').val();
			vendorItem["publisherCity"] = $('.publisher_City').val();
			vendorItem["publisherState"] = $('.publisher_State').val();
			vendorItem["publisherZipCode"] =$('.publisher_Pin').val();
			vendorItem["publisherContactPhone"] = $('.publisher_Phone').val();
			vendorItem["publisherContactEmail"] = $('.publisher_Email').val();
			vendorItem["publisherContactEmail"] = $('.publisher_Email').val();
			vendorItem["contactPerson"] = $('.publisher_contactPerson').val();
//			vendorItem["isDeleted"] = $('#publisherStatus_Check').find('input:checked').prop('value');
			vendorItem["isDeleted"] = $('.publisher_status option:selected').val();
			vendorItem["ifscCode"] = $('.payments_IFSCCode').val();
			vendorItem["accountNumber"] = $('.payments_AccNumber').val();
			vendorItem["bankName"] = $('.payments_bankName').val();
			vendorItem["beneficiaryName"] = $('.payments_beneficiaryName').val();
			vendorItem["chequesPayableTo"] = $('.payments_chequesPayable').val();
			vendorDetailsList.push(vendorItem);
			
			var saveDetails = {"saveVendorDetails" : vendorDetailsList};
//			console.log('saveBookSellDetailsList > '+JSON.stringify(saveDetails));
			saveVendorDetails(saveDetails);
	}
}).on('click','.inventory_view',function(){
	var itemID = $(this).closest('tr').find('.inv_viewTab_code').attr('attr-itemcode');
	setTimeout(function(){
		if(inventoryDetails.length > 0){
			for(var i=0;i<inventoryDetails.length;i++){
				if(itemID == inventoryDetails[i].itemID){
					/*$('.inventory_companyName').attr('attr-itemcode',inventoryDetails[i].itemCode);*/
					$('.inventory_companyName').val(inventoryDetails[i].companyName);
					$('.inventory_itemCode').val(inventoryDetails[i].itemCode);
					$('.inventory_active option[value='+inventoryDetails[i].isdeleted+']').attr('selected',true);
					$('.inventory_ISBNCode').attr('attr-itemcode',inventoryDetails[i].itemID);
					$('.inventory_ISBNCode').val(inventoryDetails[i].itemISBNCode);
					$('.inventory_shortDesc').val(inventoryDetails[i].itemShortDescription);
					$('.inventory_desc').val(inventoryDetails[i].itemDescription);
					$('.inventory_UOMCode option[attr-metaid='+inventoryDetails[i].itemUOMCode+']').attr('selected',true);
					$('.inventory_itemType option[attr-metaid='+inventoryDetails[i].itemType+']').attr('selected',true);
//					$('.inventory_publisherName').val(inventoryDetails[i].itemPublishedBy);
					$('#inventory_puplishedBy option[attr-publisher='+inventoryDetails[i].itemPublishedById+']').prop('selected',true);
					if(languageList.length > 0){
						for(var a=0;a<languageList.length;a++){
							if(inventoryDetails[i].language == languageList[a].metadataId){
//								console.log('metadataName > '+languageList[a].metadataName);
								$('#inven_lang').val(languageList[a].metadataName);
								$('#inven_lang').attr('attr-metaid',languageList[a].metadataId);
							}
						}
					}
					$('.inventory_subCategory').val(inventoryDetails[i].itemCategory);
					$('.inventory_author').val(inventoryDetails[i].author);
					$('.inventory_itemMaxDisPerc').val(inventoryDetails[i].maximumDiscount);
					$('.inventory_itemCostPrice').val(inventoryDetails[i].itemCostPrice);
					$('.inventory_itemSellPrice').val(inventoryDetails[i].itemSellPrice);
					$('.inventory_itemAvailablelQty').val(inventoryDetails[i].itemAvailableQuantity);
					$('.inventory_itemStorageLoca').val(inventoryDetails[i].itemStorageLocation);
					$('.inventory_itemReorderLevel').val(inventoryDetails[i].itemReorderLevel);
					$('.inventory_itemMinOrder').val(inventoryDetails[i].minOrderQty);
					$('.inventory_itemMaxOrder').val(inventoryDetails[i].maxOrderQty);
				}
			}
		}
	},700);
})/*.on('keypress keyup blur','.inventory_itemMaxDisPerc',function(){
	if($(this).val() >= 100){
		showAlertBox("Information","Maximum Discount Price : ' 99.99% '  Only");
		$(this).val('');
		return false;
	}
})*/.on('change keyup blur','.inventory_itemMaxDisPerc',function(event){ 
	if($(this).val().charAt(1) == '.'){
		$(this).val($(this).val());
	}else if($(this).val().length == 2){
		$(this).val($(this).val() + ".");
	}
}).on('click','#inventory_language li',function(){
	$('#inven_lang').removeAttr('attr-metaid');
	var attrID = $(this).attr('attr-metaid');
	console.log('attrID > '+attrID);
	$('#inven_lang').attr('attr-metaid',attrID);
}).on('keydown','#inven_lang',function(e){
   if(e.which == '13'){
	   $('#inventory_language').find('.cus_DD_highlighter').trigger('click');
   }
});

$(document).on('keyup','.inventory_row .inventoryForm_value input',function(e){
	var target = e.target;
	var tdtarget = $(target).closest('.enterRouting');
	var trTarget = $(this).closest('.inventory_row');
	
	//if(e.which == "13"){
		//console.log|('Enter clicked');
	//}
	if(e.which == "13"){
		if($(tdtarget).next().is('.enterRouting')){
			$(tdtarget).next().find('input,select').focus();
		}else{
			$(trTarget).next().find('.enterRouting').first().find('input,select').focus();
		}
	}	
}).on('change','.inventory_row .inventoryForm_value select',function(e){
	var target = e.target;
	var tdtarget = $(target).closest('.enterRouting');
	var trTarget = $(this).closest('.inventory_row');
	
	//if(e.which == "13"){
		//console.log|('Enter clicked');
	//}
	
		if($(tdtarget).next().is('.enterRouting')){
			$(tdtarget).next().find('input,select').focus();
		}else{
			$(trTarget).next().find('.enterRouting').first().find('input,select').focus();
		}
		
}).on('change keyup blur','.tableMultiFilterSearch_input',function(){
	var targetStatus = $(this).closest('table');
	var visibleRecords =  targetStatus.find('tbody tr:visible').length;
	targetStatus.find('tfoot').find('.total_Records').html(visibleRecords);
}).on('click','.PublishModify',function(){
	$('.Publishernewmodifypopup').fadeIn();
	var publisherID = $(this).closest('tr').find('.pubtable_Itmcode').attr('attr-pubid');
	setTimeout(function(){
		if(vendorDetails.length > 0){
			for(var i=0;i<vendorDetails.length;i++){
				if(vendorDetails[i].publisherID == publisherID){
					$('.publisher_Code').val(vendorDetails[i].publisherCode);
					$('.publisher_Code').attr('attr-pubid',vendorDetails[i].publisherID);
					$('.publisher_Name').val(vendorDetails[i].publisherName);
					$('.publisher_Address1').val(vendorDetails[i].publisherAddressLine1);
					$('.publisher_Address2').val(vendorDetails[i].publisherAddressLine2);
					$('.publisher_Address3').val(vendorDetails[i].publisherAddressLine3);
					$('.publisher_City').val(vendorDetails[i].publisherCity);
					$('.publisher_State').val(vendorDetails[i].publisherState);
					$('.publisher_Pin').val(vendorDetails[i].publisherZipCode);
					$('.publisher_Phone').val(vendorDetails[i].publisherContactPhone);
					$('.publisher_Email').val(vendorDetails[i].publisherContactEmail);
					$('.publisher_contactPerson').val(vendorDetails[i].contactPerson);
					$('.publisher_status option[value='+vendorDetails[i].isDeleted+']').attr('selected',true);
					$('.payments_IFSCCode').val(vendorDetails[i].ifscCode);
					$('.payments_AccNumber').val(vendorDetails[i].accountNumber);
					$('.payments_bankName').val(vendorDetails[i].bankName);
					$('.payments_beneficiaryName').val(vendorDetails[i].beneficiaryName);
					$('.payments_chequesPayable').val(vendorDetails[i].chequesPayableTo);
					/*if(vendorDetails[i].isDeleted == "N"){
						$('#publisherActive').prop('checked',true);
					}else{
						$('#publisherInActive').prop('checked',true);
					}*/
				}
			}
		}
	},1000);
})/*.on('click','.inventory_viewadd',function(){
	var itemID = $(this).closest('tr').find('.inv_viewTab_code').attr('attr-itemcode');
	var description = $(this).closest('tr').find('.inv_viewTab_desc').html();
	console.log("===itemID==="+itemID+"======description===="+description)
	getInventoryInactive(itemID,description);
})*/;

function getInventoryDetails(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/inventory/getInventoryDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
				inventoryDetails 	= res.inventoryDetails;
				pulishersDetails 	= res.publisherDetails;
				itemTypeList 		= res.itemTypeList;
				uomList				= res.uomlist;
				languageList 		= res.languageList;
				if(inventoryDetails.length > 0){
					var loadInventoryDetails = '';
					for(var i=0;i<inventoryDetails.length;i++){
						loadInventoryDetails += '<tr><td class="inv_viewTab_Itmcode">'+inventoryDetails[i].itemCode+'</td>'
						loadInventoryDetails += '<td class="inv_viewTab_code" attr-itemcode='+inventoryDetails[i].itemID+'>'+inventoryDetails[i].itemISBNCode+'</td>'
						loadInventoryDetails += '<td class="inv_viewTab_desc">'+inventoryDetails[i].itemDescription+'</td>'
						loadInventoryDetails += '<td class="inv_viewTab_publish">'+inventoryDetails[i].itemPublishedBy+'</td>'
						loadInventoryDetails += '<td class="inv_viewTab_sellprice">'+inventoryDetails[i].itemSellPrice+'</td>'
						loadInventoryDetails += '<td class="inv_viewTab_avlQty">'+inventoryDetails[i].itemAvailableQuantity+'</td>'
						loadInventoryDetails += '<td class="inventory_view linker titleRemove"><a data-page="avginventorypage">Modify</a></td></tr>'
					}
					$('#loadInventoryDetails tbody').append(loadInventoryDetails);
					$('.total_Records').html(inventoryDetails.length);
				}
				
			} else {
				showAlertBox("Exception",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function getPublisherDetails(){
	if(pulishersDetails.length > 0){
		var loadPublisherDetails = '<option attr-publisher="">Select Publisher</option>';
		for(var i=0;i<pulishersDetails.length;i++){
			loadPublisherDetails += '<option attr-publisher='+pulishersDetails[i].itemPublishedBy+'>'+pulishersDetails[i].publisherName+'</option>';
		}
		$('#inventory_puplishedBy').append(loadPublisherDetails);
	}
	if(itemTypeList.length > 0){
		var loadItemTypeList = '<option attr-metaid="">Select Item Type</option>';
		for(var i=0;i<itemTypeList.length;i++){
			loadItemTypeList += '<option attr-metaid='+itemTypeList[i].metadataId+'>'+itemTypeList[i].metadataName+'</option>';
		}
		$('.inventory_itemType').append(loadItemTypeList);
	}
	
	if(uomList.length > 0){
		var loadUOMCodeList = '<option attr-metaid="">Select UOM</option>';
		for(var i=0;i<uomList.length;i++){
			loadUOMCodeList += '<option attr-metaid='+uomList[i].metadataId+'>'+uomList[i].metadataName+'</option>';
		}
		$('.inventory_UOMCode').append(loadUOMCodeList);
	}
	if(languageList.length > 0){
		var loadLanguageList = '';
		for(var i=0;i<languageList.length;i++){
			loadLanguageList += '<li attr-metaid='+languageList[i].metadataId+'>'+languageList[i].metadataName+'</li>';
		}
		$('#inventory_language').append(loadLanguageList);
	}
};

function saveInventoryDetails(inventoryDetails){
	$.ajax({
	type: "POST",
	url: contextPath +'/app/inventory/saveInventoryDetails.do?',
	data:JSON.stringify(inventoryDetails),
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
		if(res.responseMsg == "This Item Code is Already Existed"){
			showAlertBox("Information",res.responseMsg);
		}else{
			$('.cancel_btn').trigger('click');
		}
	} else {
		showAlertBox("Failure","Inventory Data not saved : ",res.responseMsg);
	}
	} ,error : function(xhr, textStatus, errorThrown){
		showAlertBox("Exception",errorThrown);
	}
	});
};

function getVendorDetails(){
	vendorDetails = [];
	$.ajax({
		type: "GET",
		url: contextPath +'/app/inventory/getPublisherDetails.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
				$('#publisherDetailsTable tbody').html('');
				$('.total_Records').html('');
				vendorDetails 	= res.vendorDetails;
				if(vendorDetails.length > 0){
					var loadVendorDetails = '';
					for(var i=0;i<vendorDetails.length;i++){
						loadVendorDetails += '<tr><td class="pubtable_Itmcode" attr-pubid='+vendorDetails[i].publisherID+'>'+vendorDetails[i].publisherCode+'</td>'
						loadVendorDetails += '<td class="pubtable_Name">'+vendorDetails[i].publisherName+'</td>'
						loadVendorDetails += '<td class="pubtable_E-mail">'+vendorDetails[i].publisherContactEmail+'</td>'
						loadVendorDetails += '<td class="pubtable_Phone">'+vendorDetails[i].publisherContactPhone+'</td>'
//						loadVendorDetails += '<td class="pubtable_Add1">'+vendorDetails[i].publisherAddressLine1+'</td>'
						loadVendorDetails += '<td class="pubtable_City">'+vendorDetails[i].publisherCity+'</td>'
						loadVendorDetails += '<td class="pubtable_State">'+vendorDetails[i].publisherState+'</td>'
						loadVendorDetails += '<td class="pubtable_Pin">'+vendorDetails[i].publisherZipCode+'</td>'
						loadVendorDetails += '<td class="pubtable_Action linker titleRemove"><a data-page="avgpublishermodifypage" class="PublishModify">Modify</a></td></tr>'
						
					}
					$('#publisherDetailsTable tbody').append(loadVendorDetails);
					$('.total_Records').html(vendorDetails.length);
				}else{
					showAlertBox("Information","No Records");
				}
				
			} else {
				showAlertBox("Exception",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function saveVendorDetails(inventoryDetails){
	$.ajax({
	type: "POST",
	url: contextPath +'/app/inventory/saveVendorDetails.do?',
	data:JSON.stringify(inventoryDetails),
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
//			$('.publisherpopup_cancel').trigger('click');
//			getVendorDetails();
			showAlertBox("Information",res.responseMsg);
		} else {
			showAlertBox("Failure","Publisher Data not saved : ",res.errorMsg);
		}
	} ,error : function(xhr, textStatus, errorThrown){
		showAlertBox("Exception",errorThrown);
	}
	});
};

//function getInventoryInactive(itemID,description){
//	$.ajax({
//	type: "POST",
//	url: contextPath +'/app/inventory/inactiveInventoryDetails.do?',
//	data : {"itemID" : itemID},
//	contentType: 'application/json; charset=utf-8',
//	dataType: 'json',
//	beforeSend: function() {
//		$('.loading_container').css({"display":"block"}); 
//	},
//	complete: function() {
//		$('.loading_container').css({"display":"none"});
//	},
//	success : function(res) {
//			if(res.valid){
//				showAlertBox("Success",""+description+"has been Inactived Succesfully");
//				getInventoryDetails();
//			} else {
//				showAlertBox("Failure","Inventory Data not deleted : ",res.responseMsg);
//			}
//	} ,error : function(xhr, textStatus, errorThrown){
//		showAlertBox("Exception",errorThrown);
//	}
//	});
//
//};