import React, {useEffect, useState} from 'react'
import { fetchProducts, addProduct, receiveShipment, fulfillOrder } from './api'
import ProductList from './components/ProductList'
import AddProductForm from './components/AddProductForm'
import ShipmentForm from './components/ShipmentForm'
import OrderForm from './components/OrderForm'
import AlertToast from './components/AlertToast'

export default function App(){
  const [products, setProducts] = useState([])
  const [alert, setAlert] = useState(null)

  const load = async ()=>{ try { const data = await fetchProducts(); setProducts(data); } catch(e){ console.error(e); } }

  useEffect(()=>{ load() }, [])

  const handleAdd = async (p)=>{ await addProduct(p); await load(); }
  const handleReceive = async (id, amt)=>{ await receiveShipment(id, amt); await load(); }
  const handleFulfill = async (id, amt)=>{ const res = await fulfillOrder(id, amt); if (res && res.startsWith('Insufficient')) setAlert(res); await load(); }

  return (
    <div className="container">
      <h1>Warehouse Inventory Tracker</h1>
      {alert && <AlertToast message={alert} onClose={()=>setAlert(null)} />}
      <div className="grid">
        <div>
          <AddProductForm onAdd={handleAdd} />
          <ShipmentForm onReceive={handleReceive} />
          <OrderForm onOrder={handleFulfill} />
        </div>
        <ProductList products={products} />
      </div>
    </div>
  )
}
