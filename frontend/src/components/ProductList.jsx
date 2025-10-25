import React from 'react'

export default function ProductList({products}){
  return (
    <div>
      <h2>Products</h2>
      <table>
        <thead><tr><th>ID</th><th>Name</th><th>Qty</th><th>Threshold</th></tr></thead>
        <tbody>
          {products.map(p=> (
            <tr key={p.id}><td>{p.id}</td><td>{p.name}</td><td>{p.quantity}</td><td>{p.reorderThreshold}</td></tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
