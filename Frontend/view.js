document.addEventListener("DOMContentLoaded",() => {
    const productid=new URLSearchParams(window.location.search).get("id");
    if(!productid){
        alert("invalid product");
        window.location.href="home.html";
        return;
    }
    loadProduct(productid);
})
async function loadProduct(productid) {
    try{
        const res=await fetch(`http://localhost:8080/product/${productid}`);
        if(!res.ok){
            throw new Error("failed to load product");
        }
        const product=await res.json();
        renderProduct(product);
    }
    catch(err){
        console.log(err);
        alert("unable to load the data");
    }
}
function renderProduct(product){
    const container=document.getElementById("productDetails");
    const imageType=product.imageType||"image/jpeg";
    const imagesrc=product.imageData
            ? `data:${imageType};base64,${product.imageData}`
            : "placeholder.jpg";
    let productAvailable;
    if(product.isAvailable==="true"){
        productAvailable="In stock"
    }
    else{
        productAvailable="Not Available";
    }
    container.innerHTML=`
       <div class="product-card">
          <img src="${imagesrc}" alt="${product.name}" class="product-image">
          <div class="product-info">
            <h2>${product.name}</h2>
            <h4 class="price" id="price">₹ ${product.price}</h4>
            <p><strong>Brand:</strong> ${product.brand}</p>
            <p><strong>Category:</strong> ${product.category}</p>
            <p id="des"><strong></strong> ${product.description}</p>
            <p id="is">${productAvailable}</p>
            <button onclick="addToCart(${product.productid})" class="cart-btn">
            Add to cart
            </button>
        </div>
    </div>
    `
}
async function addToCart(productid) {
    const token=localStorage.getItem("token");
    if(!token){
        alert("please login first");
        window.location.href="login.html";
        return;
    }
    try{
        const res= await fetch(`http://localhost:8080/user/cart/add?id=${productid}&quantity=1`,{
            method:"POST",
            headers:{
                "Authorization":`Bearer ${token}`
            }
        });
        if(!res.ok){
            throw new Error("Add to cart failed");
        }
        alert("added to the cart");
    }
    catch(err){
        console.log(err);
        alert("something went wrong");
        localStorage.clear();
        window.location.href="login.html";
    }
}