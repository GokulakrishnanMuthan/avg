<div class="modulePage" id='AvgPublisherModifyPage'>
	<div class="navigation_path_container"></div>
	
	<div class="sales_moduleContainer">
		<div class="moduleBody">
			<div class="avgModifyForm_header">Publisher</div>
			<div class="avgModifyFormWrapper">
				<div class="avgFormModify_row">
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Publisher Code</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_Code" attr-pubid="0">
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Name</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_Name" >
						</div>
					</div>
					<div class="avgForm_subDivs avgForm_smallDiv">
						<div class="avgForm_label">Publisher Status</div>
						<div class="avgForm_value">
							<select  class="textValueControl publisher_status">
								<option value="N">Active</option>
  								<option value="Y">InActive</option>
							</select>
						</div>
					</div>
				</div>
				<div class="avgFormModify_row">
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Address Line1</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_Address1" >
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Address Line2</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_Address2" >
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Address Line3</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_Address3">
						</div>
					</div>					
				</div>
				
				<div class="avgFormModify_row">
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">City</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_City" >
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">State</div>
						<div class="avgForm_value">
							<input class="textValueControl publisher_State">
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Pin Code</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl allowOnly_Numbers publisher_Pin" >
						</div>
					</div>
				</div>
				
				<div class="avgFormModify_row">
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Phone</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl allowOnly_Numbers publisher_Phone">
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">E-Mail</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_Email">
						</div>
					</div>
					<div class="avgForm_subDivs enterRouting avgForm_smallDiv">
						<div class="avgForm_label">Contact Pers.Name</div>
						<div class="avgForm_value">
							<input type='text' class="textValueControl publisher_contactPerson">
						</div>
					</div>
				</div>
				<div class="avgFormModify_row paymentrelDiv">
					<fieldset>
					    <legend>Payments Related</legend>
					    
					    <div class="avgForm_subDivs enterRouting avgLegend_smallDiv">
						    <div class="avgForm_label">IFSC Code </div>
							<div class="avgForm_value">
								<input type='text' class="textValueControl payments_IFSCCode">
							</div>
						</div>
						
						<div class="avgForm_subDivs enterRouting avgLegend_smallDiv">
						    <div class="avgForm_label">Beneficiary Name </div>
							<div class="avgForm_value">
								<input type='text' class="textValueControl payments_beneficiaryName">
							</div>
						</div>
						
						<div class="avgForm_subDivs enterRouting avgLegend_smallDiv">
						    <div class="avgForm_label">Account Number </div>
							<div class="avgForm_value">
								<input type='text' class="textValueControl payments_AccNumber">
							</div>
						</div>
						
						<div class="avgForm_subDivs enterRouting avgLegend_smallDiv">
						    <div class="avgForm_label">Bank Name </div>
							<div class="avgForm_value">
								<input type='text' class="textValueControl payments_bankName">
							</div>
						</div>
						
						<div class="avgForm_subDivs enterRouting avgLegend_smallDiv">
						    <div class="avgForm_label">Cheques Payable To </div>
							<div class="avgForm_value">
								<input type='text' class="textValueControl payments_chequesPayable">
							</div>
						</div>
						
					</fieldset>
				</div>
			</div>
		</div>
		<div class="moduleFooterContainer">
			<button id="save_PublisherDetails">Save</button>
			<button class="cancel_btn">Cancel</button>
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
		</div>
	</div>	
</div>
<script type="text/javascript">
	
</script>