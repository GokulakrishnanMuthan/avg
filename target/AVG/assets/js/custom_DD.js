$(document).ready(function(){
	var hoveringLi_value ="";

	$(document).on('click',function(event){
		var target = event.target;
		
		if($(target).is(':not(.customSelect_field)')){
			$('.customDropDown_container').slideUp('fast');
		}
	}).on('focus click','.customSelect_field',function(event){
		var target = event.target;
		var input_width = $(this).outerWidth();
		var input_height = $(this).outerHeight();
		var customDD_offset = $(this).offset();
		//var customDD_top = customDD_offset.top + input_height + 3;
		var customDD_top = input_height + 3;
		//var customDD_left = customDD_offset.left;
		$(this).closest('.customDD_wrapper').find('.customDropDown_container').width(input_width);
		$(this).val('');
		searchDD(target);
		$(this).closest('.customDD_wrapper').find('.customDropDown_container').css({'top':customDD_top,'left':'0'}).slideDown('fast',function(){
			$(target).closest('.customDD_wrapper').find('.customDropDown_container').find('li').removeClass('cus_DD_highlighter').scrollTop(0);
			$(this).find('li:first').addClass('cus_DD_highlighter');
		});
	}).on('keyup','.customSelect_field',function(e){
		var target = e.target;
		
		if(e.which == 40){
			var li_height = $(this).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').nextAll('li:visible:first').outerHeight();
			var DD_container_scrollTop = $(this).closest('.customDD_wrapper').find('.customDropDown_container').scrollTop();
			/*var offsetDown = DD_container_scrollTop + li_height;*/
			var nextLi = $(this).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').next().is('li');

			if(nextLi == true){
				var offsetDown = DD_container_scrollTop + li_height;
				$(target).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').nextAll('li:visible:first').addClass('cus_DD_highlighter').prevAll('li').removeClass('cus_DD_highlighter');
				$(target).closest('.customDD_wrapper').find('.customDropDown_container').scrollTop(offsetDown);
			}else{
				return false;
			}

		}

		if(e.which == 38){
			var li_height = $(this).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').prevAll('li:visible:first').outerHeight();
			var DD_container_scrollTop = $(this).closest('.customDD_wrapper').find('.customDropDown_container').scrollTop();
			/*var offsetUp = DD_container_scrollTop - li_height;*/
			var nextPrev = $(this).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').prev().is('li');

			if(nextPrev == true){
				var offsetUp = DD_container_scrollTop - li_height;
				$(target).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').prevAll('li:visible:first').addClass('cus_DD_highlighter').nextAll('li').removeClass('cus_DD_highlighter');
				$(target).closest('.customDD_wrapper').find('.customDropDown_container').scrollTop(offsetUp);
			}else{
				return false;
			}
			
		}

		if(e.which == 13){
			var selected_value = $(this).closest('.customDD_wrapper').find('.customDropDown_container').find('li.cus_DD_highlighter').text();
			
			$(this).val('').val(selected_value);
			highlighter_scroller_reset(target);
			$('.customDropDown_container').slideUp('fast');
			$(this).blur();
		}

		if(e.which !=38 && e.which !=40 && e.which !=13){
			searchDD(target);
			
			$(target).closest('.customDD_wrapper').find('.customDropDown_container').find('ul li').removeClass('cus_DD_highlighter');
		    $(target).closest('.customDD_wrapper').find('.customDropDown_container').find('ul li:visible').first().addClass('cus_DD_highlighter');
		}

	}).on('mousedown','.customDropDown_container li',function(event){
		var target_input = event.target;
		//var selected_value = $(this).text();
		//$(this).closest('div').prev().val('').val(selected_value);
		$(this).closest('.customDD_wrapper').find('.customSelect_field').val('').val(hoveringLi_value);
		
		highlighter_scroller_reset(target_input);
		$('.customDropDown_container').slideUp('fast');
	}).on('click','.customSelect_clear',function(e){
		var cleartarget = e.target;
		$(this).closest('.customDD_wrapper').find('.customSelect_field').val('');
		clearBtn_searchTrigger(cleartarget);

		$(cleartarget).closest('.customDD_wrapper').find('.customDropDown_container').find('ul li').removeClass('cus_DD_highlighter');
		$(cleartarget).closest('.customDD_wrapper').find('.customDropDown_container').find('ul li:visible').first().addClass('cus_DD_highlighter');
	}).on('blur','.customSelect_field',function(){
		$('.customDropDown_container').scrollTop(0);
		$('.customDropDown_container').slideUp('fast');
	}).on('mouseenter','.customDropDown_container li',function(event){
		$('.customDropDown_container li').removeClass('cus_DD_highlighter');
		$(this).addClass('cus_DD_highlighter');
		hoveringLi_value = $(this).text();
	});
	
});



/*function customDD_offset_Calc(target_input){
	var inputOffset = $(target_input).offset();
	return inputOffset;
}*/

function highlighter_scroller_reset(target_input){
	$(target_input).closest('.customDD_wrapper').find('.customDropDown_container').find('li').removeClass('cus_DD_highlighter');
	$(target_input).closest('.customDD_wrapper').find('.customDropDown_container').scrollTop(0);
}

function searchDD(target){
	var searchString = $(target).val();

    $(target).closest('.customDD_wrapper').find('.customDropDown_container').find("ul li").each(function(index, value) {
        
        currentName = $(value).text()
        if( currentName.toUpperCase().indexOf(searchString.toUpperCase()) > -1) {
           $(value).show();
        } else {
            $(value).hide();
            
        }
        
    });


    
}

function clearBtn_searchTrigger(ClearBntTarget){
	var searchString = $(ClearBntTarget).closest('.customDD_wrapper').find('.customSelect_field').val();

	$(ClearBntTarget).closest('.customDD_wrapper').find('.customDropDown_container').find("ul li").each(function(index, value) {
        
        currentName = $(value).text()
        if( currentName.toUpperCase().indexOf(searchString.toUpperCase()) > -1) {
           $(value).show();
        } else {
            $(value).hide();
            
        }
        
    });

    $(ClearBntTarget).closest('.customDD_wrapper').find('.customDropDown_container').css({'display':'none'});
}