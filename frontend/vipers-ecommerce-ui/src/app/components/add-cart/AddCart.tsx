"use client";

import { useCartStore } from "@/store/cartStore";
import { ProductType } from "@/types/ProductType";
import React from "react";

interface AddCartProps {
  product: ProductType;
}

const AddCart: React.FC<AddCartProps> = ({ product }) => {
  const { addToCart } = useCartStore();

  return (
    <>
      <button
        type="button"
        className="mt-2 w-full rounded-md  bg-indigo-600 hover:bg-indigo-500 px-4 py-2 text-white font-semibold transition"
        onClick={() => {
          addToCart(product);
        }}
      >
        Add to Cart
      </button>
    </>
  );
};

export default AddCart;
