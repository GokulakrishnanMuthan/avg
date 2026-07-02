var listUL='<ul id="breadCrumb_UL"></ul>';
var listItems ="";

$(document).on('click','.AVG_loginBtn',function(){
	var loginAlertFields = [];
	if($('#emailId').val() == ""){
		loginAlertFields.push(" Email ");
	} if($('#password').val() == ""){
		loginAlertFields.push(" Password ");
	}
	if(loginAlertFields.length > 0){
		showAlertBox("Exception","Please enter '"+loginAlertFields.join()+"' ");
	} else {
		avgAuthentication($('#emailId').val(),$('#password').val());
	}
}).on('mouseenter','.icon_container,.icon_detailer',function(e){
	var target = e.target;
	var iconWrapper = $(target).closest('.iconWrapper');
	$('.icon_detailer').css({'width':'0%'});
	
	$(iconWrapper).find('.icon_detailer').css({'width':'59%'}).promise().done(function(){
		$(iconWrapper).find('.detailer_content').fadeIn(1000);
	});
});

/*$(document).on('click','.AVG-HeaderMenuBtn',function(){
	var menuBtnOffset = $(this).offset();
	var menuBtnHeight = $(this).outerHeight();
	var menuBtnTop = menuBtnOffset.top + menuBtnHeight + 5;
	var menuBtnLeft = menuBtnOffset.left;
	$('.menuDD').slideUp();
	$('.AVG-HeaderMenuBtn').removeClass('menuHighlighter');
	$(this).addClass('menuHighlighter');
	
	if($(this).is('#menuBtn-inventory')){
		$('#menuInventory_DD').css({'top':menuBtnTop,'left':menuBtnLeft}).slideDown();
	}
}).on('click','.menuPageChanger',function(){
	$('.menuDD').slideUp();
});*/

function avgAuthentication(userId,password){
	$.ajax({
		type: "POST",
		url: contextPath + '/app/user/avgAuthentication.do?',
		data:{"userId": userId,"password": password},
		beforeSend: function() {
			$('.Busyloader_container').fadeIn().css({"display":"flex"}); 
		},
		complete: function() {
			$('.Busyloader_container').css({"display":"none"});
		},
		success : function(data){
			if(data.valid){
				if(data.errorMsg == "match"){
					var storeCompanyDetails = data.storeCompanyDetails;
					if(storeCompanyDetails.length > 0){
						var loadCompanyDetails = '';
//						$('.invoive_header').html(storeCompanyDetails[0].companyName+','+storeCompanyDetails[0].companyCity+','+storeCompanyDetails[0].companyState+','+storeCompanyDetails[0].companyZipCode+','+storeCompanyDetails[0].companyContactEmail+','+storeCompanyDetails[0].companyContactPhone);
						for(var i=0;i<storeCompanyDetails.length;i++){
							loadCompanyDetails += '<div class="avgCompanyName">'+storeCompanyDetails[0].companyName+',</div>'
							loadCompanyDetails += '<div class="avgCompanyDetails" attr-email="'+storeCompanyDetails[0].companyContactEmail+'" attr-phoneNumber="'+storeCompanyDetails[0].companyContactPhone+'">'+storeCompanyDetails[0].companyAddressLine1+', '+storeCompanyDetails[0].companyCity+', '+storeCompanyDetails[0].companyState+', '+storeCompanyDetails[0].companyZipCode+', India.</div>'
						}
						$('.showStoreAddressDetails').html(loadCompanyDetails);
					} else {
						showAlertBox("Exception","No company details to show.");
					}
					$('.login_Container').css({'display':'none'});
					$('.AVG-moduleLoadingSection').fadeIn(function(){
						var modulePageStatus = $('.AVG_loginBtn').attr('attr-purapp');
						if(modulePageStatus == "Prepared"){
							$(".avg_loader").html("");
							$(".avg_loader").load(contextPath+'/app/main/showpage/purchaseapproved',function(){
								$('.navigation_path_container').html("");
								$('.navigation_path_container').append(listUL);
								listItems += '<li data-breadLink ="avg_landing">Home</li>';
								listItems += '<li data-breadLink ="purchaseapproved">Purchase Approval</li>';
								$('#breadCrumb_UL').append(listItems);
							});
						}else{
							$('.home_pageChanger').trigger('click');
						}
					});
				} else {
					showAlertBox("Exception",data.errorMsg);
				}
			} else {
				showAlertBox("Exception",data.errorMsg);
			}
		},error : function(xhr, textStatus, errorThrown){
			showAlertBox("Exception",errorThrown);
		}
	});
};

function removeParam(parameter){
	  var url=document.location.href;
	  var urlparts= url.split('?');

	 if (urlparts.length>=2)
	 {
	  var urlBase=urlparts.shift(); 
	  var queryString=urlparts.join("?"); 

	  var prefix = encodeURIComponent(parameter)+'=';
	  var pars = queryString.split(/[&;]/g);
	  for (var i= pars.length; i-->0;)               
	      if (pars[i].lastIndexOf(prefix, 0)!==-1)   
	          pars.splice(i, 1);
//	  url = urlBase+'?'+pars.join('&');
	  url = urlBase;
	  window.history.pushState('',document.title,url); // added this line to push the new url directly to url bar .

	}
	return url;
	}