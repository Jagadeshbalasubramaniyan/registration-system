window.onload = function () {
  fetch("http://localhost:8080/feedbacks")
    .then(response => response.json())
    .then(data => {
      const table = document.getElementById("feedbackTable");
      table.innerHTML = "";
      data.forEach(item => {
        const row = `
          <tr>
            <td>${item.id}</td>
            <td>${item.name}</td>
            <td>${item.courseName}</td>
            <td>${item.feedback}</td>
          </tr>
        `;
        table.innerHTML += row;
      });
    })
    .catch(error => console.error("Fetch error (feedbacks):", error));
};
