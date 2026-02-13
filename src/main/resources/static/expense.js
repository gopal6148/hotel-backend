// Load hotels
fetch("http://localhost:8080/hotel")
  .then(res => res.json())
  .then(data => {
    hotelSelect.innerHTML = data.map(h =>
      `<option value="${h.id}">${h.hotelName}</option>`
    ).join("");
  });

function saveExpense() {
  fetch("http://localhost:8080/expense", {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify({
      hotelId: hotelSelect.value,
      expenseType: expenseType.value,
      expenseDate: expenseDate.value,
      amount: amount.value,
      remark: remark.value
    })
  })
  .then(() => alert("Expense Saved Successfully"));
}


//fetch data all
fetch("http://localhost:8080/expense/list")
  .then(res => res.json())
  .then(data => {
    document.getElementById("totalCount").innerText =
      "Total Record " + data.length;

    let rows = "";
    data.forEach((e, i) => {
      rows += `
        <tr>
          <td>${i + 1}</td>
          <td>${e.hotelName}</td>
          <td>${e.expenseType}</td>
          <td>${formatDate(e.date)}</td>
          <td>₹ ${e.amount.toFixed(2)}</td>
          <td>${e.remark}</td>
          <td>${formatDateTime(e.createdAt)}</td>
          <td><button class="action">Action ▾</button></td>
        </tr>`;
    });
    expenseTable.innerHTML = rows;
  });

function formatDate(d) {
  return new Date(d).toLocaleDateString("en-GB");
}

function formatDateTime(dt) {
  return new Date(dt).toLocaleString();
}
