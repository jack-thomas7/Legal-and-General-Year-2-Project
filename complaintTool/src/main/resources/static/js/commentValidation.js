
function commentValidation(){
    var commentText = document.getElementById("commentText").value;

    // Check if the comment text is empty or less than 10 characters
    if (commentText == "" || commentText.length < 10 || commentText == "Add a comment") {

        // Displays an error message
        alert("Comment must be 10 characters or more. Please enter a longer comment.");
        return false;
}}