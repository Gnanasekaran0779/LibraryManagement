const box = document.getElementById("box");

const fetchData = async () => {
  try {
    const response = await fetch("https://jsonplaceholder.typicode.com/posts");
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    const data = await response.json();

    data.forEach((val) => {
      box.insertAdjacentHTML(
        "beforeend",
        `<tr>
          <td>${val.userId}</td>
          <td>${val.id}</td>
          <td>${val.title}</td>
          <td>${val.body}</td>
        </tr>`
      );
    });
  } catch (err) {
    console.error("Error fetching data:", err);
  }
};

fetchData();
