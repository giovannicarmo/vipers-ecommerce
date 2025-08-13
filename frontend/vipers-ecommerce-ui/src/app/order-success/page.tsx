'use client';

import React from 'react';

const OrderSuccessPage: React.FC = () => {
  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-gray-100">
      <div className="bg-white p-8 rounded-lg shadow-md text-center">
        <h1 className="text-3xl font-bold text-green-600 mb-4">Order Placed Successfully!</h1>
        <p className="text-gray-700 text-lg">Thank you for your order. Your order has been successfully submitted.</p>
        <p className="text-gray-600 mt-2">You can continue browsing products or view your order history (if implemented).</p>
        {/* You could add links to product page or order history here */}
        <a href="/products" className="mt-6 inline-block bg-blue-500 text-white py-2 px-4 rounded hover:bg-blue-600 transition duration-200">
          Continue Shopping
        </a>
      </div>
    </div>
  );
};

export default OrderSuccessPage;