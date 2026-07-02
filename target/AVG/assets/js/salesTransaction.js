$(document).on('click','#printSalesRegisterDetails',function(){
	var fromDate = $('.salesRegisterFromDate').val();
	var toDate = $('.salesRegisterToDate').val();
	var startDate = new Date(fromDate);
	var endDate = new Date(toDate);

	if(fromDate != "" || toDate != ""){
		if(fromDate == toDate){
			viewDateWiseInvoiceReports(fromDate,toDate);
		}else if (startDate < endDate){
			viewDateWiseInvoiceReports(fromDate,toDate);
		}else{
			showAlertBox("Information","Must be greater than From Date.");
		}
	}else{
		showAlertBox("Information","Please Fill - From Date or To Date");
	}
}).on('click','#salesRegisterReportView',function(){
	var fromDate = $('.salesRegisterFromDate').val();
	var toDate = $('.salesRegisterToDate').val();
	var startDate = new Date(fromDate);
	var endDate = new Date(toDate);

	if(fromDate != "" || toDate != ""){
		if(fromDate == toDate){
			getSalesregisterReportDetails(fromDate,toDate);
		}else if (startDate < endDate){
			getSalesregisterReportDetails(fromDate,toDate);
		}else{
			showAlertBox("Information","Must be greater than From Date.");
		}
	}else{
		showAlertBox("Information","Please Fill - From Date or To Date");
	}
}).on('focus','.salesRegisterFromDate,.salesRegisterToDate',function(){
	$('#printSalesRegisterDetails').attr('disabled',true);
	$('#printSalesRegisterDetails').css({"cursor": "not-allowed"});
	$('#excelSalesRegisterDetails').attr('disabled',true);
	$('#excelSalesRegisterDetails').css({"cursor": "not-allowed"});
	$('#salesRegisterDetails tbody').html('');
}).on('click','#excelSalesRegisterDetails',function(){
	var fromDate = $('.salesRegisterFromDate').val();
	var toDate = $('.salesRegisterToDate').val();
	var startDate = new Date(fromDate);
	var endDate = new Date(toDate);

	if(fromDate != "" || toDate != ""){
		if(fromDate == toDate){
			viewDateWiseInvoiceExcel(fromDate,toDate);
		}else if (startDate < endDate){
			viewDateWiseInvoiceExcel(fromDate,toDate);
		}else{
			showAlertBox("Information","Must be greater than From Date.");
		}
	}else{
		showAlertBox("Information","Please Fill - From Date or To Date");
	}
});

function getSalesregisterReportDetails(registerfromDate,registertoDate){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/salesTransaction/getSalesregisterReportDetails.do?',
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
				$('#printSalesRegisterDetails').removeAttr('disabled');
				$('#printSalesRegisterDetails').css({"cursor": "pointer"});
				$('#excelSalesRegisterDetails').removeAttr('disabled');
				$('#excelSalesRegisterDetails').css({"cursor": "pointer"});
				$('#salesRegisterDetails tbody').html('');
				if(salesRegisterList.length > 0){
					var loadSalesRegisterList = '';
					for(var i=0;i<salesRegisterList.length;i++){
						loadSalesRegisterList += '<tr><td class="salesReg_invDate">'+salesRegisterList[i].transactionDate+'</td>'
						loadSalesRegisterList += '<td class="salesReg_invNo">'+salesRegisterList[i].invoiceNo+'</td><td class="salesReg_payMode">'+salesRegisterList[i].transactionPaymentMode+'</td>'
						loadSalesRegisterList += '<td class="salesReg_payRef">'+salesRegisterList[i].transactionPaymentReferenceNumber+'</td><td class="salesReg_ttl_amt">'+salesRegisterList[i].totalAmount+'</td>'
						loadSalesRegisterList += '<td class="salesReg_Pkg_Fwd">'+salesRegisterList[i].pkgfwdcharges+'</td><td class="salesReg_books">'+salesRegisterList[i].books_Total+'</td>'
						loadSalesRegisterList += '<td class="salesReg_photos">'+salesRegisterList[i].photos_Total+'</td><td class="salesReg_cds">'+salesRegisterList[i].cd_Total+'</td>'
						loadSalesRegisterList += '<td class="salesReg_beeds">'+salesRegisterList[i].beeds+'</td></tr>'
					}
					$('#salesRegisterDetails tbody').append(loadSalesRegisterList);
				}
			}else {
				showAlertBox("Failure - Data not found : "+res.errorMsg);
			}
		} ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};


function viewDateWiseInvoiceReports(registerfromDate,registertoDate){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/jasperReports/viewDateWiseInvoiceReports.do?',
		data:{fromDate : registerfromDate , toDate : registertoDate,reportType : "pdf"},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
				if(res.url != ""){
					var temp = res.url;
					openPrintDialog ( temp );
				}
				
				//showAlertBox("Success","Pdf Generated successfully");
			}else {
				showAlertBox("Failure",res.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};


function viewDateWiseInvoiceExcel(registerfromDate,registertoDate){
	$.ajax({
		type: "GET",
		url: contextPath +'/app/jasperReports/viewDateWiseInvoiceExcelReports.do?',
		data:{fromDate : registerfromDate , toDate : registertoDate},
		dataType: 'json',
		success : function(res) {			
			if(res.valid){
//				$.fileDownload(res.url);
				$('#tiggerExcelFileAngerTag').prop('href',contextPath+'/assets/salesRegisterExcel/'+res.url);
				$('#tiggerExcelFileAngerTag')[0].click();
				setTimeout(function(){
					deleteSalesRegisterDetails(res.url,"Sales");
				},1000);
			}else {
				showAlertBox("Failure",res.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function deleteSalesRegisterDetails(fileName,invoiceType){
	$.ajax({
		url: contextPath +'/app/jasperReports/removeXlsxFile.do?',
		type: "POST",
		data: {
			fileName : fileName,
			invoiceType : invoiceType
		},
		beforeSend: function() {
		},
		complete: function() {
		},
		success : function(res){
			if(res.valid){	
				
			} else {
				showAlertBox("Failure : " + res.errorMsg);
			}
		}  ,error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception : ",errorThrown);
		}
	});
};
