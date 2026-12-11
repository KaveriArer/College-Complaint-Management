const complaints = [];

let complaintCounter = 1001;

// Show Student Portal
function showStudent() {
    document.getElementById("studentSection")
        .classList.remove("hidden");

    document.getElementById("adminSection")
        .classList.add("hidden");

    document.getElementById("studentSection")
        .scrollIntoView({ behavior: "smooth" });
}

// Show Admin Portal
function showAdmin() {
    document.getElementById("adminSection")
        .classList.remove("hidden");

    document.getElementById("studentSection")
        .classList.add("hidden");

    document.getElementById("adminSection")
        .scrollIntoView({ behavior: "smooth" });
}

// Submit Complaint
document.getElementById("complaintForm")
    .addEventListener("submit", function(event) {

    event.preventDefault();

    const complaint = {
        id: complaintCounter++,
        studentName: document.getElementById("studentName").value,
        studentId: document.getElementById("studentId").value,
        department: document.getElementById("department").value,
        category: document.getElementById("category").value,
        description: document.getElementById("description").value,
        status: "Pending",
        remark: "Waiting for admin response"
    };

    complaints.push(complaint);

    document.getElementById("studentMessage").innerHTML =
        `<h3>Complaint Submitted Successfully!</h3>
         <p>Your Complaint ID: ${complaint.id}</p>
         <p>Status: Pending</p>`;

    this.reset();
});

// Admin Login
document.getElementById("adminLoginForm")
    .addEventListener("submit", function(event) {

    event.preventDefault();

    const username =
        document.getElementById("adminUsername").value;

    const password =
        document.getElementById("adminPassword").value;

    if (username === "admin" && password === "admin123") {

        document.getElementById("adminDashboard")
            .classList.remove("hidden");

        document.getElementById("adminLoginForm")
            .classList.add("hidden");

        displayComplaints();

    } else {
        alert("Invalid Admin Username or Password!");
    }
});

// Display All Complaints
function displayComplaints() {

    const list = document.getElementById("complaintList");

    list.innerHTML = "";

    if (complaints.length === 0) {
        list.innerHTML = "<p>No complaints submitted yet.</p>";
        return;
    }

    complaints.forEach((complaint) => {

        list.innerHTML += `
            <div class="card">
                <h3>Complaint ID: ${complaint.id}</h3>
                <p><b>Student:</b> ${complaint.studentName}</p>
                <p><b>Department:</b> ${complaint.department}</p>
                <p><b>Category:</b> ${complaint.category}</p>
                <p><b>Description:</b> ${complaint.description}</p>
                <p><b>Status:</b> ${complaint.status}</p>

                <select id="status-${complaint.id}">
                    <option>Pending</option>
                    <option>In Progress</option>
                    <option>Resolved</option>
                </select>

                <input type="text"
                    id="remark-${complaint.id}"
                    placeholder="Enter admin remark">

                <button onclick="updateComplaint(${complaint.id})">
                    Update Complaint
                </button>
            </div>
        `;
    });
}

// Update Complaint Status
function updateComplaint(id) {

    const complaint = complaints.find(c => c.id === id);

    if (!complaint) return;

    complaint.status =
        document.getElementById(`status-${id}`).value;

    complaint.remark =
        document.getElementById(`remark-${id}`).value;

    alert("Complaint Updated Successfully!");

    displayComplaints();
}
async function checkComplaintStatus() {

    const complaintId =
        document.getElementById("trackComplaintId").value.trim();

    const studentId =
        document.getElementById("trackStudentId").value.trim();

    const result =
        document.getElementById("complaintStatusResult");

    if (!complaintId || !studentId) {
        result.textContent = "Please enter both Complaint ID and Student ID.";
        return;
    }

    result.textContent = "Checking latest status...";

    try {
        const response = await fetch(
            `http://localhost:8080/api/complaints/status?complaintId=${encodeURIComponent(complaintId)}&studentId=${encodeURIComponent(studentId)}`
        );

        const data = await response.json();

        result.replaceChildren();

        if (data.success) {

            const heading = document.createElement("h3");
            heading.textContent = "Complaint Details";
            result.appendChild(heading);

            const details = [
                ["Complaint ID", data.complaintId],
                ["Category", data.category],
                ["Description", data.description],
                ["Latest Status", data.status]
            ];

            details.forEach(([label, value]) => {
                const p = document.createElement("p");
                p.textContent = label + ": " + value;
                result.appendChild(p);
            });

            const status = document.createElement("h3");
            status.textContent = data.status;
            status.className =
                data.status.toLowerCase() === "resolved"
                    ? "status-resolved"
                    : data.status.toLowerCase() === "in progress"
                    ? "status-progress"
                    : "status-pending";

            result.appendChild(status);

        } else {
            result.textContent = data.message;
        }

    } catch (error) {
        result.textContent =
            "Cannot connect to the complaint server. Please try again.";
        console.error(error);
    }
}