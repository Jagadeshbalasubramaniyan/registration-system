// Function to display available courses
function show() {
    fetch("http://localhost:8080/courses")
        .then(response => response.json())
        .then(data => {
            const table = document.getElementById("course");
            table.innerHTML = ""; // Clear previous data if any
            data.forEach(item => {
                const row = `
                    <tr>
                        <td>${item.courseId}</td>
                        <td>${item.courseName}</td>
                        <td>${item.trainerName}</td>
                        <td>${item.duration}</td>
                    </tr>
                `;
                table.innerHTML += row;
            });
        })
        .catch(error => console.error("Fetch error (courseAvailable):", error));
}

// Function to display enrolled students
function showstudent() {
    fetch("http://localhost:8080/courses/enrolled")
        .then(response => response.json())
        .then(data => {
            const table = document.getElementById("course");
            table.innerHTML = ""; // Clear previous data if any
            data.forEach(item => {
                const row = `
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.courseName}</td>
                        <td>${item.mailId}</td>
                        <td>${item.name}</td>
                    </tr>
                `;
                table.innerHTML += row;
            });
        })
        .catch(error => console.error("Fetch error (enrolled):", error));
}
