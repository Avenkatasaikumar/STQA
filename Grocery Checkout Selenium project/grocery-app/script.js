const products = {
    X: { name: "Rice", price: 60 },
    Y: { name: "Milk", price: 30 },
    Z: { name: "Bread", price: 40 },
    A: { name: "Eggs", price: 70 },
    B: { name: "Apples", price: 100 }
};

let cart = {};

function addToCart(id) {
    if (!products[id]) return;

    if (cart[id]) {
        cart[id].quantity++;
    } else {
        cart[id] = { ...products[id], quantity: 1 };
    }

    document.getElementById("order-confirmation").textContent = "";
    updateCart();
}

function changeQuantity(id, amount) {
    if (!cart[id]) return;

    cart[id].quantity += amount;

    if (cart[id].quantity <= 0) {
        delete cart[id];
    }

    updateCart();
}

function removeFromCart(id) {
    delete cart[id];
    updateCart();
}

function updateCart() {
    const cartItems = document.getElementById("cart-items");
    const totalElement = document.getElementById("total");

    cartItems.innerHTML = "";
    let total = 0;

    const ids = Object.keys(cart);

    if (ids.length === 0) {
        cartItems.innerHTML =
            '<tr><td colspan="5">Your cart is empty</td></tr>';
    }

    ids.forEach(id => {
        const item = cart[id];
        const subtotal = item.price * item.quantity;
        total += subtotal;

        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${item.name}</td>
            <td>₹${item.price}</td>
            <td>
                <button type="button"
                    onclick="changeQuantity('${id}', -1)">-</button>
                <span id="quantity-${id}">${item.quantity}</span>
                <button type="button"
                    onclick="changeQuantity('${id}', 1)">+</button>
            </td>
            <td>₹${subtotal}</td>
            <td>
                <button type="button"
                    onclick="removeFromCart('${id}')">Remove</button>
            </td>
        `;

        cartItems.appendChild(row);
    });

    totalElement.textContent = `Total: ₹${total}`;
}

// Checkout validation and order placement
document.getElementById("checkout-form").addEventListener(
    "submit",
    function(event) {
        event.preventDefault();

        const form = event.currentTarget;
        const nameInput = document.getElementById("customer-name");
        const phoneInput = document.getElementById("customer-phone");
        const addressInput = document.getElementById("customer-address");
        const paymentInput = document.getElementById("payment-method");
        const confirmation = document.getElementById("order-confirmation");

        confirmation.textContent = "";

        if (Object.keys(cart).length === 0) {
            alert("Your cart is empty. Please add products first.");
            return;
        }

        const name = nameInput.value.trim();
        const phone = phoneInput.value.trim();
        const address = addressInput.value.trim();
        const payment = paymentInput.value;

        const validName = /^[\p{L}]{2,}(?:[ '-]+[\p{L}]{2,})+$/u.test(name);
        const validPhone = /^[6-9][0-9]{9}$/.test(phone);
        const validAddress =
            address.length >= 10 &&
            address.trim().split(/\s+/).length >= 2 &&
            /[\p{L}]/u.test(address);

        if (!validName) {
            nameInput.setCustomValidity(
                "Enter a valid name using at least 2 letters. Numbers are not allowed."
            );
            form.reportValidity();
            nameInput.setCustomValidity("");
            nameInput.focus();
            return;
        }

        if (!validPhone) {
            phoneInput.setCustomValidity(
                "Enter exactly 10 digits for an Indian mobile number starting with 6, 7, 8 or 9."
            );
            form.reportValidity();
            phoneInput.setCustomValidity("");
            phoneInput.focus();
            return;
        }

        if (!validAddress) {
            addressInput.setCustomValidity(
                "Enter a valid delivery address with at least 10 characters."
            );
            form.reportValidity();
            addressInput.setCustomValidity("");
            addressInput.focus();
            return;
        }

        if (!["Cash on Delivery", "UPI", "Card"].includes(payment)) {
            paymentInput.setCustomValidity("Please select a valid payment method.");
            form.reportValidity();
            paymentInput.setCustomValidity("");
            paymentInput.focus();
            return;
        }

        if (!form.checkValidity()) {
            form.reportValidity();
            return;
        }

        const total = Object.values(cart).reduce(
            (sum, item) => sum + item.price * item.quantity,
            0
        );

        const orderId = "GM" + Date.now();

        // Use textContent rather than inserting customer input as HTML.
        confirmation.replaceChildren();

        const heading = document.createElement("h3");
        heading.textContent = "Order Placed Successfully!";
        confirmation.appendChild(heading);

        [
            `Order ID: ${orderId}`,
            `Customer: ${name}`,
            `Phone: ${phone}`,
            `Delivery Address: ${address}`,
            `Payment Method: ${payment}`,
            `Order Total: ₹${total}`
        ].forEach(value => {
            const paragraph = document.createElement("p");
            paragraph.textContent = value;
            confirmation.appendChild(paragraph);
        });

        cart = {};
        updateCart();
        form.reset();
    }
);

// Clear stale custom validation messages as the user edits fields.
["customer-name", "customer-phone", "customer-address", "payment-method"]
    .forEach(id => {
        document.getElementById(id).addEventListener("input", function() {
            this.setCustomValidity("");
        });
        document.getElementById(id).addEventListener("change", function() {
            this.setCustomValidity("");
        });
    });

// FreshMart Test Execution Dashboard
const dashboardTests = [
    { id: "TC001", name: "Verify product display", status: "Not Attempted" },
    { id: "TC002", name: "Add product to cart", status: "Not Attempted" },
    { id: "TC003", name: "Duplicate product addition", status: "Not Attempted" },
    { id: "TC004", name: "Verify cart quantity", status: "Not Attempted" },
    { id: "TC005", name: "Update product quantity", status: "Not Attempted" },
    { id: "TC006", name: "Remove product from cart", status: "Not Attempted" },
    { id: "TC007", name: "Verify cart total", status: "Not Attempted" },
    { id: "TC008", name: "Empty cart checkout", status: "Not Attempted" },
    { id: "TC009", name: "Successful checkout", status: "Not Attempted" },
    { id: "TC010", name: "Mandatory customer name", status: "Not Attempted" },
    { id: "TC011", name: "Mandatory phone number", status: "Not Attempted" },
    { id: "TC012", name: "Mandatory delivery address", status: "Not Attempted" },
    { id: "TC013", name: "Payment method selection", status: "Not Attempted" },
    { id: "TC014", name: "Invalid phone number", status: "Not Attempted" },
    { id: "TC015", name: "Multiple product checkout", status: "Not Attempted" },
    { id: "TC016", name: "Order confirmation details", status: "Not Attempted" },
    { id: "TC017", name: "Cart reset after order", status: "Not Attempted" }
];

function renderTestDashboard(tests) {
    const body = document.getElementById("test-results-body");
    if (!body) return;

    const passed = tests.filter(t => t.status === "Passed").length;
    const failed = tests.filter(t => t.status === "Failed").length;
    const pending = tests.length - passed - failed;
    const percentage = tests.length
        ? (((passed + failed) / tests.length) * 100).toFixed(2)
        : "0.00";

    document.getElementById("total-tests").textContent = tests.length;
    document.getElementById("passed-tests").textContent = passed;
    document.getElementById("failed-tests").textContent = failed;
    document.getElementById("pending-tests").textContent = pending;
    document.getElementById("execution-percentage").textContent =
        percentage + "%";
    document.getElementById("execution-progress").style.width =
        percentage + "%";

    function displayRows() {
        const search = document.getElementById("test-search").value.toLowerCase();
        const filter = document.getElementById("status-filter").value;

        const filtered = tests.filter(test =>
            (test.id.toLowerCase().includes(search) ||
             test.name.toLowerCase().includes(search)) &&
            (filter === "All" || test.status === filter)
        );

        body.replaceChildren();

        filtered.forEach(test => {
            const row = document.createElement("tr");
            const idCell = document.createElement("td");
            const nameCell = document.createElement("td");
            const statusCell = document.createElement("td");
            const badge = document.createElement("span");

            idCell.textContent = test.id;
            nameCell.textContent = test.name;
            badge.classList.add("status-label");

            if (test.status === "Passed") {
                badge.classList.add("status-passed");
            } else if (test.status === "Failed") {
                badge.classList.add("status-failed");
            } else {
                badge.classList.add("status-not-attempted");
            }

            badge.textContent = test.status;
            statusCell.appendChild(badge);
            row.append(idCell, nameCell, statusCell);
            body.appendChild(row);
        });

        if (filtered.length === 0) {
            const row = document.createElement("tr");
            const cell = document.createElement("td");
            cell.colSpan = 3;
            cell.textContent = "No matching test cases found.";
            row.appendChild(cell);
            body.appendChild(row);
        }
    }

    document.getElementById("test-search").oninput = displayRows;
    document.getElementById("status-filter").onchange = displayRows;
    displayRows();
}

async function loadDashboardResults() {
    if (!document.getElementById("test-dashboard")) return;

    try {
        const response = await fetch("test-results.json?time=" + Date.now());

        if (!response.ok) {
            throw new Error("No TestNG result file found yet.");
        }

        const result = await response.json();

        if (Array.isArray(result.tests)) {
            result.tests.forEach(actual => {
                const local = dashboardTests.find(t => t.id === actual.id);
                if (local) local.status = actual.status;
            });
        }

        document.getElementById("last-execution").textContent =
            "Latest TestNG report loaded: " + new Date().toLocaleString();
    } catch (error) {
        document.getElementById("last-execution").textContent =
            "No TestNG report loaded yet. Run mvn clean test to generate one.";
        console.info(error.message);
    }

    renderTestDashboard(dashboardTests);
}

document.addEventListener("DOMContentLoaded", () => {
    updateCart();
    loadDashboardResults();

    // Refresh dashboard data periodically while the page is open.
    setInterval(loadDashboardResults, 5000);
});
