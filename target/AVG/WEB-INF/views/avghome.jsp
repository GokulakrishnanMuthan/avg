<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:url value="/login" var="loginUrl" />
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta charset='utf-8' />
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<%@ page contentType="text/html; charset=UTF-8" %>

<c:set var="contextPath" value="<%=request.getContextPath()%>"></c:set>
<%	String versionValue="1.0.0";	%> <!--version -->
<!-- Inclusion of Font Awesome -->
<link rel="stylesheet" href="${contextPath}/library_Asset/font-awesome-4.7.0/css/font-awesome.min.css" />
<script src="https://ajax.googleapis.com/ajax/libs/jquery/2.1.1/jquery.min.js"></script>
    <link rel="stylesheet" href="https://ajax.googleapis.com/ajax/libs/jqueryui/1.12.1/themes/smoothness/jquery-ui.css">
<script src="https://ajax.googleapis.com/ajax/libs/jqueryui/1.12.1/jquery-ui.min.js"></script>
<!-- Inclusion of external CSS -->
<link rel="stylesheet" type="text/css" href="${contextPath}/CSS/style.css?v="+<%= versionValue%> ">
<link rel="stylesheet" type="text/css" href="${contextPath}/CSS/customDropDown.css?v="+<%= versionValue%> ">
<!-- Inclusion of JQuery UI CSS -->
<link rel="stylesheet" type="text/css" href="${contextPath}/library_Asset/jQueryUI_1.12.1/jquery-ui.css">
<link rel='stylesheet' id='blogarama-google-fonts-css'  href='//fonts.googleapis.com/css?family=Lato%3A400%2C300%2C700%2C900%7CMerriweather%3A400%2C700%2C300%2C500%7CRaleway%3A300%2C400%2C700%7CLora%3A300%2C400%2C700&#038;ver=4.9.9' type='text/css' media='all' />


<title>AVG</title>
</head>
<body>
	<div class="module_loadpageContainer login_Container">
		<div class="module_HeaderContainer">
			<div class="module_headleftdiv">

			</div>
			<div class="module_headImgdiv">
				<div class="header_Imgcontainer">
						<img src="${contextPath}/assets/images/AVG-Final.jpg">
				</div>
			</div>
			<div class="module_headrightdiv">

			</div>
		</div>
		<div class="module_loginbodyContainer">
			<div class="login_boxContainer">
				<div class="Logcontent_header">
					<span><i class="fa fa-book" aria-hidden="true"></i></span>
					<span>Book Store</span>
				</div>
				<div class="login_DetDiv">
					<div class="Log_head">Sign In</div>
					<div class="Login_rowDiv">
						<input class="column_valuecontroler" type="text" placeholder="Email" id="emailId" value="">
					</div>
					<div class="Login_rowDiv">
						<input class="column_valuecontroler" type="password" placeholder="Password" id="password" value="">
					</div>
					<div class="Login_rowDiv">
						<button class="AVG_loginBtn" attr-purapp=<%= request.getParameter("status") %>>SIGN IN</button>
					</div>
					<div class="Login_rowDiv">
						<span>Forgot</span>
						<a href="#">Username / Password?</a>
					</div>
					<!-- <div class="Login_rowDiv">
						<span>Create an account?</span>
						<a href="#">Sign up</a>
					</div> -->
				</div>
			</div>
		</div>
		<div class='loading_container'>
			<span>
				<i class="fa fa-cog fa-spin" aria-hidden="true"></i>
			</span>
		</div>
	</div>
	
	<div class="AVG-moduleLoadingSection">
		<div class="AVG-headerMenuContainer">
			<!-- <div class="AVG-HeaderMenuBtn menuPageChanger" id='menuBtn-inventory' data-page='avginventorytableviewpage'>Inventory</div>
			<div class="AVG-HeaderMenuBtn menuPageChanger" data-page='avgsalestableviewpage'>Sales</div>
			<div class="AVG-HeaderMenuBtn">Purchase</div> -->
			<span class="storeName home_pageChanger" data-page='avg_landing'>AVG BookStore</span>
			<div class='logoutBtn'><i class="fa fa-sign-out" aria-hidden="true"></i></div>
			<div class="storeAddress showStoreAddressDetails">
				<!-- <div>Arsha Vidya Gurukulam,</div>
				<div>Anaikatti P.O.,Coimbatore ,Tamil Nadu 641 108, India.</div> -->
			</div>
			
		</div>
		
		<!-- <div class="menuDD_container">
			<div class="menuDD_inventory menuDD" id="menuInventory_DD">
				<ul>
					<li class="menuPageChanger" data-page='inventorymaintenance'>Maintenance</li>
					<li class="menuPageChanger" data-page='inventoryclosingstock'>Closing Stock</li>
				</ul>
			</div>
		</div> -->
		<div class="avg_loader"></div>
	</div>
	
	<div class="alert_container">
		<div class="alert_wrapper">
			<div class="alertHeader">
				<span><i class="fa fa-exclamation-triangle"></i></span>
				<span class="alertHeader_text">Alert</span>
				
				<span class="alert_container_close alertClose">
					<i class="fa fa-times" aria-hidden="true"></i>
				</span>
			</div>
			<div class="alertbody">
			
			</div>
			<div class="alertfooter">
				<button class="alertClose">Ok</button>
			</div>
		</div>	
	</div>
	
	<script src="${contextPath}/library_Asset/jquery-1.12.4.js"></script>			
	<script src="${contextPath}/library_Asset/jQueryUI_1.12.1/jquery-ui.js"></script>
	
	<script src="${contextPath}/assets/js/custom_DD.js"></script>
	<script src="${contextPath}/assets/js/common.js"></script>
	<script src="${contextPath}/assets/js/sales.js"></script>
	<script src="${contextPath}/assets/js/AVG-home.js"></script>
	<script src="${contextPath}/assets/js/salesTransaction.js"></script>
	<script src="${contextPath}/assets/js/inventory.js"></script>
	<script src="${contextPath}/assets/js/inventoryclosingstock.js"></script>
	<script src="${contextPath}/assets/js/purchase.js"></script>
	
	
	<script type="text/javascript">
		var contextPath = "<%=request.getContextPath() %>";
		var listUL='<ul id="breadCrumb_UL"></ul>';
		var listItems ="";
		//var clickedModuleName = "";
		 
		 
		$(document).on('click','.buttonPageChanger',function(){
			var dataPage = $(this).attr('data-page').toLowerCase();
			var dataPage_val = dataPage.split(' ').join('');
			var clickedBtn_text = $(this).text();
			listItems += '<li data-breadLink ='+dataPage_val+'><span class="listSlasher"> > </span>'+clickedBtn_text+'</li>'; //Adds the li value to the existing list items
			
			
			$(".avg_loader").html("");
			$(".avg_loader").load('${contextPath}/app/main/showpage/'+dataPage_val,function(){
				$('.navigation_path_container').append(listUL); //Creates a new UL
				$('#breadCrumb_UL').append(listItems); // Append the existing li into the UL
			});
		}).on('click','.home_pageChanger',function(){
			var dataPage = $(this).attr('data-page').toLowerCase();
			var dataPage_val = dataPage.split(' ').join('');
			
			$(".avg_loader").html("");
			$(".avg_loader").load('${contextPath}/app/main/showpage/'+dataPage_val,function(){
				//clickedModuleName = "home";
				$('.navigation_path_container').html("");
				$('.navigation_path_container').append(listUL);
				listItems = '<li data-breadLink ="avg_landing">Home</li>';
				$('#breadCrumb_UL').append(listItems); // Append the existing li into the UL
			});
		}).on('click','.iconWrapper',function(){
			var dataPage = $(this).attr('data-page').toLowerCase();
			var dataPage_val = dataPage.split(' ').join('');
			var clickedIconText = $(this).find('.icon_header span').text();
			listItems += '<li data-breadLink ='+dataPage_val+'><span class="listSlasher"> > </span>'+clickedIconText+'</li>'; //Adds the li value to the existing list items
			
			$(".avg_loader").html("");
			$(".avg_loader").load('${contextPath}/app/main/showpage/'+dataPage_val,function(){
				$('.navigation_path_container').append(listUL); //Creates a new UL
				$('#breadCrumb_UL').append(listItems); // Append the existing li into the UL
			});
		}).on('click','.linker a',function(){
			var dataPage = $(this).attr('data-page').toLowerCase();
			var dataPage_val = dataPage.split(' ').join('');
			var clickedAnchorText = $(this).text();
			
			listItems += '<li data-breadLink ='+dataPage_val+'><span class="listSlasher"> > </span>'+clickedAnchorText+'</li>'; //Adds the li value to the existing list items
			
			$(".avg_loader").html("");
			$(".avg_loader").load('${contextPath}/app/main/showpage/'+dataPage_val,function(){
				$('.navigation_path_container').append(listUL); //Creates a new UL
				$('#breadCrumb_UL').append(listItems); // Append the existing li into the UL
			});
		}).on('click','#breadCrumb_UL li',function(){
			var breadCrumb_link_value = $(this).data("breadlink");
			var listIndex = $(this).index();
			var remaning_li;
			
			$(".avg_loader").html("");
			$(".avg_loader").load('${contextPath}/app/main/showpage/'+breadCrumb_link_value,function(){
				$('.navigation_path_container').append(listUL); //Creates a new UL
				$('#breadCrumb_UL').append(listItems); // Append the existing li into the UL
				
				$('#breadCrumb_UL').find('li').eq(listIndex).nextAll().remove();
				remaning_li = $('#breadCrumb_UL li').clone();
				$('#breadCrumb_UL').empty();
				$('#breadCrumb_UL').append(remaning_li);
				listItems = "";
				
				$('#breadCrumb_UL li').each(function(i){
					listItems += '<li data-breadLink ='+$(this).attr('data-breadLink')+'><span class="listSlasher">  </span>'+$(this).text()+'</li>'; 
				});
			});
		});
		removeParam("status");
	</script>
</body>
</html>