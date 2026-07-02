<div class="modulePage" id='AvgMastersPublisherPage'>
	<div class="navigation_path_container"></div>
	
	<div class="moduleContainer">
		<div class="moduleBody">
			<div class="MastPublishNewBtnSection">
				<button class="publisher_NewBtn buttonPageChanger" data-page="avgpublishermodifypage">New</button>
			</div>
			<div class="MastPublishTableSection">
				<div class="tableWrapper MastPublishTableviewwrapper">
					<table class="customTable Mastpublish_table" id="publisherDetailsTable">
						<thead>
							<tr>
								<th class="pubtable_Itmcode">Publisher Code</th>
								<th class="pubtable_Name">Name</th>
								<th class="pubtable_E-mail">E-mail</th>
								<th class="pubtable_Phone">Phone</th>
								<!-- <th class="pubtable_Add1">Address Line1</th> -->
								<!-- <th class="pubtable_Add2">Address Line2</th>
								<th class="pubtable_Add3">Address Line3</th> -->
								<th class="pubtable_City">City</th>
								<th class="pubtable_State">State</th>
								<th class="pubtable_Pin">PIN</th>
								<th class="pubtable_Action">Action</th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<!-- <tr>
								<td class="pubtable_Itmcode">1117</td>
								<td class="pubtable_Name">INFANT READER</td>
								<td class="pubtable_Add1">Saibaba Colony</td>
								<td class="pubtable_Add2">NSR Road</td>
								<td class="pubtable_Add3">Coimbatore</td>
								<td class="pubtable_City">Coimbatore</td>
								<td class="pubtable_State">Tamilnadu</td>
								<td class="pubtable_Pin">641011</td>
								<td class="pubtable_Phone">9856478923</td>
								<td class="pubtable_E-mail">infantreader@gmail.com</td>
								<td class="pubtable_ActionSub  titleRemove">
									<a class="PublishModify">Modify</a>
								</td>
								<td class="pubtable_ActionSub linker titleRemove">
									<a>Delete</a>
								</td>
							</tr>  -->
						</tbody>
						<tfoot>
							<tr>
								<td><span>Total Records :</span><span class="total_Records"></span></td>
							</tr>
						</tfoot>
					</table>
				</div>
			</div>
		</div>
	</div>
</div>

<div class="Publishernewmodifypopup">
	<!-- <div class="closePublishPopup"><i class="fa fa-times" aria-hidden="true"></i></div> -->
	
	<div class="PublisherPopupWrapper">
		<div class="searchInputContainer">
			<span class="popup_title">Publisher</span>
		</div>
		<div class="PublisherPopupBody">
			<div class="Publishpop_Inp">
						<div class="PublishDetSubWrapper">
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Code</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_Code" attr-pubid="0">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Name</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_Name">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Address Line1</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_Address1">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Address Line2</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_Address2">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Address Line3</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_Address3">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">City</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_City">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">State</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_State">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Pin Code</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl allowOnly_Numbers publisher_Pin">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Phone</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl allowOnly_Numbers publisher_Phone">
								</div>
							</div>
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">E-Mail</div>
								<div class="PublishDetValue">
									<input type="text" class="textValueControl publisher_Email">
								</div>
							</div>
							
							<div class="PublishDetSubRow">
								<div class="PublishDetLabel">Publisher Status</div>
								<div class="PublishDetValue" id="publisherStatus_Check">
									<input type="radio" class="radioValuecontrol" name="pulisherStatus" id="publisherActive" value="N" checked><span>Active</span>
									<input type="radio" class="radioValuecontrol" name="pulisherStatus" id="publisherInActive" value="Y"><span>In Active</span>
								</div>
							</div>
						</div>
			</div>
		</div>
		<div class="Publisher_footer">
			<button id="save_PublisherDetails">Save</button>
			<button class="publisherpopup_cancel">Cancel</button>
		</div>
	</div>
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
<div class="confirmAlert_container">
	<div class="confirmAlert_wrapper">
		<div class="confirmAlertHeader">
			<span><i class="fa fa-exclamation-triangle"></i></span>
			<span class="confirmAlertHeader_text">Alert</span>
			
			<span class="confirmAlert_container_close confirmAlertClose">
				<i class="fa fa-times" aria-hidden="true"></i>
			</span>
		</div>
		<div class="confirmAlertbody">
		
		</div>
		<div class="confirmAlertfooter">
			<button class="confirmAlertClose" id="removeHTSOnAirDetails">Confirm</button>
			<button class="confirmAlertClose">Cancel</button>
<!-- 			<button class="confirmAlertClose">Close</button> -->
		</div>
	</div>	
</div>
<div class='loading_container'>
	<span>
		<i class="fa fa-cog fa-spin" aria-hidden="true"></i>
	</span>
</div>
<script type="text/javascript">
	
getVendorDetails();

	$(document).on('click','.publisherpopup_cancel',function(){
		$(this).closest('.Publishernewmodifypopup').fadeOut();
	}).on('keydown','.Publishernewmodifypopup',function(e){
		if(e.which == 27){
			$(this).fadeOut();
		}
	}).on('click','.publisher_NewBtn',function(){
		$('.publisher_Code').attr('attr-pubid','0');
		$('.publisher_Code').val('');
		$('.publisher_Name').val('');
		$('.publisher_Address1').val('');
		$('.publisher_Address2').val('');
		$('.publisher_Address3').val('');
		$('.publisher_City').val('');
		$('.publisher_State').val('');
		$('.publisher_Pin').val('');
		$('.publisher_Phone').val('');
		$('.publisher_Email').val('');
		$('.Publishernewmodifypopup').fadeIn();
	});
</script>