const API_URL =
    "http://localhost:8080/portfolio";

async function loadPortfolio() {

    const response =
        await fetch(API_URL);

    const data =
        await response.json();

    let rows = "";

    data.forEach(stock => {

        rows += `
        <tr>
            <td>${stock.id}</td>
            <td>${stock.stockName}</td>
            <td>${stock.shares}</td>

            <td>
                <button
                    onclick="deleteStock(${stock.id})">
                    Delete
                </button>
            </td>
        </tr>
        `;
    });

    document.getElementById(
        "portfolioTable"
    ).innerHTML = rows;
}

async function addStock() {

    const stockName =
        document.getElementById(
            "stockName"
        ).value;

    const shares =
        document.getElementById(
            "shares"
        ).value;

    await fetch(API_URL, {

        method: "POST",

        headers: {
            "Content-Type":
                "application/json"
        },

        body: JSON.stringify({
            stockName,
            shares
        })
    });

    document.getElementById(
        "stockName"
    ).value = "";

    document.getElementById(
        "shares"
    ).value = "";

    loadPortfolio();
    loadPortfolioValue();
    loadGainers();
}

async function deleteStock(id) {

    await fetch(
        `${API_URL}/${id}`,
        {
            method: "DELETE"
        }
    );

    loadPortfolio();
    loadPortfolioValue();
    loadGainers();
}

async function loadPortfolioValue() {

    const response =
        await fetch(
            `${API_URL}/value`
        );

    const value =
        await response.text();

    document.getElementById(
        "portfolioValue"
    ).innerHTML =
        `₹ ${value}`;
}

async function loadGainers() {

    const response =
        await fetch(
            `${API_URL}/gainers`
        );

    const data =
        await response.json();

    let html = "";

    data.forEach(stock => {

        html += `
        <li>
            ${stock.stockName}
            (+${stock.gain}%)
        </li>
        `;
    });

    document.getElementById(
        "gainersList"
    ).innerHTML = html;
}

async function searchStock() {

    const stockName =
        document.getElementById(
            "searchStock"
        ).value;

    if (stockName.trim() === "") {

        document.getElementById(
            "searchResult"
        ).innerHTML =
            "Please enter a stock name";

        return;
    }

    try {

        const response =
            await fetch(
                `${API_URL}/search/${stockName}`
            );

        const stock =
            await response.json();

        if (!stock) {

            document.getElementById(
                "searchResult"
            ).innerHTML =
                "Stock not found";

            return;
        }

        document.getElementById(
            "searchResult"
        ).innerHTML =
            `${stock.stockName} : ${stock.shares} shares`;

    } catch (error) {

        document.getElementById(
            "searchResult"
        ).innerHTML =
            "Stock not found";
    }
}

loadPortfolio();
loadPortfolioValue();
loadGainers();