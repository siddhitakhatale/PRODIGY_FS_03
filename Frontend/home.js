document.addEventListener("DOMContentLoaded",() => {
    loadAllProducts();

    const searchInput=document.getElementById("search");
    if(searchInput){
        searchInput.addEventListener("input",handleSearch);
    }
});

//load All products
async function loadAllProducts() {
    try{
        const res=await fetch("http://localhost:8080/product");
        if(!res.ok){
            throw new Error("failed to load products");
        }
        const products=await res.json();
        renderProducts(products);
    }
    catch(err){
        console.log(err);
        alert("unable to load products");
    }
}
//search products
async function handleSearch(e) {
    const keyword=e.target.value.trim();

    if(keyword===""){
        loadAllProducts();
        return;
    }
    try{
        const res=await fetch(`http://localhost:8080/product/search?keyword=${encodeURIComponent(keyword)}`);
        if(!res.ok){
            throw new Error("search failed");
        }
        const products=await res.json();
        renderProducts(products);
    }
    catch(err){
        console.log(err);
    }
}
function renderProducts(products){
    const container=document.getElementById("products");
    container.innerHTML="";
    if(!products || products.length==0){
        container.innerHTML="<p>No Products found</p>";
        return;
    }
    products.forEach(product => {
        const imageType=product.imageType || "image/jpeg";
        const imagesrc=product.imageData
            ? `data:${imageType};base64,${product.imageData}`
            :"placeholder.jpg";
        const card=document.createElement("div");
        card.className="product-card";
        card.innerHTML=`
<img src="${imagesrc}" class="product-image" alt="${product.name}">
<h3 class="product-name" onclick="goToProduct(${product.productid})">${product.name}</h3>

<p>₹ ${product.price}</p>
<p>${product.category}</p>

    <i class="fa-solid fa-cart-plus" onclick="addToCart(${product.productid})"></i>
        `;
        container.appendChild(card);
    });
}

function goToProduct(productid){
    window.location.href=`view.html?id=${productid}`;
}
async function addToCart(productid){
    const token=localStorage.getItem("token");
    if(!token){
        alert("please login first");
        window.location.href="login.html";
        return;
    }
   try{
    const res=await fetch(`http://localhost:8080/user/cart/add?id=${productid}&quantity=1`,
        {
            method:"POST",
            headers:{
                "Authorization":`Bearer ${token}`
            }
        }
    );
    if(!res.ok){
        throw new Error("Add to cart failed"); 
    }
    alert("added to the cart");
   }
   catch(err){
    console.log(err);
    alert("please login to add itens to cart")
   }
}