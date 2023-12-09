function closeButton(){
    let button = document.getElementById("closeButton");
    let openStatus = document.getElementById("openStatus").value;

    console.log(openStatus);

    if(openStatus == "true"){
        button.innerText = "Close 🔴";
    }else{
        button.innerText = "Open 🟢";
    }
}