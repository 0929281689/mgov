/**
 * CSRF Context
 * 
 * @author MJQ
 */
function CsrfContext(csrfParameter, csrfHeader, csrfToken) {
	var parameter = csrfParameter;
	var header = csrfHeader;
	var token = csrfToken;
	
	this.getParameter = function() {
		return parameter;
	};
	
	this.getHeader = function() {
		return header;
	};
	
	this.getToken = function() {
		return token;
	};
}

/**
 * AJAX CSRF Request Header
 * 
 * @author MJQ
 */
(function() {
	var csrfParameter = $('meta[name="_csrf_parameter"]').attr('content') || '';
	var csrfHeader = $('meta[name="_csrf_header"]').attr('content') || '';
	var csrfToken = $('meta[name="_csrf"]').attr('content') || '';
	
    if (csrfParameter === '' || csrfHeader === '' || csrfToken === '') {
    	//alert('Missing CSRF meta tags.');
    } else {
    	var csrfContext = new CsrfContext(csrfParameter, csrfHeader, csrfToken);
    	
    	$(document).ajaxSend(function(event, jqXHR, ajaxOptions ) {
    		jqXHR.setRequestHeader(csrfContext.getHeader(), csrfContext.getToken());
    	});
    }
})();