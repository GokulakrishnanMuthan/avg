<div class="modulePage" id='AvgPurchaseapprovedview
Page' tabindex='0'>
	<div class="navigation_path_container"></div>
	
	<div class="sales_moduleContainer moduleContainer">
		<div class="moduleBody">
			<div class="customerDetailSection">
				<div class='SectionHeader'>Vendor Detail</div>
				<div class="customerDetailWrapper">
					
					<div class="customerDetailSubDiv custAddrDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow">
								<div class="customerDetLabel">Vendor Name</div>
								<div class="customerDetValue">
									<select class="selectValueControl" id="purchaseApp_VenderName"></select>
								</div>
							</div>
							<div class="customerDetSubRow">
								<div class="customerDetLabel">Address</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="purchaseApp_VenderAddress" disabled>
								</div>
							</div>
							
							<div class="customerDetSubRow custDetSplitRowWrapper">
								<div class="splitThrice custDetCity">
									<div class="customerDetLabel">City</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="purchaseApp_VenderCity" disabled>
									</div>
								</div>
								<div class="splitThrice custDetState">
									<div class="customerDetLabel">State</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="purchaseApp_VenderState" disabled>
									</div>
								</div>
								<div class="splitThrice custDetPincode">
									<div class="customerDetLabel">Pincode</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl allowOnly_Numbers"  id="purchaseApp_VenderPinCode" disabled>
									</div>
								</div>
							</div>
						</div>
					</div>
					
					<div class="customerDetailSubDiv custContactDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow custDetPhone">
								<div class="customerDetLabel">Phone</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl allowOnly_Numbers" id="purchaseApp_VenderPhone" disabled>
								</div>
							</div>
							<div class="customerDetSubRow custDetEmail">
								<div class="customerDetLabel">Email</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl"  id="purchaseApp_VenderEmail" disabled>
								</div>
							</div>
						</div>
					</div>
					
					<div class="customerDetailSubDiv custDetDateDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow cusDetDate">
								<div class="customerDetLabel">Date</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl dynamicDatePicker" id="purchaseApp_Date">
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div class="moduleTableSection">
				<div class="tableWrapper">
					<table class="customTable purchaseapprovedview_table" id="purchaseApproved_tableView">
						<thead>
							<tr>
								<th class="apprproduct_SNo">S.No</th>
								<th class="apprproduct_code">Code</th>
								<th class="apprproduct_desc">Description</th>
								<th class="apprproduct_price">Cost Price</th>
								<th class="apprproduct_avlqty">Avl. Qty</th>
								<th class="apprproduct_ordqty">Ord. Qty</th>
								<th class="apprproduct_value">Amount</th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
						
							<!-- <tr>
								<td class="apprproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="apprproduct_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="apprproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="apprproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="apprproduct_value"><input type="text" class="textValueControl allowOnly_Numbers"></td>
								<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
							</tr> -->
							
						</tbody>
					</table>
				</div>
			</div>
			
			<div class="modulePaymentSection">
				<div class="modulePaymentWrapper">
					<div class="purchApprovedLeft">
						<div class="approvedpurtRow purApproved">
							<div class="purchappr_label">Approve :</div>
							<div class="purchappr_value" id="purchaseAppStatus_Check">
									<input type="radio" name="radio" class="radioValuecontrol" id="apprved" value="Approved"><span class="radioname">Yes</span>
									<input type="radio"  name="radio" class="radioValuecontrol" id="notapprved" value="Not Approved"><span class="radioname">No</span>
									<div class="purchappr_value showhide">
										<select class="textValueControl" id="purchaseRejectResons"></select>
									</div>
							</div>
						</div>
					</div>			
					<div class="salesPaymentRight salesPaymentSection">
						<div class="salesPaymentRow">
							<div class="salesPay_label">Total Amount</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl purchaseAppView_Amount" disabled>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="purpapprovedbtnContainer">
			<button id="purchaseProductApproved">Save</button>
			<button class="cancel_btn">Cancel</button>
			<!-- <button class="approvedchaseDetailsmailprint">Print</button>
			<button class="approvedchaseDetailsmailprint">E-Mail</button> -->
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
$('#purchaseProductApproved').attr('disabled');
$('#purchaseProductApproved').css({"cursor": "not-allowed"});
$(document).on('click','input[type=radio]',function(){
  	if (this.id == "notapprved") {
        $(".showhide").css({'display':'inline-block'});
    } else if(this.id == "apprved") {
        $(".showhide").css({'display':'none'});
    } 
    $('#purchaseProductApproved').removeAttr('disabled');
    $('#purchaseProductApproved').css({"cursor": "pointer"});
});
getPurchaseAppVenDetails();
</script>