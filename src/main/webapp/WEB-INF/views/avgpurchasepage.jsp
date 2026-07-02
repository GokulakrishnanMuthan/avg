
<div class="modulePage" id='AvgPurchasePage' tabindex='0'>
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
									<select class="selectValueControl" id="purchase_VenderName" attr-purchaseid="0" attr-invoiceNumber=""></select>
								</div>
							</div>
							<div class="customerDetSubRow">
								<div class="customerDetLabel">Address</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="purchase_VenderAddress" disabled>
								</div>
							</div>
							
							<div class="customerDetSubRow custDetSplitRowWrapper">
								<div class="splitThrice custDetCity">
									<div class="customerDetLabel">City</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="purchase_VenderCity" disabled>
									</div>
								</div>
								<div class="splitThrice custDetState">
									<div class="customerDetLabel">State</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl" id="purchase_VenderState" disabled>
									</div>
								</div>
								<div class="splitThrice custDetPincode">
									<div class="customerDetLabel">Pincode</div>
									<div class="customerDetValue">
										<input type="text" class="textValueControl allowOnly_Numbers" id="purchase_VenderPinCode" disabled>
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
									<input type="text" class="textValueControl allowOnly_Numbers" id="purchase_VenderPhone" disabled>
								</div>
							</div>
							<div class="customerDetSubRow custDetEmail">
								<div class="customerDetLabel">Email</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl" id="purchase_VenderEmail" disabled>
								</div>
							</div>
						</div>
					</div>
					
					<div class="customerDetailSubDiv custDetDateDiv">
						<div class="customerDetSubWrapper">
							<div class="customerDetSubRow cusDetDate">
								<div class="customerDetLabel">Date</div>
								<div class="customerDetValue">
									<input type="text" class="textValueControl dynamicDatePicker" id="purchase_Date">
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div class="moduleTableSection">
				<div class="tableWrapper">
					<table class="customTable purchase_table" id="purchaseBillingTable">
						<thead>
							<tr>
								<th class="purproduct_SNo">S.No</th>
								<th class="purproduct_code">Code</th>
								<th class="purproduct_desc">Description <span class="product_search"><i class="fa fa-search" aria-hidden="true"></i></span></th>
								<th class="purproduct_price">Cost Price</th>
								<th class="purproduct_actqty">Avl. Qty</th>
								<th class="purproduct_qty">Ord. Qty</th>
								<th class="purproduct_recqty">Recv. Qty</th>
								<th class="purproduct_value">Amount</th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td class="purproduct_SNo"><input type="text" class="textValueControl" value="1" disabled></td>
								<td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="purproduct_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers" ></td>
				<!-- //				<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers"></td> -->
								<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
							</tr>
							
							<tr>
								<td class="purproduct_SNo"><input type="text" class="textValueControl" value="2" disabled></td>
								<td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="purproduct_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
				<!-- //				<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers"></td> -->
								<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
							</tr>
							
							<tr>
								<td class="purproduct_SNo"><input type="text" class="textValueControl" value="3" disabled></td>
								<td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="purproduct_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
				<!-- //				<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers"></td> -->
								<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
							</tr>
							
							<tr>
								<td class="purproduct_SNo"><input type="text" class="textValueControl" value="4" disabled></td>
								<td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="purproduct_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
				<!-- //				<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers"></td> -->
								<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
							</tr>
							
							<tr>
								<td class="purproduct_SNo"><input type="text" class="textValueControl" value="5" disabled></td>
								<td class="purproduct_code"><input type="text" class="textValueControl" attr-maxdisc="" attr-productid="" value=""></td>
								<td class="purproduct_desc"><input type="text" class="textValueControl" readonly=""></td>
								<td class="purproduct_price"><input type="text" class="textValueControl allowOnly_DotNumbers" value="" readonly></td>
								<td class="purproduct_actqty"><input type="text" class="textValueControl allowOnly_Numbers" attr-orgqty="" value="" readonly></td>
								<td class="purproduct_qty"><input type="text" class="textValueControl allowOnly_Numbers"></td>
				<!-- //				<td class="purproduct_recqty"><input type="text" class="textValueControl allowOnly_Numbers"></td> -->
								<td class="purproduct_value"><input type="text" class="textValueControl allowOnly_DotNumbers" readonly></td>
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
								<select id="purchasePaymentMode" class="select_Field">
									<!-- <option value='cash'>Cash</option>
									<option value='card'>Card</option>
									<option value='chequeDD'>Cheque / DD</option> -->
								</select>
							</div>
						</div>
					</div>
					
					<div class="salesPaymentMiddle salesPaymentSection">
							<button id="printPurchaseInvoiceDetails" style="display:none"><i class="fa fa-print" aria-hidden="true"></i></button>
						<div class='paymentOptionWrapper'>
							<div class="cardPaymentMode" id='cardPaymentMode_purchase'>
								<div class="salesPaymentRow">
									<div class="salesPay_label">Card Holder Name</div>
									<div class="salesPay_value medium_length">
										<input  type='text' class="textValueControl cardHolder_Name">
									</div>
								</div>
								
								<div class="salesPaymentRow">
									<div class="salesPay_label">Card Type</div>
									<div class="salesPay_value medium_length">
										<select id="purchase_cardType" class="select_Field"></select>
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
							<div class="cashPaymentMode" id='chequeDDPaymentMode_purchase'>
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
							<div class="cashPaymentMode" id='NEFTPaymentMode_purchase'>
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
							<div class="salesPay_label">Total Amount</div>
							<div class="salesPay_value">
								<input  type='text' class="textValueControl purchaseNet_Amount" disabled>
							</div>
						</div>
					</div>
					
					<div class="aprovemsgDiv">
						<div class="apprheader_div" title="Purchase Order Status">Purchase Order Status :</div>
						<div class="apprheader_Subdiv" id="purchaseOrderStatus"></div>
					</div>
				</div>
			</div>
		</div>
		<div class="salesbtncontainer">
			<button id="save_purchaseDetails" attr-status="Prepared">Save</button>
			<button class="cancel_btn purchaseInvoiceNew" id="avg_cancelbtn">Cancel</button>
			<button id="BookpurchaseDetailsmailprint" class="purchaseInvoicePrint" attr-reptype="pdf">Print</button>
			<button id="BookpurchaseDetailsmailprint" class="purchaseInvoiceEmail" attr-reptype="email">E-Mail</button>
		</div>
	</div>
</div>

<div class="search_container popupContainer" id="purchaseProduct_search">
	<div class="closePopup"><i class="fa fa-times" aria-hidden="true"></i></div>
	
	<div class="searchTableWrapper">
		<div class="searchInputContainer">
			<span class="popup_title">Product Search</span>
			<!-- <span>Search : <input type='text' class='searchInput'></span> -->
		</div>
		
		<div class="searchTable">
			<table class="customTable" id="purchase_productsearch">
				<thead>
					<tr>
						<th class="tableCheckmarker"><input type='checkbox'></th>
						<th class="search_salesCode">Code<div><input type='text' class="tableMultiFilterSearch_input salesCode_search" data-searchCol="1" id='avgPurcCode'></div></th>
						<th class="search_salesDesc">Description<div><input type='text' class="tableMultiFilterSearch_input salesDesc_search" data-searchCol="2" id='avgPurcDesc'></div></th>
						<!-- <th class="search_salesPublisher">Publisher<div><input type='text' class="tableMultiFilterSearch_input salesPublisher_search" data-searchCol="4" id='avgPurcPubl'></div></th> -->
						<th class="search_salesPublisher">Publisher</th>
					</tr>
				</thead>
				
				<tbody>

				</tbody>
			</table>
		</div>
		
		<div class="searchTable_footer">
			<button class="purchase_productSearch_ok">Ok</button>
		</div>
	</div>
</div>

<div class="receivedQty_container" id="">
	<div class="closeReceQtyPopup"><i class="fa fa-times" aria-hidden="true"></i></div>
	
	<div class="ReceQtyPopupWrapper">
		<div class="ReceQtyPopupBody">
			<div class="ReceQtypop_Inp">
						<div class="ReceQtyDetSubWrapper">
							<div class="ReceQtyDetSubRow">
								<div class="ReceQtyDetLabel">Ord.Qty</div>
								<div class="ReceQtyDetValue">
									<input type="text" class="textValueControl updateOrderQty">
								</div>
							</div>
							<div class="ReceQtyDetSubRow">
								<div class="ReceQtyDetLabel">Recv.Qty</div>
								<div class="ReceQtyDetValue">
									<input type="text" class="textValueControl updateReceivingQty allowOnly_Numbers">
								</div>
							</div>
							<div class="ReceQtyDetSubRow">
								<div class="ReceQtyDetLabel">Date</div>
								<div class="ReceQtyDetValue">
									<input type="text" class="textValueControl updateQtyReceivingDate dynamicDatePicker">
								</div>
							</div>
						</div>
			</div>
		</div>
		<div class="ReceQty_footer">
			<button class="ReceQtypopup_save">Ok</button>
			<button class="ReceQtypopup_cancel">Cancel</button>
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
			<button class="alertClose setFocusPurchase">Ok</button>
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
$('.purchaseInvoicePrint').css({'display':'none'});
$('.purchaseInvoiceEmail').css({'display':'none'});
$('.purproduct_recqty').css({'display':'none'});
var d = new Date();
var month = d.getMonth()+1;
var day = d.getDate();
var output =  (month<10 ? '0' : '') + month + '/' + (day<10 ? '0' : '') + day + '/' +d.getFullYear();
$('#purchase_Date').val(output); 

getPurchaseDetails();

</script>