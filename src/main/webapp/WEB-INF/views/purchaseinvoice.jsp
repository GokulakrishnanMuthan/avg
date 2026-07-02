<div class="modulePage" id='purchaseInvoice'>
	<div class="navigation_path_container"></div>
	
	<div class="moduleContainer">
		<div class="moduleBody">
			<div class="purchaseNewBtnSection">
				<button class="buttonPageChanger" data-page='avgpurchasepage'>New</button>
			</div>
			<div class="purchaseViewTableSection">
				<div class="tableWrapper purchasepageviewwrapper">
					<table class="customTable purchase_viewtable" id="purchaseBillingViewTable">
						<thead>
							<tr>
								<th class="purinvoice_num">Order No
								<div><input type="text" class="tableMultiFilterSearch_input" data-searchcol="0" id="purchaseDet_code"></div>
								</th>
								<th class="purinvoice_date">Date</th>
								<th class="purinvoice_custname">Vendor Name
								<div><input type="text" class="tableMultiFilterSearch_input" data-searchcol="2" id="purchaseDet_venderName"></div>
								</th>
								<th class="purinvoice_value">Amount</th>
								<th class="purinvoice_status">Status</th>
								<th colspan="2" class="purinvoice_view"></th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<!--  <tr>
								<td class="purinvoice_num">235897</td>
								<td class="purinvoice_date">29/03/2019</td>
								<td class="purinvoice_custname">Siva Samy</td>
								<td class="purinvoice_value">Rs.839.25</td>
								<td class="purinvoice_view linker titleRemove"><a class="" data-page='avgpurchasepage'>Modify</a></td>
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
</div>	

<script type="text/javascript">
getPurchaseProductDetails();
</script>
