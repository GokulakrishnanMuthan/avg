
<div class="modulePage" id='AvgSalesPage' tabindex='0'>
	<div class="navigation_path_container"></div>
	
	<div class="sales_moduleContainer moduleContainer">
		<div class="moduleBody">
			<div class="customerDetailSection">
				<div class='SectionHeader'>Customer Detail</div>
				<div class="customerDetailWrapper">
					<div class="customerDetailSubDiv custContactDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow custDetPhone">
								<div class="customerDetLabel">Phone</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl allowOnly_Numbers" id="customer_Phone">
								</div>
							</div>
							<div class="customerDetSubRow custDetEmail">
								<div class="customerDetLabel">Email</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="customer_Email" autofocus>
								</div>
							</div>
						</div>
					</div>
					
					<div class="customerDetailSubDiv custAddrDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow">
								<div class="customerDetLabel">Name</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="customer_Name">
								</div>
							</div>
							<div class="customerDetSubRow custDetSplitRowWrapper custAddSplitRow">
								<div class="splitDouble custAdderess">
									<div class="customerDetLabel">Address</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="customer_Address">
									</div>
								</div>
								<div class="splitDouble custDetCity">
									<div class="customerDetLabel">City</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="customer_City">
									</div>
								</div>
							</div>
							<div class="customerDetSubRow custDetSplitRowWrapper custAddSplitRow">
								<div class="splitThrice custDetState">
									<div class="customerDetLabel">State</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="customer_State">
									</div>
								</div>
								<div class="splitThrice custDetCountry">
									<div class="customerDetLabel">County</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="customer_Country">
									</div>
								</div>
								<div class="splitThrice custDetPincode">
									<div class="customerDetLabel">Pincode</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl allowOnly_Numbers" id="customer_PinCode">
									</div>
								</div>
							</div>
						</div>
					</div>
					
					<div class="customerDetailSubDiv custDetDateDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow cusDetDate">
								<div class="customerDetLabel">Invoice Date</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl dynamicDatePicker" id="booksSell_Date">
								</div>
							</div>
							<div class="customerDetSubRow cusDetOrdNo">
								<div class="customerDetLabel">Ord. No.</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="booksSell_orderNo">
								</div>
							</div>
							<div class="customerDetSubRow cusDetInvNo">
								<div class="customerDetLabel">Invoice No.</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="booksSell_invoiceNo" readonly>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div class="moduleTableSection">
				<div class="tableWrapper">
					<table class="customTable sales_table" id="salesBillingTable">
						<thead>
							<tr>
								<th class="product_SNo">S.No</th>
								<th class="product_code">Code</th>
								<th class="product_desc">Description <span class="product_search"><i class="fa fa-search" aria-hidden="true"></i></span></th>
								<th class="product_price">Price</th>
								<th class="product_actqty">Avl. Qty</th>
								<th class="product_qty">Ord. Qty</th>
								<th class="product_disc">Disc %</th>
								<th class="product_discPrice">Disc Amt.</th>
								<th class="product_value">Amount</th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td class="product_SNo"><input type="number" class="textValueControl" value="1" disabled></td>
								<td class="product_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="product_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
								<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>
								<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>
								<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
						   </tr>
						   <tr>
						   		<td class="product_SNo"><input type="number" class="textValueControl" value="2" disabled></td>
								<td class="product_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="product_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
								<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>
								<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>
								<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
						   </tr><tr>
						   		<td class="product_SNo"><input type="number" class="textValueControl" value="3" disabled></td>
								<td class="product_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="product_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
								<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>
								<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>
								<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
						   </tr><tr>
						   		<td class="product_SNo"><input type="number" class="textValueControl" value="4" disabled></td>
								<td class="product_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="product_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
								<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>
								<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>
								<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
						   </tr><tr>
						   		<td class="product_SNo"><input type="number" class="textValueControl" value="5" disabled></td>
								<td class="product_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="product_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="product_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="product_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="product_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
								<td class="product_disc"><input type="text" class="textValueControl allowOnly_DotNumbers" maxlength="5"></td>
								<td class="product_discPrice"><input type="text" class="textValueControl allowOnly_DotNumbers"></td>
								<td class="product_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
						   </tr>
						</tbody>
					</table>
				</div>
			</div>
			
			<div class="modulePaymentSection">
				<div class="modulePaymentWrapper">
					<div class="salesPaymentLeft salesPaymentSection">
						<div class="salesPaymentRow payMode">
							<div class="salesPay_label">Payment Mode</div>
							<div class="salesPay_value">
								<select id="paymentMode" class="select_Field">
									<!-- <option value='cash'>Cash</option>
									<option value='card'>Card</option>
									<option value='chequeDD'>Cheque / DD</option> -->
								</select>
							</div>
						</div>
						
						<div class="salesPaymentRow deliveryMode">
							<div class="salesPay_label">Delivery Mode</div>
							<div class="salesPay_value">
								<select id="st_deliveryMode" class="select_Field">
									<!-- <option>Cash With Order</option>
									<option>Cash On Delivery</option> -->
								</select>
							</div>
						</div>
						<div class="PaymentReceiptMode" id="payment_receivedMode">
								<div class="salesPaymentRow">
									<div class="salesPay_label">Receipt No.</div>
									<div class="salesPay_value Rsmall_length">
										<input  type='text' class="textValueControl receipt_number">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Receipt Date</div>
									<div class="salesPay_value Rsmall_length">
										<input  type='text' class="textValueControl  dynamicDatePicker hasDatepickerc receipt_Date">
									</div>
								</div>
						</div>
					
					</div>
					
					<div class="salesPaymentMiddle salesPaymentSection">
						<div class='paymentOptionWrapper'>
							<div class="cardPaymentMode" id='cardPaymentMode'>
								<div class="salesPaymentRow">
									<div class="salesPay_label">Card Holder Name</div>
									<div class="salesPay_value medium_length">
										<input  type='text' class="textValueControl cardHolder_Name">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Card Type</div>
									<div class="salesPay_value medium_length">
										<select id="st_cardType" class="select_Field"></select>
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Last 4 Digits</div>
									<div class="salesPay_value small_length">
										<input  type='text' class="textValueControl cardLast_4Digits allowOnly_Numbers">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Expiry</div>
									<div class="salesPay_value small_length">
										<input  type='text' class="textValueControl cardExpiry_Date allowOnly_Numbers" maxlength="5">
									</div>
								</div>
							</div>
							<div class="cashPaymentMode" id='chequeDDPaymentMode'>
								<div class="salesPaymentRow">
									<div class="salesPay_label">Cheque / DD No.</div>
									<div class="salesPay_value medium_length">
										<input  type='text' class="textValueControl chequeDD_Number">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Bank Name</div>
									<div class="salesPay_value medium_length">
										<input  type='text' class="textValueControl cheque_bankName">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Date</div>
									<div class="salesPay_value small_length">
										<input  type='text' class="textValueControl chequeProceed_Date dynamicDatePickerFuture">
									</div>
								</div>
							</div>
							<div class="cashPaymentMode" id='NEFTPaymentMode'>
								<div class="salesPaymentRow">
									<div class="salesPay_label">NEFT Ref. No.</div>
									<div class="salesPay_value medium_length">
										<input  type='text' class="textValueControl NEFT_RefNumber">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Bank Name</div>
									<div class="salesPay_value medium_length">
										<input  type='text' class="textValueControl NEFT_bankName">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Date</div>
									<div class="salesPay_value small_length">
										<input  type='text' class="textValueControl NEFTProceed_Date dynamicDatePickerFuture">
									</div>
								</div>
							</div>
						</div>
					</div>
					
					<div class="salesPaymentRight salesPaymentSection">
						<div class="salesPaymentRow">
							<div class="salesPay_label">Gross Amount</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl bookPrice_SubTotal" readonly>
							</div>
						</div>
						<div class="salesPaymentRow">
							<div class="salesPay_label">Discount</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl bookPrice_Discount" readonly disabled >
							</div>
						</div>
						<div class="salesPaymentRow">
							<div class="salesPay_label">Pkg & frwd. Charges</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl bookDelivery_Charge allowOnly_DotNumbers" maxlength="6">
							</div>
						</div>
						<!-- <div class="salesPaymentRow">
							<div class="salesPay_label">Tax Amount</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl bookDelivery_TaxAmt allowOnly_Numbers">
							</div>
						</div> -->
						<div class="salesPaymentRow">
							<div class="salesPay_label">Net Amount</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl bookTotal_Amount" readonly>
							</div>
						</div>
					</div>
					
					<div class="salesPayment_addressContainer salesPaymentSection">
						<div class="addr_line1"><input  type='text' class="textValueControl bookShippTo_Name" placeholder="Ship To Name"></div>
						<div class="addr_line3"><input  type='text' class="textValueControl bookShippTo_Address" placeholder="Ship To Address"></div>
						<div class="addr_line2"><input  type='text' class="textValueControl bookShippTo_City" placeholder="Ship To City"><input type='text' class='textValueControl bookShippTo_State' placeholder='Ship To State'></div>
						<div class="addr_line4"><input  type='text' class="textValueControl bookShippTo_Country" placeholder="Ship To Country"><input type='text' class='textValueControl bookShippTo_PinCode allowOnly_Numbers' placeholder='Ship To Pincode'></div>
						<div class="addr_line4"><input  type='text' class="textValueControl allowOnly_Numbers bookShippTo_Phone" placeholder="Ship To Phone"></div>
					</div>
				</div>
				<div class='shippingAddress_confirmation'>
					<span>Shipping Address is same as above mentioned address</span> <input type='checkbox' id="shippingAddressAbove">
					<button id="printSalesInvoiceDetails" style="display:none"><i class="fa fa-print" aria-hidden="true"></i></button>
				</div>
			</div>
		</div>
		<div class="salesbtncontainer">
			<button id="saveBookSellDetails" attr-status="Draft" attr-reporttype='save'>Save</button>
			<button id="saveAndPrintSellDetails" attr-status="Billed" attr-reporttype='pdf'>Confirm & Print</button>
			<button id="saveAndEmailSellDetails" attr-status="Billed" attr-reporttype='email'>Confirm & Email</button>
			<button id="saveAndCloseSellDetails" attr-status="Billed" attr-reporttype='close'>Confirm & Close</button>
			<button id="sendEmail_sellingDetails" attr-reporttype='email'>E-mail</button>
			<button id="printBookSellDetails" attr-reporttype='pdf'>Print</button>
			<button class="cancel_btn" id="avg_cancelbtn">Cancel</button>
			
		</div>
	</div>
</div>

<div class="search_container popupContainer" id="salesProduct_search">
	<div class="closePopup"><i class="fa fa-times" aria-hidden="true"></i></div>
	
	<div class="searchTableWrapper">
		<div class="searchInputContainer">
			<span class="popup_title">Product Search</span>
			<!-- <span>Search : <input type='text' class='searchInput'></span> -->
		</div>
		
		<div class="searchTable">
			<table class="customTable" id="sales_productsearch">
				<thead>
					<tr>
						<th class="tableCheckmarker"><input type='checkbox'></th>
						<th class="search_salesCode">Code<div><input type='text' class="tableMultiFilterSearch_input" data-searchcol="1" id='salesCode_search'></div></th>
						<th class="search_salesOrdQty">Ord. Qty</th>
						<th class="search_salesDesc">Description<div><input type='text' class="tableMultiFilterSearch_input" data-searchcol="3" id='salesDesc_search'></div></th>
						<th class="search_salesPrice">Price<div><input type='text' class="tableMultiFilterSearch_input" data-searchcol="4" id='salesPrice_search'></div></th>
						<th class="search_salesPublisher">Publisher<div><input type='text' class="tableMultiFilterSearch_input" data-searchcol="5" id='salesPublisher_search'></div></th>
					</tr>
				</thead>
				
				<tbody>

				</tbody>
			</table>
		</div>
		
		<div class="searchTable_footer">
			<button class="sales_productSearch_ok">Ok</button>
		</div>
	</div>
</div>

<div class="reorderlevel_container" id="">
	<div class="closereorderPopup"><i class="fa fa-times" aria-hidden="true"></i></div>
	
	<div class="ReorderTableWrapper">
		<div class="ReorderHeaderContainer">
			<span class="popup_title">ReOrder Level</span>
		</div>
		
		<div class="ReorderlevelTable">
			<table class="customTable" id="reorderProductDetails">
				<thead>
					<tr>
						<th class="reorder_salesCode">Code</th>
						<th class="reorder_salesDesc">Description</th>
						<th class="reorder_salesreorderlevel">ReOrder Level</th>
						<th class="search_salesavailablequantity">Available Quantity</th>
						<th class="scroll_width"></th>
					</tr>
				</thead>
				
				<tbody>

				</tbody>
			</table>
		</div>
		
		<div class="ReorderlevelTable_footer">
			<button class="reorderlevelpopup_ok">Ok</button>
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
			<button class="alertClose forFocusSet">Ok</button>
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
$('#sendEmail_sellingDetails').css({'display':'none'});
$('#printBookSellDetails').css({'display':'none'});
$('.salesPayment_addressContainer').css({'display':'none'});
$('#payment_receivedMode').css({'display':'none'});
// $('#printBookSellDetails').css({"cursor": "not-allowed"});
var d = new Date();
var month = d.getMonth()+1;
var day = d.getDate();
var output =  (month<10 ? '0' : '') + month + '/' + (day<10 ? '0' : '') + day + '/' +d.getFullYear();
$('#booksSell_Date').val(output); 

getStoreCompanyDetails();

/* $(document).on('click','.closereorderPopup',function(){
	$(this).closest('.reorderlevel_container').fadeOut();
}).on('keydown','.reorderlevel_container',function(e){
	if(e.which == 27){
		$(this).fadeOut();
	}
}).on('click','.product_search',function(){
	$('.reorderlevel_container').css({'display':'block'});
}); */
</script>