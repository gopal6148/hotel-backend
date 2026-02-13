const API_BASE = "http://localhost:8080";

function initReport() {
    // 1. Set default dates (First day of current month to Today)
    const date = new Date();
    const firstDay = new Date(date.getFullYear(), date.getMonth(), 1);
    
    // Format to YYYY-MM-DD for the input fields
    document.getElementById('toDate').value = date.toISOString().split('T')[0];
    document.getElementById('fromDate').value = firstDay.toISOString().split('T')[0];
    
    // 2. Load Hotels for the dropdown
    loadHotels();
}

async function loadHotels() {
    try {
        const res = await fetch(`${API_BASE}/hotel`); // Ensure you have a HotelController for this
        const hotels = await res.json();
        const select = document.getElementById('reportHotelSelect');
        hotels.forEach(h => {
            select.innerHTML += `<option value="${h.hotelName}">${h.hotelName}</option>`;
        });
    } catch(e) { console.error("Error loading hotels", e); }
}

async function generateReport() {
    const fromDate = document.getElementById('fromDate').value;
    const toDate = document.getElementById('toDate').value;
    const selectedHotelName = document.getElementById('reportHotelSelect').value;

    if(!fromDate || !toDate) {
        alert("Please select both From and To dates");
        return;
    }

    try {
        // --- CALLING YOUR NEW JAVA ENDPOINT ---
        const url = `${API_BASE}/api/report/data?startDate=${fromDate}&endDate=${toDate}`;
        const res = await fetch(url);
        
        if(!res.ok) throw new Error("Failed to fetch report data");
        
        const data = await res.json(); 
        // structure is { bookings: [...], expenses: [...] } based on your ReportController

        // Filter by Hotel Name if a specific hotel is selected
        // (We do this in JS because your Repository currently only filters by Date)
        let filteredBookings = data.bookings;
        let filteredExpenses = data.expenses;

        if(selectedHotelName !== "ALL") {
            filteredBookings = data.bookings.filter(b => b.hotelName === selectedHotelName);
            filteredExpenses = data.expenses.filter(e => {
                // If expense has a hotelName attached (depends on your implementation), filter here
                // If your Expense entity uses IDs, you might need to map it. 
                // For now, assuming you handle hotel filtering or want to see all expenses:
                return true; 
            });
        }

        renderIncomeTable(filteredBookings);
        renderExpenseTable(filteredExpenses);
        calculateSummary(filteredBookings, filteredExpenses);

    } catch(e) {
        console.error(e);
        alert("Error generating report");
    }
}

function renderIncomeTable(bookings) {
    const tbody = document.getElementById('incomeBody');
    const tfoot = document.getElementById('incomeFooter');
    tbody.innerHTML = '';
    
    let grandTotal = { collection: 0, comm: 0, income: 0, gpay: 0, cash: 0, card: 0, other: 0 };
    
    // Group logic or simple listing. Here is simple listing + accumulation
    bookings.forEach((b, index) => {
        const amount = b.totalAmount || 0;
        const comm = b.commission || 0;
        const income = amount - comm;

        // Add to totals
        grandTotal.collection += amount;
        grandTotal.comm += comm;
        grandTotal.income += income;

        // Payment Analysis
        let gpay=0, cash=0, card=0, other=0;
        if(b.paymentHistory) {
            b.paymentHistory.forEach(p => {
                const mode = (p.paymentMode || '').toUpperCase();
                if(mode.includes('UPI') || mode.includes('GPAY')) gpay += p.paidAmount;
                else if(mode === 'CASH') cash += p.paidAmount;
                else if(mode === 'CARD') card += p.paidAmount;
                else other += p.paidAmount;
            });
        }
        
        grandTotal.gpay += gpay;
        grandTotal.cash += cash;
        grandTotal.card += card;
        grandTotal.other += other;

        tbody.innerHTML += `
            <tr>
                <td>${index + 1}</td>
                <td>${b.hotelName}</td>
                <td>${b.bookingFrom || 'Direct'}</td>
                <td style="text-align:center">1</td> <td>₹${amount.toFixed(2)}</td>
                <td>₹${comm.toFixed(2)}</td>
                <td style="background:#e0f7fa; font-weight:bold;">₹${income.toFixed(2)}</td>
                <td>${gpay}</td>
                <td>${0}</td> <td>${cash}</td>
                <td>${card}</td>
                <td>${other}</td>
            </tr>
        `;
    });

    // Footer Totals
    tfoot.innerHTML = `
        <tr class="total-row">
            <td colspan="4" style="text-align:right">TOTAL</td>
            <td>₹${grandTotal.collection.toFixed(2)}</td>
            <td style="background:#ffcccc">₹${grandTotal.comm.toFixed(2)}</td>
            <td style="background:#99ffcc">₹${grandTotal.income.toFixed(2)}</td>
            <td>₹${grandTotal.gpay}</td>
            <td>₹0</td>
            <td>₹${grandTotal.cash}</td>
            <td>₹${grandTotal.card}</td>
            <td>₹${grandTotal.other}</td>
        </tr>`;
}

function renderExpenseTable(expenses) {
    const tbody = document.getElementById('expenseBody');
    const tfoot = document.getElementById('expenseFooter');
    tbody.innerHTML = '';
    
    let totalExp = 0;
    expenses.forEach((e, i) => {
        totalExp += e.amount || 0;
        tbody.innerHTML += `
            <tr>
                <td>${i+1}</td>
                <td>${e.hotelName || '--'}</td> <td>${e.expenseType}</td>
                <td>${e.expenseDate}</td>
                <td>₹${e.amount}</td>
            </tr>
        `;
    });

    if(expenses.length === 0) {
        tbody.innerHTML = `<tr><td colspan="5" style="text-align:center;color:red">No Expenses Found</td></tr>`;
    }

    tfoot.innerHTML = `
        <tr class="total-row">
            <td colspan="4" style="text-align:right">TOTAL EXPENSES</td>
            <td>₹${totalExp.toFixed(2)}</td>
        </tr>`;
}

function calculateSummary(bookings, expenses) {
    let totalIncome = bookings.reduce((sum, b) => sum + ((b.totalAmount||0) - (b.commission||0)), 0);
    let totalExpense = expenses.reduce((sum, e) => sum + (e.amount||0), 0);
    let profit = totalIncome - totalExpense;

    document.getElementById('sumIncome').innerText = `₹ ${totalIncome.toFixed(2)}`;
    document.getElementById('sumExpense').innerText = `₹ ${totalExpense.toFixed(2)}`;
    
    const profitEl = document.getElementById('sumProfit');
    profitEl.innerText = `₹ ${profit.toFixed(2)}`;
    
    if(profit >= 0) {
        profitEl.style.background = "#00ff40";
        profitEl.style.color = "black";
    } else {
        profitEl.style.background = "#ff4d4d";
        profitEl.style.color = "white";
    }
}