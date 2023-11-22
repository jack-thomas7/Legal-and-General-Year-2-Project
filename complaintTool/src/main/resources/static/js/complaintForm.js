function section1() {
    var x = document.getElementById("personDetails"); // First section of the form.
    var y = document.getElementById("complaintDetails"); // Second section of the form.
    var bar = document.getElementById("progressBar");
    // If the first section is visible when the button is clicked, it gets hidden and the second section becomes visible and vice versa.
    if (x.style.display === "none") {
        x.style.display = "inline";
        y.style.display = "none";
        bar.style.width = "1%"
    } else {
        x.style.display = "none";
        y.style.display = "inline";
        bar.style.width = "33%"; // Progress bar progresses to 1/3rd full when on the second section of the form.
    }
}

function section2() {
    var y = document.getElementById("complaintDetails"); // Second section of the form.
    var z = document.getElementById("extraDetails"); // Third section of the form.
    var bar = document.getElementById("progressBar");
    // If the second section is visible when the button is clicked, it gets hidden and the third section becomes visible and vice versa.
    if (y.style.display === "none") {
        y.style.display = "inline";
        z.style.display = "none";
        bar.style.width = "33%"
    } else {
        y.style.display = "none";
        z.style.display = "inline";
        bar.style.width = "66%"; // Progress bar progresses to 2/3rd full when on the third section of the form.
    }
}