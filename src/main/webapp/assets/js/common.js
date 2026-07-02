var searchInputFocusLength = 0;
var searchInputKeyEventPrevLength = 0;
var searchInputKeyEventLength = 0;

$(function(){
	/*Search Popup Container - Show and Hide*/
	$(document).on('click','.closePopup',function(){
		$(this).closest('.popupContainer').fadeOut();
	}).on('keydown','.popupContainer',function(e){
		if(e.which == 27){
			$(this).fadeOut();
		}
	}).on('click','.logoutBtn',function(){
//		window.location.href = "http://142.93.218.107:8080/AVG/";
		location.reload(true);
	});
	
	/*$(document).on('keyup','.searchInput',function(e){
		if(e.which !=40 && e.which !=38){
			var value = $(this).val().toLowerCase();
			var tableID = $(this).closest('.searchTableWrapper').find('.searchTable').find('table').attr('id');
			    $('#'+tableID+' tbody tr').filter(function() {
			     $(this).toggle($(this).text().toLowerCase().indexOf(value) > -1)
		    });
		}
	});*/
	
	
	/* Alert Container & Confirm Alert Events*/

	$(document).on("click",".alertClose",function(){
		var state = $(this).closest('.alert_wrapper').find('.alertHeader_text').text();
		$(".alert_container").removeClass('disableScreen',function(){
			$(focusSetter).closest('tr').find('.purproduct_qty input').focus();
			$(focusSetter).closest('tr').find('.product_qty input').focus();
		});
		$('.alert_container.disableScreen').removeAttr('tabindex');
		$(':input:not(".UI_datepicker,.customSelect_field"):enabled:visible:first').focus();
		if(state == 'Success'){
			$('.commonClass_save').closest('.modulePage').find('.navigation_path_container ul').find('li:last-child').prev().trigger('click');
		}
	}).on("click",".confirmAlertClose",function(){
		$(".confirmAlert_container").removeClass('disableScreen');
		$('.confirmAlert_container.disableScreen').removeAttr('tabindex');
	}).on("click",".saveConfirmAlertClose",function(){
		$(".saveConfirmAlert_container").removeClass('disableScreen');
		$('.saveConfirmAlert_container.disableScreen').removeAttr('tabindex');
		$(':input:not(".UI_datepicker"):enabled:visible:first').focus();
	}).on('keydown','.alert_container.disableScreen',function(e){
		if(e.which == '27'){
			$(".alert_container").removeClass('disableScreen');
		}
	});

	/*Multi Search Table*/

	$(document).on('focus','.tableMultiFilterSearch_input',function(e){
		var target = e.target;
		
		if(e.type == 'focusin'){
			searchInputFocusLength,searchInputKeyEventPrevLength,searchInputKeyEventLength = 0;
			
			searchInputFocusLength = $(target).val().length;
		}
	}).on('keydown','.tableMultiFilterSearch_input',function(e){
		var target = e.target;
		if(e.type == 'keydown'){
			searchInputFocusLength = $(target).val().length;
			searchInputKeyEventPrevLength = searchInputFocusLength;
		}
	}).on('keyup','.tableMultiFilterSearch_input',function(e){
		var target = e.target;
		var searchColumn_index = $(this).attr('data-searchCol');
		var eventAction  = '';
		
		if(e.type == 'keyup'){
			searchInputKeyEventLength = $(target).val().length;
			if(searchInputFocusLength > searchInputKeyEventLength){
				eventAction = 'Decrement';
			}else if(searchInputFocusLength < searchInputKeyEventLength){
				eventAction = 'Increment';
			}
			
			if(e.which !=40 && e.which !=38){
				searchMultiFilterColumnValues(searchColumn_index,this,eventAction);
			}
		}
	});
	
	$(document).on('mouseenter','.customTable td:not(".titleRemove")',function(){
		if($(this).find('input').length > 0){
			$(this).attr('title',$(this).find('input').val());
		}else{
			$(this).attr('title',$(this).html());
		}
		
		
	});
	
	/*Common Cancel*/
	$(document).on('click','.cancel_btn',function(){
		var target = $(this).closest('.modulePage').find('.navigation_path_container').find('li:last-child');
		var prevOfTarget = $(target).prev('li');
		
		$(prevOfTarget).trigger('click');
	});
	
	/*Common Row highlighter of Table*/
	$(document).on('focusin','.customTable tbody tr td input',function(){
		$(this).closest('tbody').find('tr').removeClass('Tr-highlighter');
		$(this).closest('tr').addClass('Tr-highlighter');
	});
});



function showAlertBox(alertHeader,alertBody){
	$('.alert_container').addClass('disableScreen');
	$('.alert_container.disableScreen').attr('tabindex',"0").focus();
	$('.alertHeader .alertHeader_text').html(alertHeader);
	$('.alertbody').html(alertBody);
};

function showConfirmAlertBox(alertHeader,alertBody){
	$('.confirmAlert_container').addClass('disableScreen');
	$('.confirmAlert_container.disableScreen').attr('tabindex',"0").focus();
	$('.confirmAlertHeader .confirmAlertHeader_text').html(alertHeader);
	$('.confirmAlertbody').html(alertBody);
};
/*Dynamic Datepicker addition*/
$(document).on('focus',".dynamicDatePicker", function(){
	var date=new Date();
	 $(this).attr('readonly',true);
    if( $(this).hasClass('hasDatepicker') === false )  {
        $(this).datepicker({
        	minDate: new Date(date.getFullYear() - 100,date.getMonth(), date.getDate()),
            maxDate: new Date(date.getFullYear(),date.getMonth(), date.getDate()),
        });
    }

}).on('focus',".dynamicDatePickerFuture", function(){
	var date=new Date();
	 $(this).attr('readonly',true);
   if( $(this).hasClass('hasDatepicker') === false )  {
       $(this).datepicker({
       		minDate: new Date(date.getFullYear() - 10,date.getMonth(), date.getDate()),
           maxDate: new Date(date.getFullYear() + 10,date.getMonth(), date.getDate()),
       });
   }

});

function openPrintDialog( path ) {		
	path = replaceUrlWithDomain(path, contextPath);
};

function replaceUrlWithDomain (fileFullPath, cntPathName){
	if(fileFullPath != undefined && $.trim(fileFullPath) != ""){
		fileFullPath = $.trim(fileFullPath);
		var cntIndex = fileFullPath.indexOf(cntPathName);
		fileFullPath = fileFullPath.substr(cntIndex, fileFullPath.length);
		fileFullPath = window.location.protocol + "//"  + window.location.host + "" + fileFullPath;
	}
	window.open(fileFullPath);
	return fileFullPath;
}

function searchMultiFilterColumnValues(column,target,eventAction){
	// Declare variables 
	var input, filter, table, tr, td, i;
	/*input = document.getElementById(target.id);
	filter = input.value.toUpperCase();*/
	table = $(target).closest('table').attr('id');
	
	if(eventAction == 'Increment'){
		input = document.getElementById(target.id);
		filter = input.value.toUpperCase();
		
		tr = $('#'+table).find("tbody tr:visible");
		// Loop through all table rows, and hide those who don't match the search query
		for (i = 0; i < tr.length; i++) {
			td = tr[i].getElementsByTagName("td")[column];
			if (td) {
				if (td.innerHTML.toUpperCase().indexOf(filter) > -1) {
					tr[i].style.display = "";
													
				} else {
					
					tr[i].style.display ="none";
					
				}
			} 
		}
	}else if(eventAction == 'Decrement'){
		var firstDecrement = false;
		
		$('#'+table+' thead th').each(function(){
			
			var multiSelIndex = $(this).find('.tableMultiFilterSearch_input').closest('th').index();
			if(multiSelIndex >=0){
				if(!firstDecrement){
					tr = $('#'+table).find("tbody tr");
					firstDecrement = true;
				}else if(firstDecrement){
					tr = $('#'+table).find("tbody tr:visible");
				}
				input = $(this).find('.tableMultiFilterSearch_input').attr('id');
				filter = $('#'+input).val().toUpperCase();
				for (i = 0; i < tr.length; i++) {
					td = tr[i].getElementsByTagName("td")[multiSelIndex];
					if (td) {
						if (td.innerHTML.toUpperCase().indexOf(filter) > -1) {
							tr[i].style.display = "";
															
						} else {
							
							tr[i].style.display ="none";
							
						}
					} 
				}
				
			}
		});
	}	
}