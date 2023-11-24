function section1() {
    var personDetails = document.getElementById("personDetails"); // First section of the form.
    var complaintDetails = document.getElementById("complaintDetails"); // Second section of the form.
    var bar = document.getElementById("progressBar");
    // If the first section is visible when the button is clicked, it gets hidden and the second section becomes visible and vice versa.
    if (personDetails.style.display === "none") {
        personDetails.style.display = "inline";
        complaintDetails.style.display = "none";
        bar.style.width = "1%"
    } else {
        personDetails.style.display = "none";
        complaintDetails.style.display = "inline";
        bar.style.width = "33%"; // Progress bar progresses to 1/3rd full when on the second section of the form.
    }
}

function section2() {
    var complaintDetails = document.getElementById("complaintDetails"); // Second section of the form.
    var extraDetails = document.getElementById("extraDetails"); // Third section of the form.
    var bar = document.getElementById("progressBar");
    // If the second section is visible when the button is clicked, it gets hidden and the third section becomes visible and vice versa.
    if (complaintDetails.style.display === "none") {
        complaintDetails.style.display = "inline";
        extraDetails.style.display = "none";
        bar.style.width = "33%"
    } else {
        complaintDetails.style.display = "none";
        extraDetails.style.display = "inline";
        bar.style.width = "66%"; // Progress bar progresses to 2/3rd full when on the third section of the form.
    }
}

// Ensures that the user only selects one of the FCA Reasons by un-ticking the other boxes when one is ticked.
function FCA_Boxes(reason){
    var FCA_Reasons = document.getElementsByClassName("FCA_Reasons");
    for (var i = 0; i < FCA_Reasons.length; i++){
        FCA_Reasons[i].checked = false;
    }
    reason.checked = true;
}

function complaintValidator() {
    // Ensures that the user selects an FCA Reason.
    if (document.complaintForm.distress.checked == false && document.complaintForm.inconvenience.checked  == false && document.complaintForm.financialLoss.checked  == false && document.complaintForm.dissatisfaction.checked  == false){
        alert("Please select an FCA reason!");
        return false;
    }

    // Ensures that the user selects the method the complaint was logged.
    if (document.complaintForm.methodLogged.selectedIndex == 0){
        alert("Please select the method that the complaint was logged!");
        return false;
    }
}