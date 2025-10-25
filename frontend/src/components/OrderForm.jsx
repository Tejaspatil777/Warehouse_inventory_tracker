import React, {useState} from 'react'
export default function OrderForm({onOrder}){
  const [id,setId]=useState(''); const [amt,setAmt]=useState(1);
  return (
    <form onSubmit={e=>{ e.preventDefault(); onOrder(parseInt(id), parseInt(amt)); setId(''); setAmt(1); }}>
      <h3>Fulfill Order</h3>
      <input placeholder="product id" value={id} onChange={e=>setId(e.target.value)} />
      <input type="number" value={amt} onChange={e=>setAmt(e.target.value)} />
      <button type="submit">Fulfill</button>
    </form>
  )
}
