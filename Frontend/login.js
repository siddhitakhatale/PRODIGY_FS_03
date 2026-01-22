
document.getElementById("loginForm").addEventListener("submit",async(e) =>{
    e.preventDefault();
    const username=e.target.username.value;
    const password=e.target.password.value;

    try{
        const res=await fetch("http://localhost:8080/auth/login",{
            method:"POST",
            headers:{"Content-Type":"application/json"},
            body:JSON.stringify({username,password})
        })
        if(!res.ok){
            throw new Error("HTTP status"+res.status);
        }
        const data=await res.json();
        localStorage.setItem("token",data.token);
        localStorage.setItem("role",data.role);
        if(data.role==="ADMIN"){
            window.location.href="adminportal.html";
        }
        else{
            window.location.href="home.html";
        }
    }
    catch(err){
        alert("invalid username or password");
    }

});