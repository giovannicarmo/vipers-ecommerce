// frontend/vipers-ecommerce-ui/src/app/orders/summary.tsx

"use client";

import React, { useState, useEffect } from "react";
import { OrderType } from "@/types/OrderType";
import { useUserStore } from "@/store/userStore";
import { getCustomerOrdersById } from "@/services/VipersApiService";
import { Axios, AxiosError } from "axios";
import { normalizeNumberToString } from "@/utils/numberUtils";
import { formatDateReadable } from "@/utils/dateUtils";

const OrderSummary = () => {
  const { user } = useUserStore();

  const [orders, setOrders] = useState<OrderType[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (!user) return;

    setLoading(true);
    getCustomerOrdersById(user!.id)
      .then((orders) => setOrders(orders))
      .catch((error: AxiosError) => {
        console.error(error);
        const errorMsg = error.response
          ? `${error.response?.status} - ${error.response?.statusText}`
          : error.message;

        setError(`Error fetching orders: ${errorMsg}`);
      })
      .finally(() => setLoading(false));
  }, [user]);

  if (!user)
    return (
      <div className="p-32 text-lg text-gray-500 text-center p-4">
        Please log in to view your order history.
      </div>
    );

  if (loading)
    return (
      <div className="p-32 text-lg text-gray-500 text-center p-4">
        Loading order history...
      </div>
    );

  if (error)
    return (
      <div className="p-32 text-lg text-red-500 text-center p-4">{error}</div>
    );

  if (orders.length === 0)
    return (
      <div className="p-32 text-lg text-gray-500 text-center p-4">
        No orders found.
      </div>
    );

  return (
    <div className="mx-auto max-w-2xl px-4 py-16 sm:px-6 sm:py-24 lg:max-w-7xl lg:px-8">
      <h2 className="text-3xl font-bold mb-4 text-gray-900">Order History</h2>
      <div className="overflow-x-auto">
        <table className="w-full table-auto border-collapse border border-gray-300">
          <thead>
            <tr>
              <th className="px-4 py-2 border border-gray-300 text-left text-sm font-medium text-gray-900 bg-gray-100">
                Order Nº
              </th>
              <th className="px-4 py-2 border border-gray-300 text-left text-sm font-medium text-gray-900 bg-gray-100">
                Order Date
              </th>
              <th className="px-4 py-2 border border-gray-300 text-left text-sm font-medium text-gray-900 bg-gray-100">
                Products
              </th>
              <th className="px-4 py-2 border border-gray-300 text-left text-sm font-medium text-gray-900 bg-gray-100">
                Quantity
              </th>
              <th className="px-4 py-2 border border-gray-300 text-left text-sm font-medium text-gray-900 bg-gray-100">
                Total Price
              </th>
            </tr>
          </thead>
          <tbody>
            {orders.map((order) => (
              <tr key={order.id} className="bg-white hover:bg-gray-100">
                <td className="px-4 py-2 border border-gray-300 text-sm text-gray-500">
                  {order.id}
                </td>
                <td className="px-4 py-2 border border-gray-300 text-sm text-gray-500">
                  {formatDateReadable(order!.createdAt)}
                </td>
                <td className="px-4 py-2 border border-gray-300 text-sm text-gray-500">
                  <ul className="space-y-3">
                    {order.orderProducts.map((op, index) => (
                      <li key={index}>
                        {op.product.title} - $
                        {normalizeNumberToString(op.product.price)}
                      </li>
                    ))}
                  </ul>
                </td>
                <td className="px-4 py-2 border border-gray-300 text-sm text-gray-500">
                  <ul className="space-y-3">
                    {order.orderProducts.map((op, index) => (
                      <li key={index}>x{op.quantity}</li>
                    ))}
                  </ul>
                </td>
                <td className="px-4 py-2 border border-gray-300 text-sm text-gray-500">
                  ${normalizeNumberToString(order.totalAmount)}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default OrderSummary;
