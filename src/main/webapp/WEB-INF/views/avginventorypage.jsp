<div class="modulePage" id='AvgInventorytableviewPage'>
	<div class="navigation_path_container"></div>
	
	<div class="sales_moduleContainer">
		<div class="moduleBody">
			<div class="inventoryForm_header">Inventory</div>
			<div class="inventoryFormWrapper">
				<!-- <div class="inventory_row">
					<div class="inventoryForm_subDivs inventory_mediumDiv">
						<div class="inventoryForm_label">Company Name</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_companyName" >
						</div>
					</div>
					<div class="inventoryForm_subDivs inventory_mediumDiv">
						<div class="inventoryForm_label">Item Code</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemCode">
						</div>
					</div>
				</div> -->
				
				<div class="inventory_row">
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Item Code</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemCode">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">ISBN</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_ISBNCode" attr-itemcode="0">
						</div>
					</div>
					<div class="inventoryForm_subDivs inventory_smallDiv">
						<div class="inventoryForm_label">Active</div>
						<div class="inventoryForm_value">
							<select  class="textValueControl inventory_active">
								<option value="Y">YES</option>
  								<option value="N">NO</option>
							</select>
						</div>
					</div>
				</div>
				
				<div class="inventory_row">
					<div class="inventoryForm_subDivs enterRouting inventory_largeDiv">
						<div class="inventoryForm_label">Description</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_desc">
						</div>
					</div>
				</div>
				
				<div class="inventory_row">
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">UOM</div>
						<div class="inventoryForm_value">
							<select  class="textValueControl inventory_UOMCode"></select>
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Type</div>
						<div class="inventoryForm_value">
							<select  class="textValueControl inventory_itemType"></select>
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Category</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_subCategory">
						</div>
					</div>					
				</div>
				
				<div class="inventory_row">
					<!-- <div class="inventoryForm_subDivs inventory_smallDiv">
						<div class="inventoryForm_label">Item Published By</div>
						<div class="inventoryForm_value">
							<select id="inventory_puplishedBy"></select>
						</div>
					</div> -->
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Publisher</div>
						<div class="inventoryForm_value">
							<select type='text' class="textValueControl" id="inventory_puplishedBy"></select>
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Author</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_author">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Language</div>
						<div class="inventoryForm_value">
<!-- 							<select type='text' class="textValueControl" id="itemLanguage"></select> -->
							<div class="customDD_wrapper">
								<div class="module_row_valueController">
									<input type="text" class="customSelect_field valueControl" id="inven_lang">
									<div class="customDropDown_container">
										<ul id="inventory_language">
											<!-- <li>12</li>
			 								<li>13</li>
											<li>14</li>
			 								<li>15</li> -->
										</ul>
									</div>
									<span class="customDD_icon">
										<i class="fa fa-search" aria-hidden="true"></i>
									</span>
								</div>
							</div>
						</div>
					</div>
				</div>
				
				<div class="inventory_row">
					<!-- <div class="inventoryForm_subDivs inventory_smallDiv">
						<div class="inventoryForm_label">Item Edition Number</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemEditionNo">
						</div>
					</div>
					<div class="inventoryForm_subDivs inventory_smallDiv">
						<div class="inventoryForm_label">Item Price Batch</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemPriceBatch">
						</div>
					</div> -->
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Cost Price</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemCostPrice allowOnly_DotNumbers">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Sell Price</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemSellPrice allowOnly_DotNumbers">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Available Quantity</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemAvailablelQty allowOnly_Numbers">
						</div>
					</div>
				</div>
				
				<div class="inventory_row">
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Storage Location</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemStorageLoca">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Reorder Level</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemReorderLevel allowOnly_Numbers">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Max Discount %</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemMaxDisPerc allowOnly_DotNumbers" maxlength="5">
						</div>
					</div>
				</div>
				
				<div class="inventory_row">
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Min. Order Quantity</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemMinOrder">
						</div>
					</div>
					<div class="inventoryForm_subDivs enterRouting inventory_smallDiv">
						<div class="inventoryForm_label">Max. Order Quantity</div>
						<div class="inventoryForm_value">
							<input type='text' class="textValueControl inventory_itemMaxOrder">
						</div>
					</div>
				</div>
				
				<!-- <div class="salesbtncontainer">
					<button id="saveBookSellDetails">Save</button>
				</div> -->
			</div>
		</div>
		<div class="moduleFooterContainer">
			<button id="saveInventoryDetails">Save</button>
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
<!-- 			<button class="confirmAlertClose">Close</button> -->
		</div>
	</div>	
</div>
<script type="text/javascript">
	getPublisherDetails();
/* 	$(document).on('change keyup blur','.allowOnly_DotNumbers',function(){
		if (1 < $(this).val().match(/\./g).length) {
			$(this).val().slice(0,-1);
		}
	}); */
</script>