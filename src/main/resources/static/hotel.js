function saveHotel() {
    fetch("http://localhost:8080/hotel", {
      method: "POST",
      headers: {"Content-Type":"application/json"},
      body: JSON.stringify({
        hotelName: hotelName.value,
        code: code.value,
        address: address.value,
        gstNo: gstNo.value,
        contactNo: contactNo.value,
        email: email.value,
        status: status.value
      })
    })
    .then(() => alert("Hotel Saved"));
  }
  