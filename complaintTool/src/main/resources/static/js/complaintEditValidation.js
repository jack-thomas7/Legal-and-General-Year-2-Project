// Function to validate the edit complaint form
function complaintEditValidation() {
    var complainantName = document.getElementById("complainantName").value;
    var policyNumber = document.getElementById("policyNumber").value;
    var dateLogged = document.getElementById("dateLogged").value;
    var dateSubmitted = document.getElementById("dateSubmitted").value;
    var postcode = document.getElementById("postcode").value;
    var telephoneNumber = document.getElementById("telephoneNumber").value;
    var methodLogged = document.getElementById("methodLoggedInput")
    var fcaComment = document.getElementById("FCA_Comment").value;
    var additionalComments = document.getElementById("additionalComments").value;

    // Validation for complainantName (min 3 Max 25)
    if (complainantName.length > 0 && complainantName.length < 3 || complainantName.length > 25) {
        alert("Complainant Name must be at least 3 characters and no more than 25.");
        return false;
    }

    // Validation for policyNumber (format: 12345-ABC-123)
    var policyNumberRegex = /([0-9]{5})-([A-Z]{3})-([0-9]{3})/;
    if (policyNumber.length > 0 && !policyNumber.match(policyNumberRegex)) {
        alert("Policy Number must follow the format 12345-ABC-123.");
        return false;
    }

    // Validation for dateLogged (not in the future)
    var currentDate = new Date();
    var enteredDateLogged = new Date(dateLogged);
    if (dateLogged.length > 0 && enteredDateLogged > currentDate) {
        alert("Date logged cannot be in the future.");
        return false;
    }

    // Validation for dateSubmitted (not in the future)
    var enteredDateSubmitted = new Date(dateSubmitted);
    if (dateSubmitted.length > 0 && enteredDateSubmitted > currentDate) {
        alert("Submitted date cannot be in the future.");
        return false;
    }

    // Validation for postcode (UK format and capitalized, allows a space)
    var postcodeRegex = /^([A-Z]{2})([0-9]{1,2})\s?([0-9][A-Z]{2})$/;
    if (postcode.length > 0 && !postcode.match(postcodeRegex)) {
        alert("Postcode must follow the UK format and be capitalized.");
        return false;
    }

    // Validation for telephoneNumber (at least 11 digits)
    var telephoneNumberRegex = /^(07)[0-9]{9}$/;
    if (telephoneNumber.length > 0 && !telephoneNumber.match(telephoneNumberRegex)) {
        alert("Telephone Number must have at least 11 digits.");
        return false;
    }

    // Validation for Method Logged (Must select valid option)
    if (methodLogged.selectedIndex == 0) {
        alert("Please select the method the complaint was logged!");
        return false;
    }

    // Validation for fcaComment (at least 10 characters)
    if (fcaComment.length > 0 && fcaComment.length < 10 || fcaComment.length > 250 ) {
        alert("FCA Comment must be at least 10 characters and no more than 250.");
        return false;
    }

    // Validation for additionalComments (at least 10 characters)
    if (additionalComments.length > 0 && additionalComments.length < 10 || additionalComments.length > 250) {
        alert("Additional Comments must be at least 10 characters and no more than 250.");
        return false;
    }

    return true;
}

function FCA_Boxes(reason){
    let FCA_Reasons = document.getElementsByClassName("FCA_Reasons");
    for (let i = 0; i < FCA_Reasons.length; i++){
        FCA_Reasons[i].checked = false;
    }
    reason.checked = true;
}