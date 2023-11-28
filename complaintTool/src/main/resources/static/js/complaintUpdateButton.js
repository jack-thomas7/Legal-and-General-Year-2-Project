// This script should only run when the user goes to /complaints/{id} with update / admin permissions
// and then the script will run and create a button to lead to the edit url for the complaint

// Get the table
detailsTable = document.getElementById("details-table");

// Create the button
tdRow = document.createElement("td");
updateForm = document.createElement("form");
updateButton = document.createElement("input");

// Get the current complaint ID to form the URLs
complaintID = document.getElementById("complaint-id");
complaintIDNum = parseInt(complaintID.innerText);

// Set the attributes for the button
updateForm.setAttribute("action", "/complaints/" + complaintIDNum + "/update");
updateButton.setAttribute("type", "submit");
updateButton.setAttribute("class", "btn btn-primary");
updateButton.setAttribute("value", "Update");

//Append the elements to each other then the table
detailsTable.appendChild(tdRow);
tdRow.appendChild(updateForm);
updateForm.appendChild(updateButton);

// What the button should do (just copied from my fragment attempt)

// <!-- Update button - data will only be provided with T2 or higher role-->
// <td th:fragment="updateButton"><form th:action="@{/complaints/__${complaint.id}__/update}">
//     <input type="submit" class="btn btn-primary" value="Update"></input>
// </form></td>
