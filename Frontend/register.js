document.getElementById("registerForm").addEventListener("submit",async(e) =>{
    e.preventDefault();
    const username=e.target.username.value;
    const password=e.target.password.value;
    const email=e.target.email.value;
    const phone=e.target.phone.value;
    const address=e.target.address.value;
    const pincode=e.target.pincode.value;

    try{
        const res=await fetch("http://localhost:8080/auth/register",{
            method:"POST",
            headers:{"Content-Type":"application/json"},
            body:JSON.stringify({username,password,email,phone,address,pincode})
        });
        const data= await res.json();
        if(!res.ok){
            alert("registration failed"+res.status);
        }
        else{
            alert("registration done successfully please Sign In")
        }
    }
    catch(err){
        alert("error"+err.getMessage);
        console.log(err);
    }
    
});