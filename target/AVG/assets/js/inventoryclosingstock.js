var closingStockSaveIndexEdit = false;
$(document).on('click','#inventoryClosaingStockSave',function(){
	var csSaveList = [];
	$('#ClosingStockInventoryDetails tbody tr').each(function(){
		if($(this).find('td:nth-child(1)').attr('attr-savemodifyflag') == "true"){
			var csSaveItms = {};
			csSaveItms["itemID"] = $(this).find('td:nth-child(3) :input').attr('attr-itemid');
			csSaveItms["itemCode"] = $(this).find('td:nth-child(3) :input').val();
			if($(this).find('td:nth-child(4) :input').val() != ""){
				csSaveItms["itemCostPrice"] = $(this).find('td:nth-child(4) :input').val();
			} else {
				csSaveItms["itemCostPrice"] = "0.00";
			}
			if($(this).find('td:nth-child(5) :input').val() != ""){
				csSaveItms["itemSellPrice"] = $(this).find('td:nth-child(5) :input').val();
			} else {
				csSaveItms["itemSellPrice"] = "0.00";
			}
			csSaveItms["itemAvailableQuantity"] = $(this).find('td:nth-child(7) :input').val();
			if($(this).find('td:nth-child(6) :input').val() != ""){
				csSaveItms["maximumDiscount"] = $(this).find('td:nth-child(6) :input').val();
			} else {
				csSaveItms["maximumDiscount"] = "0";
			}
			csSaveList.push(csSaveItms);
		}
	});
	if(csSaveList.length > 0){
		var saveInventoryClosingStockDataList = {"inventoryClosingStockSaveData" :csSaveList };
		saveInventoryClosingStock(saveInventoryClosingStockDataList);
	} else {
		showAlertBox("Infomation","No Changes to save");
		return false;
	}
}).on('change','#ClosingStockInventoryDetails tbody tr input',function(){
	$(this).closest('tr').find('td:nth-child(1)').attr('attr-savemodifyflag',true);
	
});
function getInventoryclosingStockData(){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/inventory/getInventoryclosingStockData.do?',
		dataType: 'json',
		beforeSend: function() {
			$('.loading_container').css({"display":"block"}); 
		},
		complete: function() {
			$('.loading_container').css({"display":"none"});
		},
		success : function(res) {
			if(res.valid){
				var inventoryClosingStockDataList = res.inventoryClosingStockDataList;
				loadDataIntoClosingStockTable(inventoryClosingStockDataList);
			} else {
//				alert(res.errorMsg);
				showAlertBox("Success",res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
//			alert(errorThrown);
			showAlertBox("Success",errorThrown);
		}
	});
};

function loadDataIntoClosingStockTable(inventoryClosingStockDataList){
	var inventoryClosingStockDataListLength = inventoryClosingStockDataList.length;
	var ihtm = '';
	if(inventoryClosingStockDataListLength > 0){
		for(var i=0;i<inventoryClosingStockDataListLength;i++){
			ihtm += '<tr>';
			ihtm += '<td class="inv_ClosStock_desc" attr-savemodifyflag="false">'+inventoryClosingStockDataList[i].itemDescription+'';
			ihtm += '</td>';
			ihtm += '<td class="inv_ClosStock_publish" attr-publisherid="'+inventoryClosingStockDataList[i].itemPublishedBy+'">'+inventoryClosingStockDataList[i].publisherName+'';
			ihtm += '</td>';
			ihtm += '<td class="inv_ClosStockTab_code"><input type="text" class="textValueControl" attr-itemid="'+inventoryClosingStockDataList[i].itemID+'" value="'+inventoryClosingStockDataList[i].itemCode+'">';
			ihtm += '</td>';
			ihtm += '<td class="inv_ClosStock_cost spinneroff"><input type="number" class="textValueControl"  value="'+inventoryClosingStockDataList[i].itemCostPrice+'">';
			ihtm += '</td>';
			ihtm += '<td class="inv_ClosStock_sellingcost spinneroff"><input type="number" class="textValueControl"  value="'+inventoryClosingStockDataList[i].itemSellPrice+'">';
			ihtm += '</td>';
			ihtm += '<td class="inv_ClosStock_priceeffedate spinneroff"><input type="number" class="textValueControl" value="'+inventoryClosingStockDataList[i].maximunDiscountStr+'">';
			ihtm += '</td>';
			ihtm += '<td class="inv_ClosStock_closingstock spinneroff"><input type="number" class="textValueControl" value="'+inventoryClosingStockDataList[i].itemAvailableQuantity+'">';
			ihtm += '</td>';
			ihtm += '</tr> ';
		}
	}
	$('#ClosingStockInventoryDetails tbody').html(ihtm);
};

function saveInventoryClosingStock(saveInventoryClosingStockDataList){
	$.ajax({
		type: "POST",
		url: contextPath +'/app/inventory/saveInventoryClosingStockDetails.do?',
		data:JSON.stringify(saveInventoryClosingStockDataList),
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
			showAlertBox("Success","Data updated successfully.");
//			alert("Data updated successfully.");
			getInventoryclosingStockData();
		} else {
			showAlertBox("Failure","Closing Stock Data not saved : ",res.responseMsg);
//			alert(res.errorMsg);
		}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
		});
};