<div class="modulePage" id='AvgInventorytableviewPage'>
	<div class="navigation_path_container"></div>
	
	<div class="sales_moduleContainer moduleContainer">
		<div class="moduleBody">
			<div class="InventoryViewNewBtnSection">
				<button class="buttonPageChanger" data-page='avginventorypage'>New</button>
			</div>
			<div class="InventoryViewTableSection">
				<div class="tableWrapper Inventorypageviewwrapper">
					<table class="customTable Inv_viewtable" id="loadInventoryDetails">
						<thead>
							<tr>
								<th class="inv_viewTab_Itmcode">Item Code
									<div><input type="text" class="tableMultiFilterSearch_input" data-searchcol="0" id="inventoryDet_code"></div>
								</th>
								<th class="inv_viewTab_code">ISBN
									<div><input type="text" class="tableMultiFilterSearch_input" data-searchcol="1" id="inventoryISbn_code"></div>
								</th>
								<th class="inv_viewTab_desc">Description
									<div><input type="text" class="tableMultiFilterSearch_input" data-searchcol="2" id="inventoryDet_Desc"></div>
								</th>
								<th class="inv_viewTab_publish">Published By
									<div><input type="text" class="tableMultiFilterSearch_input" data-searchcol="3" id="inventoryDet_publBy"></div>
								</th>
								<th class="inv_viewTab_sellprice">Sell Price</th>
								<th class="inv_viewTab_avlQty">Available Qty</th>
								<th class="inventory_view"></th>
								<th class="scroll_width"></th>
							</tr>
						</thead>
						<tbody>
							<!-- <tr>
								<td class="inv_viewTab_code">asdas</td>
								<td class="inv_viewTab_desc">dsds</td>
								<td class="inv_viewTab_publish">ddds</td>
								<td class="inv_viewTab_sellprice">fdf</td>
								<td class="inv_viewTab_avlQty">343</td>
								<td class="inventory_view"><a class="linkPageChanger" data-page='avginventorypage'>View</a></td>
							</tr> -->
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
<div class='loading_container'>
	<span>
		<i class="fa fa-cog fa-spin" aria-hidden="true"></i>
	</span>
</div>
<script type="text/javascript">
	getInventoryDetails();
</script>