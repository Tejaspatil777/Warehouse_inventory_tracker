import React from 'react'
export default function AlertToast({message, onClose}){
  if(!message) return null;
  return (
    <div className="alert">
      <span>{message}</span>
      <button onClick={onClose}>x</button>
    </div>
  )
}
