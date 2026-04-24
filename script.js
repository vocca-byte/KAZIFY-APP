// Function to show sections dynamically
function showSection(sectionId) {
    document.querySelectorAll('.section').forEach(section => {
        section.classList.add('hidden');
    });
    document.getElementById(sectionId).classList.remove('hidden');
}

// Function to save data to local storage
function saveToLocalStorage(key, data) {
    localStorage.setItem(key, JSON.stringify(data));
}

// Function to load data from local storage
function loadFromLocalStorage(key) {
    return JSON.parse(localStorage.getItem(key)) || [];
}

// Function to add an item to a list and save to local storage
function addItem(inputId1, inputId2, listId, storageKey) {
    let input1 = document.getElementById(inputId1).value;
    let input2 = document.getElementById(inputId2).value;
    if (input1 && input2) {
        let itemList = loadFromLocalStorage(storageKey);
        itemList.push(`${input1} - ${input2}`);
        saveToLocalStorage(storageKey, itemList);
        updateList(listId, itemList);
    }
}

// Function to update UI list from storage
function updateList(listId, items) {
    let list = document.getElementById(listId);
    list.innerHTML = "";
    items.forEach(item => {
        let li = document.createElement("li");
        li.innerText = item;
        list.appendChild(li);
    });
}

// Add company to the list
function addCompany() {
    let companyName = document.getElementById("companyName").value;
    let industry = document.getElementById("industry").value;
    if (companyName && industry) {
        let li = document.createElement("li");
        li.innerText = `${companyName} - ${industry}`;
        document.getElementById("companyList").appendChild(li);
    }
}

// Add graduate to the list
function addGraduate() {
    let graduateName = document.getElementById("graduateName").value;
    let skills = document.getElementById("skills").value;
    if (graduateName && skills) {
        let li = document.createElement("li");
        li.innerText = `${graduateName} - Skills: ${skills}`;
        document.getElementById("graduateList").appendChild(li);
    }
}


// Add event
function addEvent() {
    let eventName = document.getElementById("eventName").value;
    let eventDate = document.getElementById("eventDate").value;
    let eventType = document.getElementById("eventType").value;
    if (eventName && eventDate && eventType) {
        let li = document.createElement("li");
        li.innerText = `${eventName} - ${eventDate} - Type: ${eventType}`;
        document.getElementById("eventList").appendChild(li);
    }
}

// Add job listing
function addJob() {
    let jobTitle = document.getElementById("jobTitle").value;
    let jobCompany = document.getElementById("jobCompany").value;
    let jobRequirements = document.getElementById("jobRequirements").value;
    if (jobTitle && jobCompany && jobRequirements) {
        let jobList = loadFromLocalStorage("jobs");
        jobList.push(`${jobTitle} at ${jobCompany} - Requirements: ${jobRequirements}`);
        saveToLocalStorage("jobs", jobList);
        updateList("jobList", jobList);
    }
}

// Load stored data when page loads
window.onload = function () {
    updateList("companyList", loadFromLocalStorage("companies"));
    updateList("graduateList", loadFromLocalStorage("graduates"));
    updateList("eventList", loadFromLocalStorage("events"));
    updateList("jobList", loadFromLocalStorage("jobs"));
};

// Placeholder functions for event actions
function hostCareerFair() {
    alert("Career Fair Hosted!");
}

function hostWebinar() {
    alert("Webinar Hosted!");
}

function network() {
    alert("Networking Session Started!");
}
