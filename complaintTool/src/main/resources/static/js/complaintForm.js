function section1() {
    var x = document.getElementById("personDetails");
    var y = document.getElementById("complaintDetails");
    var bar = document.getElementById("progressBar");
    if (x.style.display === "none") {
        x.style.display = "inline";
        y.style.display = "none";
        bar.style.width = "1%"
    } else {
        x.style.display = "none";
        y.style.display = "inline";
        bar.style.width = "33%"
    }
}

function section2() {
    var y = document.getElementById("complaintDetails");
    var z = document.getElementById("extraDetails");
    var bar = document.getElementById("progressBar");
    if (y.style.display === "none") {
        y.style.display = "inline";
        z.style.display = "none";
        bar.style.width = "33%"
    } else {
        y.style.display = "none";
        z.style.display = "inline";
        bar.style.width = "66%"
    }
}