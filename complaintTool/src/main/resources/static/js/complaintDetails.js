function closeButton(){
    let button = document.getElementById("closeButton");
    let status = document.getElementById("status").value;

    if(status == 'false'){
        button.innerHTML = "Open Complaint";
    }
}