
let a=document.getElementById("logout");
console.log(a);
function showAlert(){
   let ans = confirm("Are you sure you want to logout?");
   if(ans===true){
       a.setAttribute("href","./LandingServlet");
   }else{
       a.setAttribute("href","./LogoutServlet");
   }
}

