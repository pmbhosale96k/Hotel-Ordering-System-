import React,{useState} from "react";

const menuItems = [
  {
    id: 1,
    name: "Paneer Tikka",
    category: "Starter",
    price: 180,
  },
  {
    id: 2,
    name: "Masala Dosa",
    category: "Breakfast",
    price: 120,
  },
  {
    id: 3,
    name: "Veg Biryani",
    category: "Dinner",
    price: 220,
  },
];

function App() {
  const [cart,setCart] = useState([]);

  function addToCart(food){
    setCart([...cart,food]);
  }

  console.log(cart);

  return (
    <main>
      <h1>Hotel Ordering</h1>
      <p>Choose food and add it to your cart.</p>

      <section>
        <h2>Menu</h2>
        {menuItems.map((food)=>(
          <div key={food.id}>
            <h2>{food.name}</h2>
            <p>{food.category}</p>
            <p>Rs {food.price}</p>
            <button onClick={() => addToCart(food)}>Add to Cart</button>
          </div>
        ))}
      </section>

      <section>
        <h2>Cart</h2>

        {cart.length===0 ? <p>Your cart is empty</p> : (
          cart.map((food,index)=>(
            <div key={index}>
              <h2>{food.name} - Rs {food.price}</h2>
              
            </div>
          ))
        )}
      </section>
    </main>
  );
}

export default App;
