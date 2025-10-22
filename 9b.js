// t9b
// a. Create an empty array
let cart = [];

// b. Add 3 products using push()
cart.push({ name: "Laptop", price: 45000 });
cart.push({ name: "Mouse", price: 500 });
cart.push({ name: "Keyboard", price: 1200 });

console.log("Cart after adding products:", cart);

// c. Remove the last product using pop()
cart.pop();

console.log("Cart after removing last product:", cart);

// d. Print total number of items
console.log("Total items in cart:", cart.length);
