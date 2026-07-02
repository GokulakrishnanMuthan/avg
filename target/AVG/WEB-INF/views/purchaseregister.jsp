<div class="modulePage" id='purchaseRegister'>
	<div class="navigation_path_container"></div>
	
	<div class="salesRegisterDate">
		<div class="salesRegisterDateDiv">
			<div class="salesRegDateLabel">From Date</div>
			<div class="salesRegDateValue">
				<input type='text' class="dynamicDatePicker purchaseRegisterFromDate">
			</div>
		</div>
		<div class="salesRegisterDateDiv">
			<div class="salesRegDateLabel">To Date</div>
			<div class="salesRegDateValue">
				<input type='text' class="dynamicDatePicker purchaseRegisterToDate">
			</div>
		</div>
		<button id="purchaseRegisterReportView">Go</button>
	</div>
	
	<div class="moduleContainer salesRegisterModuleContainer">
		<div class="moduleBody">
			<div class="purchaseRegisterViewTableSection">
				<div class="tableWrapper purchaseRegisterviewwrapper">
					<table class="customTable purchaseRegister_viewtable" id="purchaseRegisterDetails">
						<thead>
							<tr>
								<th class="purchReg_ordDate">Order Date</th>
								<th class="purchReg_ordNo">Order No.</th>
								<th class="purchReg_payMode">Payment Mode</th>
								<th class="purchReg_payRef">Payment Ref. No.</th>
								<th class="purchReg_ttl_amt">Total Amt </th>
								<th class="purchReg_books">Books</th>
								<th class="purchReg_photos">Photos</th>
								<th class="purchReg_cds">CD's</th>
								<th class="purchReg_beeds">Beeds</th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
<!-- 							 <tr> -->
<!-- 								<td class="purchReg_ordDate">13/04/2019</td> -->
<!-- 								<td class="purchReg_ordNo">AVG/2019-20/00001</td> -->
<!-- 								<td class="purchReg_payMode">cash</td> -->
<!-- 								<td class="purchReg_payRef"></td> -->
<!-- 								<td class="purchReg_ttl_amt">320</td> -->
<!-- 								<td class="purchReg_books">320</td> -->
<!-- 								<td class="purchReg_photos">0</td> -->
<!-- 								<td class="purchReg_cds">0</td> -->
<!-- 								<td class="purchReg_beeds">0</td> -->
<!-- 							</tr> -->
<!-- 							<tr> -->
<!-- 								<td class="purchReg_ordDate">16/04/2019</td> -->
<!-- 								<td class="purchReg_ordNo">AVG/2019-20/00002</td> -->
<!-- 								<td class="purchReg_payMode">cheque/DD</td> -->
<!-- 								<td class="purchReg_payRef">85247985</td> -->
<!-- 								<td class="purchReg_ttl_amt">19000</td> -->
<!-- 								<td class="purchReg_books">0</td> -->
<!-- 								<td class="purchReg_photos">19000</td> -->
<!-- 								<td class="purchReg_cds">0</td> -->
<!-- 								<td class="purchReg_beeds">0</td> -->
<!-- 							</tr> -->
<!-- 							<tr> -->
<!-- 								<td class="purchReg_ordDate">16/04/2019</td> -->
<!-- 								<td class="purchReg_ordNo">AVG/2019-20/00003</td> -->
<!-- 								<td class="purchReg_payMode">NEFT</td> -->
<!-- 								<td class="purchReg_payRef">665461532</td> -->
<!-- 								<td class="purchReg_ttl_amt">302.1</td> -->
<!-- 								<td class="purchReg_books">302.1</td> -->
<!-- 								<td class="purchReg_photos">0</td> -->
<!-- 								<td class="purchReg_cds">0</td> -->
<!-- 								<td class="purchReg_beeds">0</td> -->
<!-- 							</tr>  -->
						</tbody>
						<tfoot>
							<tr>
								<td class="titleRemove">
									<div>
										<button id="printPurchaseRegisterDetails"><i class="fa fa-print" aria-hidden="true"></i></button>
										<button id="excelPurchaseRegisterDetails"><i class="fa fa-file-text-o" aria-hidden="true"></i></button>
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
	<a id="tiggerPurchaseExcelFileAngerTag" href="" ></a>
</div>
<script type="text/javascript">
	$('#printPurchaseRegisterDetails').attr('disabled',true);
	$('#printPurchaseRegisterDetails').css({"cursor": "not-allowed"});
	$('#excelPurchaseRegisterDetails').attr('disabled',true);
	$('#excelPurchaseRegisterDetails').css({"cursor": "not-allowed"});
</script>	