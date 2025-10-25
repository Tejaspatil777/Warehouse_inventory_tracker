const BASE = import.meta.env.VITE_API || 'http://localhost:8080/api/inventory';

export async function fetchProducts() {
  const res = await fetch(`${BASE}/products`);
  return res.json();
}

export async function addProduct(product) {
  const res = await fetch(`${BASE}/products`, {
    method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(product)
  });
  return res.text();
}

export async function receiveShipment(id, amount) {
  const res = await fetch(`${BASE}/products/${id}/receive?amount=${amount}`, { method: 'POST' });
  return res.text();
}

export async function fulfillOrder(id, amount) {
  const res = await fetch(`${BASE}/products/${id}/fulfill?amount=${amount}`, { method: 'POST' });
  return res.text();
}
