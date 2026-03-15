const orders = [
  { id: 1, customer: "Ana", city: "Cluj", amount: 120, items: ["mouse", "keyboard"] },
  { id: 2, customer: "Mihai", city: "Bucuresti", amount: 560, items: ["monitor", "cable"] },
  { id: 3, customer: "Ioana", city: "Cluj", amount: 80, items: ["notebook"] },
  { id: 4, customer: "Radu", city: "Iasi", amount: 310, items: ["ssd", "adapter"] },
  { id: 5, customer: "Elena", city: "Bucuresti", amount: 230, items: ["webcam", "tripod"] }
];

// 1) for clasic -> map
const customerNames = orders.map((order) => order.customer);

// 2) for clasic -> filter
const expensiveOrders = orders.filter((order) => order.amount >= 300);

// 3) for clasic -> reduce
const totalRevenue = orders.reduce((sum, order) => sum + order.amount, 0);

// 4) for clasic -> filter + map
const expensiveOrderIds = orders
  .filter((order) => order.amount >= 300)
  .map((order) => order.id);

// 5) for clasic -> reduce (group by city)
const ordersByCity = orders.reduce((acc, order) => {
  acc[order.city] = (acc[order.city] || 0) + 1;
  return acc;
}, {});

// 6) for clasic -> reduce (flatten items)
const allItems = orders.reduce((acc, order) => acc.concat(order.items), []);

console.log("Customer names:", customerNames);
console.log("Expensive orders:", expensiveOrders);
console.log("Total revenue:", totalRevenue);
console.log("Expensive order IDs:", expensiveOrderIds);
console.log("Orders by city:", ordersByCity);
console.log("All items:", allItems);
