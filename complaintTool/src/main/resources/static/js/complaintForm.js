let personDetails = document.getElementById("personDetails"); // First section of the form.
let complaintDetails = document.getElementById("complaintDetails"); // Second section of the form.
let extraDetails = document.getElementById("extraDetails"); // Third section of the form.
let confirmComplaint = document.getElementById("confirmComplaint"); // Final section of the form.
let bar = document.getElementById("progressBar");
let continueToPage = false; // Tracks whether the user should be allowed to continue to confirm their details.
let errorAlert = document.getElementById("errorAlert"); // Error alert banner that appears whenever there is any form submission error.

function section1() {
    // If the first section is visible when the button is clicked, it gets hidden and the second section becomes visible and vice versa.
    if (personDetails.style.display === "none") {
        personDetails.style.display = "inline";
        complaintDetails.style.display = "none";
        bar.style.width = "1%"
    } else {
        personDetails.style.display = "none";
        complaintDetails.style.display = "inline";
        bar.style.width = "25%"; // Progress bar progresses to 1/4 full when on the second section of the form.
        errorAlert.style.display = "none";
    }
}

function section2() {
    // If the second section is visible when the button is clicked, it gets hidden and the third section becomes visible and vice versa.
    if (complaintDetails.style.display === "none") {
        complaintDetails.style.display = "inline";
        extraDetails.style.display = "none";
        bar.style.width = "25%"
    } else {
        complaintDetails.style.display = "none";
        extraDetails.style.display = "inline";
        bar.style.width = "50%"; // Progress bar progresses to 1/2 full when on the third section of the form.
    }
}

function section3() {
    // If the third section is visible when the button is clicked, it gets hidden and the final section becomes visible and vice versa.
    if (extraDetails.style.display === "none") {
        extraDetails.style.display = "inline";
        confirmComplaint.style.display = "none";
        bar.style.width = "50%"
    } else if (extraDetails.style.display === "inline" && continueToPage == true) {
        extraDetails.style.display = "none";
        confirmComplaint.style.display = "inline";
        bar.style.width = "75%"; // Progress bar progresses to 3/4 full when on the final section of the form.
        occupyDetailTable();
    }
}

// Fills the table on the "Confirm Details" section of the form.
function occupyDetailTable(){
    // Captures the current inputs.
    let complainantNameInput = document.getElementById("complainantNameInput").value;
    let policyHolderInput = document.getElementById("policyHolderInput").value;
    let policyNumberInput = document.getElementById("policyNumberInput").value;
    let handlerNameInput = document.getElementById("handlerNameInput").value;
    let streetInput = document.getElementById("streetInput").value;
    let houseNumberInput = document.getElementById("houseNumberInput").value;
    let cityInput = document.getElementById("cityInput").value;
    let postcodeInput = document.getElementById("postcodeInput").value;
    let telephoneNumberInput = document.getElementById("telephoneNumberInput").value;
    let dateLoggedInput = document.getElementById("dateLoggedInput").value;
    let methodLoggedInput = document.getElementById("methodLoggedInput").value;
    let FCA_CommentInput = document.getElementById("FCA_CommentInput").value;
    let additionalCommentsInput = document.getElementById("additionalCommentsInput").value;

    // Creates list of inputs.
    const inputs = [complainantNameInput, policyHolderInput, policyNumberInput, handlerNameInput, streetInput, houseNumberInput,
                    cityInput, postcodeInput, telephoneNumberInput, FCA_CommentInput];

    // Table data fields to be occupied.
    let confirmComplainantName = document.getElementById("confirmComplainantName");
    let confirmPolicyHolder = document.getElementById("confirmPolicyHolder");
    let confirmPolicyNumber = document.getElementById("confirmPolicyNumber");
    let confirmHandler = document.getElementById("confirmHandler");
    let confirmStreet = document.getElementById("confirmStreet");
    let confirmHouseNumber = document.getElementById("confirmHouseNumber");
    let confirmCity = document.getElementById("confirmCity");
    let confirmPostcode = document.getElementById("confirmPostcode");
    let confirmTelephoneNumber = document.getElementById("confirmTelephoneNumber");
    let confirmDateLogged = document.getElementById("confirmDateLogged");
    let confirmMethodLogged = document.getElementById("confirmMethodLogged");
    let confirmFCAReason = document.getElementById("confirmFCAReason");
    let confirmFCA_Comment = document.getElementById("confirmFCA_Comment");
    let confirmComments = document.getElementById("confirmComments");

    // Sets table data to the current inputs.
    confirmComplainantName.innerText = complainantNameInput;
    confirmPolicyHolder.innerText = policyHolderInput;
    confirmPolicyNumber.innerText = policyNumberInput;
    confirmHandler.innerText = handlerNameInput;
    confirmStreet.innerText = streetInput;
    confirmHouseNumber.innerText = houseNumberInput;
    confirmCity.innerText = cityInput;
    confirmPostcode.innerText = postcodeInput;
    confirmTelephoneNumber.innerText = telephoneNumberInput;
    confirmDateLogged.innerText = dateLoggedInput;
    confirmMethodLogged.innerText = methodLoggedInput;
    confirmFCA_Comment.innerText = FCA_CommentInput;
    confirmComments.innerText = additionalCommentsInput;

    // Creates list of the confirmation fields.
    const confirmInputs = [confirmComplainantName, confirmPolicyHolder, confirmPolicyNumber, confirmHandler, confirmStreet, confirmHouseNumber,
        confirmCity, confirmPostcode, confirmTelephoneNumber, confirmFCA_Comment];

    // Tells the user that their input is still required on the fields they have left empty.
    for (let i = 0; i < inputs.length; i++) {
        confirmInputs[i].style.color = "black"; // Resets text styling to ensure inputs are not marked as red (invalid).
        confirmInputs[i].style.textShadow = "0px 0px 0px"; // Resets text styling to ensure inputs are not shadowed (invalid).
        if(inputs[i] == ""){
            confirmInputs[i].innerText = "Input Required";
            confirmInputs[i].style.color = "red"; // Styles text to make empty fields more visible against inputs.
            confirmInputs[i].style.textShadow = "0px 0px 2px black"; // Styles text to make empty fields more visible against inputs.
        }
    }

    // Displays policy holder as "(Same as Complainant Name)" if the user gave no input.
    if(policyHolderInput == "" && complainantNameInput != ""){
        confirmPolicyHolder.innerText = "(Same as Complainant Name)";
        confirmPolicyHolder.style.color = "black"; // Resets text styling to ensure inputs are not marked as red (invalid).
        confirmPolicyHolder.style.textShadow = "0px 0px 0px"; // Resets text styling to ensure inputs are not shadowed (invalid).
    }

    // Sets FCA Reason to display whatever box was ticked.
    if (document.complaintForm.distress.checked){
        confirmFCAReason.innerText = "Distress";
    }else if (document.complaintForm.inconvenience.checked){
        confirmFCAReason.innerText = "Inconvenience";
    }else if (document.complaintForm.financialLoss.checked){
        confirmFCAReason.innerText = "Financial Loss";
    }else{
        confirmFCAReason.innerText = "Dissatisfaction";
    }

    // Sets Additional Comments to "None." if the user gives no input.
    if(additionalCommentsInput == ""){
        confirmComments.innerText = "None.";
    }
}

// Ensures that the user only selects one of the FCA Reasons by un-ticking the other boxes when one is ticked.
function FCA_Boxes(reason){
    let FCA_Reasons = document.getElementsByClassName("FCA_Reasons");
    for (let i = 0; i < FCA_Reasons.length; i++){
        FCA_Reasons[i].checked = false;
    }
    reason.checked = true;
}

function complaintValidator() {
    // Ensures that the user selects an FCA Reason.
    if (document.complaintForm.distress.checked == false && document.complaintForm.inconvenience.checked  == false && document.complaintForm.financialLoss.checked  == false && document.complaintForm.dissatisfaction.checked  == false){
        alert("Please select an FCA reason!");
        continueToPage = false;
    }else{
        continueToPage = true; // If validation is passed, the user can continue.
    }

    // Ensures that the user selects the method the complaint was logged.
    if (document.complaintForm.methodLogged.selectedIndex == 0){
        alert("Please select the method the complaint was logged!");
        continueToPage = false;
    }else{
        continueToPage = true; // If validation is passed, the user can continue.
    }

    // Ensures that the user selects the date the complaint was logged and that it is in the past.
    var today = new Date();
    var inputDate = new Date(document.complaintForm.dateLogged.value);
    if (document.complaintForm.dateLogged.value == "" || inputDate > today){
        alert("Please select the date the complaint was logged (must be in the past)!");
        continueToPage = false;
    }else{
        continueToPage = true; // If validation is passed, the user can continue.
    }


}