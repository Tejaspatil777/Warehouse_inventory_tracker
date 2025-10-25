import React, {useState} from 'react'

export default function AddProductForm({onAdd}){
  const [id,setId]=useState(''); const [name,setName]=useState(''); const [qty,setQty]=useState(0); const [thr,setThr]=useState(1);
  return (
    <form onSubmit={e=>{ e.preventDefault(); onAdd({id:parseInt(id), name, quantity:parseInt(qty), reorderThreshold:parseInt(thr)}); setId(''); setName(''); }}>
      <h3>Add Product</h3>
      <input placeholder="id" value={id} onChange={e=>setId(e.target.value)} />
      <input placeholder="name" value={name} onChange={e=>setName(e.target.value)} />
      <input placeholder="quantity" type="number" value={qty} onChange={e=>setQty(e.target.value)} />
      <input placeholder="threshold" type="number" value={thr} onChange={e=>setThr(e.target.value)} />
      <button type="submit">Add</button>
    </form>
  )
}
