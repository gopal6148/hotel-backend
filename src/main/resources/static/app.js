// Use relative path so it works on any port/domain served by Spring Boot
const API_BASE_URL = "http://localhost:8080/api/bookings"; 
//const API_BASE_URL = "https://bert-festive-cash.ngrok-free.dev";

// Global State
let billingList = [];
let paymentList = [];
let bookingsData = [];

function initApp() {
    const today = new Date().toISOString().split('T')[0];
    const fromEl = document.getElementById('fromDate');
    const toEl = document.getElementById('toDate');
    
    if(fromEl) fromEl.value = today;
    if(toEl) toEl.value = today;

    loadHotelDropdown();
    
    showDashboard();
}

// --- Navigation ---
function showDashboard() {
    document.getElementById('view-dashboard').classList.remove('hidden');
    document.getElementById('view-booking').classList.add('hidden');
    loadDashboardStats();
    loadBookingList();
}

function showBookingForm() {
    document.getElementById('view-dashboard').classList.add('hidden');
    document.getElementById('view-booking').classList.remove('hidden');
    
    // Reset Form & State
    billingList = [];
    paymentList = [];
    document.getElementById('bookingForm').reset();
    
    // Re-initialize default dates
    const today = new Date().toISOString().split('T')[0];
    document.getElementById('fromDate').value = today;
    document.getElementById('toDate').value = today;

    renderBillingItems();
    renderPaymentItems();
    updateTotal();
}

// --- Dashboard Logic ---
async function loadDashboardStats() {
    try {
        const res = await fetch(`${API_BASE_URL}/dashboard-stats`);
        if(!res.ok) throw new Error("Failed to fetch stats");
        const stats = await res.json();
        
        document.getElementById('countHotels').innerText = stats.totalHotels || 0;
        document.getElementById('countRooms').innerText = stats.totalRooms || 0;
        document.getElementById('countToday').innerText = stats.todayBookings || 0;
        document.getElementById('countCheckIn').innerText = stats.checkedInCount || 0;
    } catch (e) { 
        console.error("Stats Error", e); 
    }
}

async function loadBookingList() {
    try {
        const res = await fetch(API_BASE_URL); 
        if(!res.ok) throw new Error("Failed to fetch bookings");
        bookingsData = await res.json();
        renderTable(bookingsData);
    } catch (e) { 
        console.error("List Error", e); 
        document.getElementById('bookingTableBody').innerHTML = 
            '<tr><td colspan="8" style="text-align:center; color:red">Error loading data</td></tr>';
    }
}

function applySourceFilter() {
    const val = document.getElementById('sourceFilter').value;
    if (val === 'ALL') {
        renderTable(bookingsData);
    } else {
        renderTable(bookingsData.filter(i => i.bookingFrom === val));
    }
}

function renderTable(data) {
    const tbody = document.getElementById('bookingTableBody');
    tbody.innerHTML = '';

    if (!data || data.length === 0) {
        tbody.innerHTML = '<tr><td colspan="8" style="text-align:center; padding:20px; color:#888;">No bookings found</td></tr>';
        return;
    }

    data.forEach((b, idx) => {
        const row = `
            <tr>
                <td>${idx + 1}</td>
                <td>
                    <strong>${b.customerName || 'Guest'}</strong><br>
                    <small style="color:#666">${b.customerContact || ''}</small>
                </td>
                <td><span style="background:#eee; padding:2px 6px; border-radius:4px; font-size:0.85rem">${b.bookingFrom || 'Direct'}</span></td>
                <td>
                    <small>In: ${b.fromDate}</small><br>
                    <small>Out: ${b.toDate}</small>
                </td>
                <td>${b.roomNo ? `<span style="color:#007bff; font-weight:bold">${b.roomNo}</span>` : '<span style="color:#ccc">--</span>'}</td>
                <td><strong>${b.status || 'BOOKED'}</strong></td>
                <td>$${(b.totalAmount || 0).toFixed(2)}</td>
                <td>
                    <div style="display:flex; gap:5px;">
                        <button class="btn btn-primary sm" onclick="openAllocateModal(${b.id})" title="Allocate Room"><i class="fa-solid fa-key"></i></button>
                        <button class="btn btn-secondary sm" onclick="viewPayments(${idx})" title="View Payments"><i class="fa-solid fa-receipt"></i></button>
                        <button class="btn btn-danger sm" onclick="updateStatus(${b.id}, 'check-out')" title="Check Out"><i class="fa-solid fa-sign-out-alt"></i></button>
                    </div>
                </td>
            </tr>
        `;
        tbody.innerHTML += row;
    });
}

// --- Form: Billing System (Bug Free) ---
function addBillingItem() {
    const descInput = document.getElementById('billDesc');
    const amtInput = document.getElementById('billAmount');
    
    const desc = descInput.value.trim();
    const amt = parseFloat(amtInput.value);

    if(!desc || isNaN(amt) || amt <= 0) {
        alert("Please enter valid description and amount");
        return;
    }
    
    billingList.push({ description: desc, amount: amt });
    
    // Clear inputs
    descInput.value = '';
    amtInput.value = '';
    
    renderBillingItems();
    updateTotal();
}

function deleteBillingItem(index) {
    billingList.splice(index, 1);
    renderBillingItems();
    updateTotal();
}

function renderBillingItems() {
    const tbody = document.querySelector('#billingTable tbody');
    tbody.innerHTML = '';
    
    billingList.forEach((item, index) => {
        tbody.innerHTML += `
            <tr>
                <td>${item.description}</td>
                <td class="text-right">${item.amount.toFixed(2)}</td>
                <td><button type="button" class="btn btn-danger sm" onclick="deleteBillingItem(${index})"><i class="fa-solid fa-trash"></i></button></td>
            </tr>
        `;
    });
}

// --- Form: Payment System ---
function addPaymentItem() {
    const amtInput = document.getElementById('payAmount');
    const modeInput = document.getElementById('payMode');
    
    const amt = parseFloat(amtInput.value);
    const mode = modeInput.value;

    if(isNaN(amt) || amt <= 0) {
        alert("Please enter a valid amount");
        return;
    }

    paymentList.push({ paidAmount: amt, paymentMode: mode });
    amtInput.value = '';
    
    renderPaymentItems();
}

function deletePaymentItem(index) {
    paymentList.splice(index, 1);
    renderPaymentItems();
}

function renderPaymentItems() {
    const tbody = document.querySelector('#paymentTable tbody');
    tbody.innerHTML = '';
    
    paymentList.forEach((item, index) => {
        tbody.innerHTML += `
            <tr>
                <td class="text-right">${item.paidAmount.toFixed(2)}</td>
                <td>${item.paymentMode}</td>
                <td><button type="button" class="btn btn-danger sm" onclick="deletePaymentItem(${index})"><i class="fa-solid fa-trash"></i></button></td>
            </tr>
        `;
    });
}

function updateTotal() {
    let total = billingList.reduce((sum, item) => sum + item.amount, 0);
    document.getElementById('totalBillingAmount').innerText = total.toFixed(2);
    document.getElementById('totalAmountDisplay').value = total.toFixed(2);
}

// --- API Actions ---
function submitBooking() {
    // Basic validation
    const name = document.getElementById('customerName').value;
    if(!name) return alert("Customer Name is required");

    const data = {
        hotelName: document.getElementById('hotelName').value,
        bookingFrom: document.getElementById('bookingFrom').value,
        refBookingId: document.getElementById('refBookingId').value,
        fromDate: document.getElementById('fromDate').value,
        toDate: document.getElementById('toDate').value,
        totalAmount: parseFloat(document.getElementById('totalAmountDisplay').value) || 0,
        commission: parseFloat(document.getElementById('commission').value) || 0,
        customerName: name,
        customerContact: document.getElementById('customerContact').value,
        customerEmail: document.getElementById('customerEmail').value,
        customerAddress: document.getElementById('customerAddress').value,
        age: parseInt(document.getElementById('age').value) || 0,
        guestDetails: document.getElementById('guestDetails').value,
        guestNames: document.getElementById('guestNames').value,
        bookingStatus: document.querySelector('input[name="bookingStatus"]:checked').value,
        roomNo: document.getElementById('roomNo').value,
        bookingRemark: document.getElementById('bookingRemark').value,
        checkInTime: document.getElementById('checkInTime').value || null,
        checkOutTime: document.getElementById('checkOutTime').value || null,
        billingItems: billingList,
        paymentHistory: paymentList
    };

    fetch(API_BASE_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    })
    .then(res => {
        if(!res.ok) throw new Error("Save failed");
        return res.json();
    })
    .then(d => {
        alert("Booking Saved Successfully! ID: " + d.id);
        showDashboard();
    })
    .catch(e => {
        console.error(e);
        alert("Error saving booking. Check console.");
    });
}

// --- Modal Logic ---
function closeModal() {
    document.getElementById('customModal').classList.add('hidden');
}

function openAllocateModal(id) {
    const modal = document.getElementById('customModal');
    document.getElementById('modalTitle').innerText = "Allocate Room";
    
    document.getElementById('modalBody').innerHTML = `
        <label>Enter Room Number:</label>
        <input type="text" id="modalRoomInput" class="input" style="width:100%" placeholder="e.g. 101">
        <input type="hidden" id="modalBookingId" value="${id}">
    `;
    
    document.getElementById('modalFooter').innerHTML = `
        <button class="btn btn-secondary" onclick="closeModal()">Cancel</button>
        <button class="btn btn-primary" onclick="confirmAllocation()">Save Allocation</button>
    `;
    
    modal.classList.remove('hidden');
    // Focus the input
    setTimeout(() => document.getElementById('modalRoomInput').focus(), 100);
}

async function confirmAllocation() {
    const id = document.getElementById('modalBookingId').value;
    const room = document.getElementById('modalRoomInput').value;
    
    if(!room) return alert("Please enter a room number");

    try {
        await fetch(`${API_BASE_URL}/${id}/allocate-room?roomNo=${room}`, { method: 'PUT' });
        closeModal();
        loadBookingList();
        loadDashboardStats(); // Update stats as allocating room might change status
    } catch(e) {
        alert("Failed to allocate room");
    }
}

function viewPayments(index) {
    const b = bookingsData[index];
    const modal = document.getElementById('customModal');
    document.getElementById('modalTitle').innerText = "Payment History";
    
    let html = `
        <table class="table sm">
            <thead>
                <tr><th style="background:#eee">Amount</th><th style="background:#eee">Mode</th></tr>
            </thead>
            <tbody>`;
            
    if(b.paymentHistory && b.paymentHistory.length > 0){
        b.paymentHistory.forEach(p => {
            html += `<tr><td>${p.paidAmount}</td><td>${p.paymentMode}</td></tr>`;
        });
    } else {
        html += `<tr><td colspan="2" style="text-align:center; color:#888;">No payments recorded</td></tr>`;
    }
    
    html += `</tbody></table>`;
    
    document.getElementById('modalBody').innerHTML = html;
    document.getElementById('modalFooter').innerHTML = `<button class="btn btn-secondary" onclick="closeModal()">Close</button>`;
    
    modal.classList.remove('hidden');
}

async function updateStatus(id, type) {
    if(!confirm(`Are you sure you want to ${type}?`)) return;
    try {
        await fetch(`${API_BASE_URL}/${id}/${type}`, { method: 'PUT' });
        loadDashboardStats();
        loadBookingList();
    } catch(e) {
        alert("Action failed");
    }
}

// --- NEW: Fetch Hotels for Dropdown ---
async function loadHotelDropdown() {
    try {
        // Fetch data from your Hotel API
        const res = await fetch("http://localhost:8080/hotel");
        
        if (!res.ok) throw new Error("Failed to load hotels");
        
        const hotels = await res.json();
        const selectElement = document.getElementById('hotelName');
        
        // Check if the element exists (to prevent errors on other pages)
        if (selectElement) {
            // Map the hotels to <option> tags
            // We use h.hotelName as the value because your submitBooking function sends 'hotelName'
            selectElement.innerHTML = hotels.map(h => 
                `<option value="${h.hotelName}">${h.hotelName}</option>`
            ).join("");
        }
    } catch (e) {
        console.error("Error loading hotels:", e);
    }
}