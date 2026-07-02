<div class="modulePage" id='AvgSalestableviewPage'>
	<div class="navigation_path_container"></div>
	
	<div class="sales_moduleContainer moduleContainer">
		<div class="moduleBody">
			<div class="salesViewNewBtnSection">
				<button class="buttonPageChanger" data-page='avgsalespage'>New</button>
			</div>
			<div class="salesViewTableSection">
				<div class="tableWrapper salespageviewwrapper">
					<table class="customTable sales_viewtable" id="salesBillingViewTable">
						<thead>
							<tr>
								<th class="invoice_num">Invoice No</th>
								<th class="invoice_date">Date</th>
								<th class="invoice_custname">Customer Name</th>
								<th class="invoice_value">Invoice Value</th>
								<th class="invoice_status">Status</th>
								<th colspan="2" class="invoice_view"></th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<!-- <tr>
								<td class="invoice_num">235897</td>
								<td class="invoice_date">29/03/2019</td>
								<td class="invoice_custname">Siva Samy</td>
								<td class="invoice_value">Rs.839.25</td>
								<td class="invoice_view"><a class="menuPageChanger" data-page='avgsalespage'>View</a></td>
							</tr> -->
						</tbody>
						<tfoot>
							<tr>
								<td><span>Total Records:</span><span></span></td>
							</tr>
						</tfoot>
					</table>
				</div>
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
<script type="text/javascript">
getSalesDetails();
</script>