let fruits = [];
let cart = [];

// Fetch fruits from fruits.json
async function fetchFruits() {
    try {
        const response = await fetch('fruits.json');
        fruits = await response.json();
        displayFruits(fruits);
        if(document.getElementById("cart-total")) updateCart();
    } catch (err) {
        console.error("Failed to fetch fruits:", err);
    }
}

function displayFruits(list) {
    const container = document.getElementById("fruits-container");
    container.innerHTML = "";
    list.forEach((fruit, index) => {
        container.innerHTML += `
        <div class="col-xl-3 col-lg-4 col-md-6 mb-4">
            <div class="card h-100 fruit-card">
                <div class="flip-card">
                    <div class="flip-card-inner">
                        <div class="flip-card-front"><img src="${fruit.img}" alt="${fruit.name}"></div>
                        <div class="flip-card-back"><p>${fruit.desc}</p></div>
                    </div>
                </div>
                <div class="card-body text-center">
                    <h5 class="fw-bold">${fruit.name}</h5>
                    <p class="text-muted small">${fruit.type}</p>
                    <p class="fw-bold text-success">₹${fruit.price}</p>
                    <div class="d-flex justify-content-between align-items-center mb-2">
                        <div class="rating" data-index="${index}">${[1,2,3,4,5].map(star => `<span data-star="${star}">☆</span>`).join("")}</div>
                        <span class="like-btn" onclick="likeFruit(${index})">
                            ❤️ <span id="like-${index}">0</span>
                        </span>
                    </div>
                    <button class="btn btn-success w-100 mt-2" onclick="addToCart(${index})">Add to Cart</button>
                </div>
            </div>
        </div>`;
    });

    document.querySelectorAll(".rating span").forEach(star => {
        star.addEventListener("click", function() {
            const parent = this.parentElement;
            const selected = parseInt(this.dataset.star);
            parent.querySelectorAll("span").forEach((s, i) => {
                s.innerHTML = (i < selected) ? "★" : "☆";
                s.classList.toggle("active", i < selected);
            });
        });
    });
}

function likeFruit(index) {
    const span = document.getElementById(`like-${index}`);
    span.textContent = parseInt(span.textContent) + 1;
}

function addToCart(index) {
    const item = cart.find(f => f.name === fruits[index].name);
    if (item) item.qty++;
    else cart.push({ ...fruits[index], qty: 1 });
    updateCart();
}

function updateCart() {
    const cartItems = document.getElementById("cart-items");
    const cartTotalSpan = document.getElementById("cart-total");
    const cartCount = document.getElementById("cart-count");
    cartItems.innerHTML = "";
    let total = 0, count = 0;
    if (cart.length === 0) cartItems.innerHTML = '<tr><td colspan="5" class="text-center py-4">Your cart is empty.</td></tr>';
    else cart.forEach((f, idx) => {
        total += f.price * f.qty; count += f.qty;
        cartItems.innerHTML += `
        <tr>
            <td><div class="d-flex align-items-center"><img src="${f.img}" style="width:50px;height:50px;object-fit:cover;border-radius:8px;" class="me-2">${f.name}</div></td>
            <td><div class="d-flex align-items-center"><button class="btn btn-sm btn-outline-secondary" onclick="changeQty(${idx},-1)">-</button><span class="mx-2 fw-bold">${f.qty}</span><button class="btn btn-sm btn-outline-secondary" onclick="changeQty(${idx},1)">+</button></div></td>
            <td>₹${f.price}</td>
            <td class="fw-bold">₹${f.price*f.qty}</td>
            <td><button class="btn btn-danger btn-sm" onclick="removeFromCart(${idx})">Remove</button></td>
        </tr>`;
    });
    cartTotalSpan.textContent = `₹${total}`;
    cartCount.textContent = count;
}

function changeQty(idx, delta) {
    cart[idx].qty += delta;
    if (cart[idx].qty <= 0) cart.splice(idx,1);
    updateCart();
}

function removeFromCart(idx) { cart.splice(idx,1); updateCart(); }

function applyFilter(type) {
    let filtered = fruits;
    if (type && type.toLowerCase() !== "all") filtered = fruits.filter(f => f.type.toLowerCase() === type.toLowerCase());
    displayFruits(filtered);
}

function applySortAndFilter() {
        let filtered = [...fruits];
        const filterType = document.getElementById("filter-dropdown").value;
        if (filterType !== 'all') {
            filtered = filtered.filter(f => f.type === filterType);
        }

        const sortValue = document.getElementById("sort-options").value;
        if (sortValue === "name") filtered.sort((a, b) => a.name.localeCompare(b.name));
        if (sortValue === "low-high") filtered.sort((a, b) => a.price - b.price);
        if (sortValue === "high-low") filtered.sort((a, b) => b.price - a.price);
        
        currentFruits = filtered;
        displayFruits(currentFruits);
    }

    // Sorting event
    document.getElementById("sort-options").addEventListener("change", applySortAndFilter);

    // Filter dropdown event
    document.getElementById("filter-dropdown").addEventListener("change", applySortAndFilter);

    // Filter from navbar links
    function filterFromNav(type) {
        document.getElementById("filter-dropdown").value = type;
        applySortAndFilter();
    }


window.onload = fetchFruits;
