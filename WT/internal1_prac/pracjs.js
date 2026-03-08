let filledStar = "\u2605"; // ★
let emptyStar = "\u2606";
fruits=[]
  cart=[]
  currentFruits=[]
    async function loadFruits() {
        const res=await fetch("fruits.json");
        fruits= await res.json();
        currentFruits=[...fruits];
        displayFruits(fruits);
        updateCart();
    }

    
    function displayFruits(list){
        const container=document.getElementById("fruits-container");
        container.innerHTML="";
        list.forEach((fruit,index) => {
          container.innerHTML+=`
            <div class="col-xl-3 col-lg-4 col-md-6 mb-4">
              <div class="card h-100 fruit-card">
                <div class="flip-card">
                  <div class="flip-card-inner">
                    <div class="flip-card-front"> 
                      <img src="${fruit.img}" alt="${fruit.name}">
                    </div>
                    <div class="flip-card-back">
                      <p> ${fruit.desc}</p>
                    </div>
                  </div>
                </div>
                <div class="card-body text-center">
                  <h5 class="card-title fw-bold">${fruit.name}</h5>
                  <p class="card-text text-muted small">${fruit.type}</p>
                  <p class="card-text fw-bold text-success">&#8377;${fruit.price}</p>
                  <div class="d-flex justify-content-between align-items-center mb-2">
                    <div class="rating" data-index=${index}>
                      ${[1,2,3,4,5].map(star=>`<span data-star=${star}>${emptyStar}</span>`).join("")}
                    </div>
                    <span class="like-btn" onclick="likeFruit(${index})">
                      🩷<span id=like-${index}>0</span>
                    </span> 
                  </div>
                  <button class="btn btn-success w-100 mt-2" onclick="addToCart(${index})" >Add to Cart</button>
                </div>
              </div>
            </div>
          `
        });

        document.querySelectorAll(".rating span").forEach(star=>{
          star.addEventListener("click",function(){
            const parent=this.parentElement;
            const selected=parseInt(this.dataset.star);
            parent.querySelectorAll("span").forEach((s,i)=>{
              s.innerHTML=(i<selected)?filledStar:emptyStar;
              s.classList.toggle("active",i<selected);
            })
          })
        })
    }



function likeFruit(index){
  const span=document.getElementById(`like-${index}`)
  span.textContent=parseInt(span.textContent)+1;
}

function addToCart(index){
  const item=cart.find(f=>f.name===fruits[index].name);
  if(item) item.qty++;
  else cart.push({...fruits[index],qty:1});
  updateCart();
}

function updateCart(){
  const cartItems=document.getElementById("cart-items");
  const cartTotal=document.getElementById("cart-total");
  const cartCount=document.getElementById("cart-count");
  cartItems.innerHTML="";
  let total=0, count=0;
  if(cart.length===0){
    cartItems.innerHTML=`
      <tr>
        <td colspan="5" class="text-center py-4"> Cart is Empty! </td>
      </tr>
    `
  }
  else{
    cart.forEach((f,i)=>{
      total+=f.price*f.qty;
      count+=f.qty;
      cartItems.innerHTML+=`
        <tr>
          <td class="d-flex align-items-center"> <img src="${f.img}" style="width:50px;height:50px;object-fit:cover;" class="me-2"> </td>
          <td class="mx-2 fw-bold"> <p> ${f.qty} </p> </td>
          <td> <p> ${f.price} </p> </td>
          <td> <p> ${f.price*f.qty} </p> </td>
          <td> <button class="btn btn-danger " onclick="removeFromCart(${i})"> remove </button> </td> 
        </tr>
      `
    });
    cartTotal.textContent=total;
    cartCount.textContent=count;
  }
}

function removeFromCart(index){
  if(cart[index].qty>1){
    cart[index].qty--;

  }
  else{
  cart.splice(index,1);
  }
  updateCart();
}


function applySortAndFilter(){
  filtered=[...fruits];
  const filterType=document.getElementById("filter-dropdown").value;
  const sortType=document.getElementById("sort-options").value;
  if(filterType!=="all"){
    filtered=filtered.filter(f=>f.type===filterType);
  }
  if(sortType=="name") filtered.sort((a,b)=>a.name.localeCompare(b.name));
  if(sortType=="low-high") filtered.sort((a,b)=>a.price-(b.price));
  if(sortType=="high-low") filtered.sort((a,b)=>b.price-(a.price));


  currentFruits=filtered;
  displayFruits(filtered)
}
document.getElementById("sort-options").addEventListener("change",applySortAndFilter);
document.getElementById("filter-dropdown").addEventListener("change",applySortAndFilter);
window.onload=loadFruits;