"use client";

import React, { useEffect, useState } from "react";

// Mock API call - replace with real API integration
const fetchOrders = async () => {
  // Example data structure
  return [
    {
      id: "order1",
      date: "2024-06-10",
      total: 120.5,
      items: [
        { name: "Product A", quantity: 2 },
        { name: "Product B", quantity: 1 },
      ],
    },
    {
      id: "order2",
      date: "2024-05-28",
      total: 75.0,
      items: [{ name: "Product C", quantity: 3 }],
    },
  ];
};

export default function OrdersPage() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchOrders().then((data) => {
      setOrders(data);
      setLoading(false);
    });
  }, []);

  if (loading) return <div>Loading order history...</div>;

  return (
    <div>
      <h1>Order History</h1>
      {orders.length === 0 ? (
        <p>No orders found.</p>
      ) : (
        <ul style={{ listStyle: "none", padding: 0 }}>
          {orders.map((order) => (
            <li
              key={order.id}
              style={{
                border: "1px solid #ccc",
                margin: "1rem 0",
                padding: "1rem",
              }}
            >
              <div>
                <strong>Order Date:</strong> {order.date}
              </div>
              <div>
                <strong>Total Price:</strong> ${order.total.toFixed(2)}
              </div>
              <div>
                <strong>Products:</strong>
                <ul>
                  {order.items.map((item, idx) => (
                    <li key={idx}>
                      {item.name} &times; {item.quantity}
                    </li>
                  ))}
                </ul>
              </div>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
