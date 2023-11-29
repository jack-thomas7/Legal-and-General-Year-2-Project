// This script finds the existing delete button on the complaints/{id} page and removes itself and all of its children

// Code copied and modified from https://stackoverflow.com/questions/3955229/remove-all-child-elements-of-a-dom-node-in-javascript

// Simply gets the delete button, and deletes all of its children
// The exact opposite of the update button because the delete button needs to be provided the CSRF tokens by thymeleaf
// The update button is created by js because it doesn't need CSRF tokens
deleteButton = document.getElementById("delete-button");
console.log(deleteButton);
while (deleteButton.firstChild) {
    deleteButton.removeChild(deleteButton.lastChild);
}


// This code is useless unless I can figure out how to get CSRF tokens using js (think its impossible)
// ==================================================================================================
// // Get the table
// detailsTable = document.getElementById("details-table");
//
// // Create the button
// tdRow = document.createElement("td");
// deleteForm = document.createElement("form");
// deleteButton = document.createElement("input");
//
// // Get the current complaint ID to form the URLs
// complaintID = document.getElementById("complaint-id");
// complaintIDNum = parseInt(complaintID.innerText);
//
// deleteForm.setAttribute("method", "POST");
// deleteForm.setAttribute("action", "/complaints/" + complaintIDNum + "/delete");
// deleteButton.setAttribute("type", "submit");
// deleteButton.setAttribute("class", "btn btn-primary");
// deleteButton.setAttribute("value", "delete");
//
// //Append the elements to each other then the table
// detailsTable.appendChild(tdRow);
// tdRow.appendChild(deleteForm);
// deleteForm.appendChild(deleteButton);
// ==================================================================================================

// What the button should do (just copied from my fragment attempt)

// <!--Delete button - data will only be provided if user has admin role-->
// <td th:fragment="deleteButton"><form method = "POST", th:action="@{/complaints/__${complaint.id}__/delete}">
//
//     <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
//
//     <input type="submit" class="btn btn-primary" value="Delete"></input>
// </form></td>