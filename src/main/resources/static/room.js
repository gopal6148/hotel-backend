fetch("http://localhost:8080/hotel")
.then(res => res.json())
.then(data => {
  hotelSelect.innerHTML = data.map(h =>
    `<option value="${h.id}">${h.hotelName}</option>`
  ).join("");
});

function saveRoom() {
  fetch("http://localhost:8080/room", {
    method: "POST",
    headers: {"Content-Type":"application/json"},
    body: JSON.stringify({
      hotelId: hotelSelect.value,
      roomCategory: roomCategory.value,
      roomNo: roomNo.value,
      roomStatus: roomStatus.value
    })
  })
  .then(() => alert("Room Saved"));
}
