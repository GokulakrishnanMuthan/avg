<div class="modulePage" id='salesRegister'>
	<div class="navigation_path_container"></div>
	
	<div class="salesRegisterDate">
		<div class="salesRegisterDateDiv">
			<div class="salesRegDateLabel">From Date</div>
			<div class="salesRegDateValue">
				<input type='text' class="dynamicDatePicker salesRegisterFromDate">
			</div>
		</div>
		<div class="salesRegisterDateDiv">
			<div class="salesRegDateLabel">To Date</div>
			<div class="salesRegDateValue">
				<input type='text' class="dynamicDatePicker salesRegisterToDate">
			</div>
		</div>
		<button id="salesRegisterReportView">Go</button>
	</div>
	
	<div class="moduleContainer salesRegisterModuleContainer">
		<div class="moduleBody">
			<div class="salesRegisterViewTableSection">
				<div class="tableWrapper salesRegisterviewwrapper">
					<table class="customTable salesRegister_viewtable" id="salesRegisterDetails">
						<thead>
							<tr>
								<th class="salesReg_invDate">Invoice Date
								</th>
								<th class="salesReg_invNo">Invoice No.
								</th>
								<th class="salesReg_payMode">Payment Mode
								</th>
								<th class="salesReg_payRef">Payment Ref. No.
								</th>
								<th class="salesReg_ttl_amt">Total Amt 
								</th>
								<th class="salesReg_Pkg_Fwd">Pkg & Fwd</th>
								<th class="salesReg_books">Books</th>
								<th class="salesReg_photos">Photos</th>
								<th class="salesReg_cds">CD's</th>
								<th class="salesReg_beeds">Beeds</th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<!-- <tr>
								<td class="salesReg_invDate">asdasdasd</td>
								<td class="salesReg_invNo">asdasda</td>
								<td class="salesReg_payMode">asdasdasd</td>
								<td class="salesReg_payRef">asdasdas</td>
								<td class="salesReg_ttl_amt">asdasd</td>
								<td class="salesReg_Pkg_Fwd">asdasda</td>
								<td class="salesReg_books">dsfsdf</td>
								<td class="salesReg_photos">sdfsdfs</td>
								<td class="salesReg_cds">sdfsdfsd</td>
								<td class="salesReg_beeds">dfsdfsd</td>
							</tr>
							<tr>
								<td class="salesReg_invDate">asdasdasd</td>
								<td class="salesReg_invNo">asdasda</td>
								<td class="salesReg_payMode">asdasdasd</td>
								<td class="salesReg_payRef">asdasdas</td>
								<td class="salesReg_ttl_amt">asdasd</td>
								<td class="salesReg_Pkg_Fwd">asdasda</td>
								<td class="salesReg_books">dsfsdf</td>
								<td class="salesReg_photos">sdfsdfs</td>
								<td class="salesReg_cds">sdfsdfsd</td>
								<td class="salesReg_beeds">dfsdfsd</td>
							</tr>
							<tr>
								<td class="salesReg_invDate">asdasdasd</td>
								<td class="salesReg_invNo">asdasda</td>
								<td class="salesReg_payMode">asdasdasd</td>
								<td class="salesReg_payRef">asdasdas</td>
								<td class="salesReg_ttl_amt">asdasd</td>
								<td class="salesReg_Pkg_Fwd">asdasda</td>
								<td class="salesReg_books">dsfsdf</td>
								<td class="salesReg_photos">sdfsdfs</td>
								<td class="salesReg_cds">sdfsdfsd</td>
								<td class="salesReg_beeds">dfsdfsd</td>
							</tr> -->
						</tbody>
						<tfoot>
							<tr>
								<td class="titleRemove">
									<div>
										<button id="printSalesRegisterDetails"><i class="fa fa-print" aria-hidden="true"></i></button>
										<button id="excelSalesRegisterDetails"><i class="fa fa-file-text-o" aria-hidden="true"></i></button>
									</div>
								</td>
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
<div class='loading_container'>
	<span>
		<i class="fa fa-cog fa-spin" aria-hidden="true"></i>
	</span>
</div>
<div id="tiggerExcelFile" style="display:none">
	<a id="tiggerExcelFileAngerTag" href="" ></a>
</div>
<script type="text/javascript">
	$('#printSalesRegisterDetails').attr('disabled',true);
	$('#printSalesRegisterDetails').css({"cursor": "not-allowed"});
	$('#excelSalesRegisterDetails').attr('disabled',true);
	$('#excelSalesRegisterDetails').css({"cursor": "not-allowed"});
</script>