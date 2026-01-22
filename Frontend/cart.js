const API="http://localhost:8080/user/cart";
const token=localStorage.getItem("token");

if (!token) {
    alert("Please login first");
    window.location.href = "login.html";
}

const cartItemDiv=document.getElementById("cart-items");
const totalspan=document.getElementById("total");

async function loadCart() {
    try{
        const res=await fetch(`${API}`,{
            headers:{
                "Authorization":`Bearer ${token}`
            }
        });
        if(!res.ok){
            throw new Error("unauthorized");
        }
        const cart=await res.json();
        rendercart(cart.items);
    }
    catch(err){
        alert("please login first")
        window.location.href="login.html";
    }
}
function rendercart(items){
    cartItemDiv.innerHTML="";
    let total=0;
    if(!items || items.length===0){
        cartItemDiv.innerHTML="<p>Cart is empty</p>";
        totalspan.textContent=0;
        return;
    }
    items.forEach(item => {
        total+=item.product.price*item.quantity;
        const imageType=item.product.imageType||"image/jpeg";
        const imagesrc=item.product.imageData
            ? `data:${imageType};base64,${item.product.imageData}`
            : "placeholder.jpg";
        const div=document.createElement("div");
        div.className="cart-item";
        
        div.innerHTML=`
        <div class="product-card">
           <img src="${imagesrc}" alt="${item.product.name}" class="product-image">
           <div class="product-info">
              <h4>${item.product.name}</h4>
           <p>${item.product.price}</p>
           <button class="qty-btn" onclick="updateQty(${item.product.productid},${item.quantity-1})">--</button>
           ${item.quantity}
           <button class="qty-btn" onclick="updateQty(${item.product.productid},${item.quantity+1})">++</button>
            <button class="remove-btn" onclick="removeItem(${item.product.productid})">Remove</button>
           </div>
          
        </div>
       
        `;
        cartItemDiv.appendChild(div);
    });
    totalspan.textContent=total;
}
async function updateQty(productid,qty) {
    if(qty<1){
        return;
    }
    await fetch(`${API}/update?productid=${productid}&quantity=${qty}`,{
        method:"PUT",
        headers:{
            "Authorization":`Bearer ${token}`
        }
    });
    loadCart();
}
async function removeItem(productid) {
    await fetch(`${API}/remove?productid=${productid}`,{
        method:"DELETE",
        headers:{
            "Authorization":`Bearer ${token}`
        }
    });
    loadCart();
}
async function clearCart() {
    await fetch(`${API}/clear`,{
        method:"DELETE",
        headers:{
            "Authorization":`Bearer ${token}`
        }
    })
    loadCart();
}
loadCart();