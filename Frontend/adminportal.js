document.addEventListener("DOMContentLoaded", () => {

    const API = "http://localhost:8080/admin/products";
    const token = localStorage.getItem("token");

    if (!token) {
        alert("Admin login required");
        window.location.href = "login.html";
        return;
    }

    const imageInput = document.getElementById("imageFile");
    const preview = document.getElementById("preview");

    imageInput.addEventListener("change", e => {
        const file = e.target.files[0];
        if (file) {
            preview.src = URL.createObjectURL(file);
            preview.style.display = "block";
        }
    });

    document.getElementById("productForm").addEventListener("submit", async e => {
        e.preventDefault();

        const imageFile = imageInput.files[0];
        if (!imageFile) {
            alert("Please select an image");
            return;
        }

        const productId = document.getElementById("productid").value;

        const product = {
            name: document.getElementById("name").value.trim(),
            price: parseInt(document.getElementById("price").value, 10),
            brand: document.getElementById("brand").value.trim(),
            category: document.getElementById("category").value.trim(),
            description: document.getElementById("description").value.trim(),
            stockQuantity: parseInt(document.getElementById("stockQuantity").value, 10),
            available: document.getElementById("isAvailable").checked
        };

        const formData = new FormData();
        formData.append(
            "product",
            new Blob([JSON.stringify(product)], { type: "application/json" })
        );
        formData.append("imageFile", imageFile);

        const url = productId ? `${API}/${productId}` : API;
        const method = productId ? "PUT" : "POST";

        try {
            const res = await fetch(url, {
                method,
                headers: {
                    "Authorization": `Bearer ${token}`
                },
                body: formData
            });

            if (!res.ok) {
                const errorText = await res.text();
                throw new Error(errorText);
            }

            alert("Product saved successfully");
            document.getElementById("productForm").reset();
            document.getElementById("productid").value = "";
            preview.style.display = "none";

        } catch (err) {
            alert(err.message || "Failed to save product");
        }
    });

    window.getProduct = async function () {
        const id = document.getElementById("getId").value;
        if (!id) return alert("Enter product ID");

        try {
            const res = await fetch(`${API}/${id}`, {
                headers: {
                    "Authorization": `Bearer ${token}`
                }
            });

            if (!res.ok) throw new Error("Product not found");

            const data = await res.json();
            document.getElementById("productResult").textContent =
                JSON.stringify(data, null, 2);

            document.getElementById("productid").value = data.productid;
            document.getElementById("name").value = data.name;
            document.getElementById("price").value = data.price;
            document.getElementById("brand").value = data.brand;
            document.getElementById("category").value = data.category;
            document.getElementById("description").value = data.description;
            document.getElementById("stockQuantity").value = data.stockQuantity;
            document.getElementById("isAvailable").checked = data.available || data.available;

        } catch (err) {
            alert(err.message);
        }
    };

    window.deleteProduct = async function () {
        const id = document.getElementById("deleteId").value;
        if (!id) return alert("Enter product ID");

        try {
            const res = await fetch(`${API}/${id}`, {
                method: "DELETE",
                headers: {
                    "Authorization": `Bearer ${token}`
                }
            });

            const data = await res.json();
            alert(data.message);

        } catch {
            alert("Delete failed");
        }
    };

    document.getElementById("logoutBtn").addEventListener("click", () => {
        localStorage.removeItem("token");
        window.location.href = "login.html";
    });
});
