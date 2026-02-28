// Upload CSV
function uploadCSV() {
    const file = document.getElementById('csvFile').files[0];
    if(!file) { alert("Select a CSV file!"); return; }

    const formData = new FormData();
    formData.append("file", file);

    axios.post('/api/portfolio/upload', formData)
        .then(res => {
            document.getElementById('uploadMessage').innerText = res.data;
            loadSummary();
            loadPortfolioTable();
        })
        .catch(err => {
            document.getElementById('uploadMessage').innerText = "Upload failed!";
        });
}

// Load portfolio summary
function loadSummary() {
    axios.get('/api/portfolio/summary')
        .then(res => {
            const s = res.data;
            document.getElementById('summaryCards').innerHTML = `
                <div class="col-md-3"><div class="card text-dark bg-light mb-3 p-2"><h5>Total Invested</h5>${s.totalInvested}</div></div>
                <div class="col-md-3"><div class="card text-dark bg-light mb-3 p-2"><h5>Current Value</h5>${s.totalCurrentValue}</div></div>
                <div class="col-md-3"><div class="card text-dark bg-light mb-3 p-2"><h5>Total Return</h5>${s.totalReturn}</div></div>
                <div class="col-md-3"><div class="card text-dark bg-light mb-3 p-2"><h5>Return %</h5>${s.returnPercentage.toFixed(2)}%</div></div>
            `;
        });
}

// Load portfolio table
function loadPortfolioTable() {
    axios.get('/api/portfolio')
        .then(res => {
            const tbody = document.querySelector('#portfolioTable tbody');
            tbody.innerHTML = '';
            res.data.forEach(p => {
                tbody.innerHTML += `
                    <tr>
                        <td>${p.id}</td>
                        <td>${p.stockSymbol}</td>
                        <td>${p.company}</td>
                        <td>${p.quantity}</td>
                        <td>${p.purchasePrice}</td>
                        <td>${p.currentPrice}</td>
                        <td>${(p.currentPrice - p.purchasePrice) * p.quantity}</td>
                        <td><button class="btn btn-sm btn-danger" onclick="deleteStock(${p.id})">Delete</button></td>
                    </tr>
                `;
            });
        });
}

// Delete stock
function deleteStock(id) {
    axios.delete('/api/portfolio/' + id)
        .then(res => {
            loadSummary();
            loadPortfolioTable();
        });
}

// Initial load
loadSummary();
loadPortfolioTable();
