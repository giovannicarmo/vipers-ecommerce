"use client";

import React, { use, useMemo, useState } from "react";
import { useCartStore } from "@/store/cartStore";
import {
  Dialog,
  DialogBackdrop,
  DialogPanel,
  DialogTitle,
} from "@headlessui/react";
import {
  ShoppingCartIcon,
  XMarkIcon,
  TrashIcon,
} from "@heroicons/react/24/solid";
import Image from "next/image";
import { normalizeNumberToString } from "@/utils/numberUtils";
import { useUserStore } from "@/store/userStore";
import { concludeOrder } from "@/services/VipersApiService";
import { AxiosError } from "axios";
import { OrderType } from "@/types/OrderType";

const ShoppingCart: React.FC = () => {
  const { cart, isOpen, toggleCart, removeFromCart, clearCart } =
    useCartStore();
  const { user } = useUserStore();

  const [loading, setLoading] = useState(false);

  const isCheckoutDisabled = useMemo(
    () => !user || !cart || cart?.orderProducts.length === 0,
    [user, cart]
  );

  const handleCheckout = async () => {
    setLoading(true);

    if (isCheckoutDisabled) {
      return;
    }

    const requestBody: OrderType = { ...cart!, customerId: user!.id };

    await concludeOrder(requestBody)
      .then(() => {
        toggleCart();
        clearCart();
        alert("Order has been concluded!");
      })
      .catch((error: AxiosError) => {
        console.error("Error concluding order:", error);
        alert(`Error concluding order: ${error.response?.statusText}`);
      })
      .finally(() => setLoading(false));
  };

  return (
    <>
      <button
        type="button"
        className="relative rounded-full p-1 text-gray-400 hover:text-white focus:outline-2 focus:outline-offset-2 focus:outline-indigo-500"
        onClick={() => toggleCart()}
      >
        <ShoppingCartIcon
          aria-hidden="true"
          className="size-8  text-gray-300 hover:text-white"
        />
        {cart && cart.orderProducts.length > 0 && (
          <span className="bg-teal-600 text-white text-sm font-bold rounded-full h-5 w-5 flex items-center justify-center absolute top-0 right-0">
            {cart.orderProducts.length}
          </span>
        )}
      </button>

      <Dialog open={isOpen} onClose={toggleCart} className="relative z-10">
        <DialogBackdrop
          transition
          className="fixed inset-0 bg-gray-500/75 transition-opacity duration-500 ease-in-out data-closed:opacity-0"
        />

        <div className="fixed inset-0 overflow-hidden">
          <div className="absolute inset-0 overflow-hidden">
            <div className="pointer-events-none fixed inset-y-0 right-0 flex max-w-full pl-10 sm:pl-16">
              <DialogPanel
                transition
                className="pointer-events-auto w-screen max-w-md transform transition duration-500 ease-in-out data-closed:translate-x-full sm:duration-700"
              >
                <div className="flex h-full flex-col overflow-y-auto bg-white shadow-xl">
                  <div className="flex-1 overflow-y-auto px-4 py-6 sm:px-6">
                    <div className="flex items-start justify-between">
                      <DialogTitle className="text-lg font-medium text-gray-900">
                        Shopping cart
                      </DialogTitle>
                      <div className="ml-3 flex h-7 items-center">
                        <button
                          type="button"
                          onClick={() => toggleCart()}
                          className="relative -m-2 p-2 text-gray-400 hover:text-gray-500"
                        >
                          <span className="absolute -inset-0.5" />
                          <span className="sr-only">Close panel</span>
                          <XMarkIcon aria-hidden="true" className="size-6" />
                        </button>
                      </div>
                    </div>
                    {cart?.orderProducts.length === 0 ? (
                      <p className="mt-8 text-center text-sm text-gray-500">
                        Your cart is empty
                      </p>
                    ) : (
                      <div className="mt-8">
                        <div className="flow-root">
                          <ul
                            role="list"
                            className="-my-6 divide-y divide-gray-200"
                          >
                            {cart?.orderProducts.map((op) => (
                              <li key={op.product.id} className="flex py-6">
                                <div className="size-24 shrink-0 overflow-hidden rounded-md border border-gray-200">
                                  <Image
                                    alt={op.product.title}
                                    src={op.product.image}
                                    width={400}
                                    height={400}
                                    className="size-full object-cover"
                                  />
                                </div>

                                <div className="ml-4 flex flex-1 flex-col">
                                  <div>
                                    <div className="flex justify-between text-base font-medium text-gray-900">
                                      <h3>{op.product.title}</h3>
                                      <p className="ml-4">
                                        {normalizeNumberToString(
                                          op.product.price
                                        )}
                                      </p>
                                    </div>
                                  </div>
                                  <div className="flex flex-1 items-end justify-between text-sm">
                                    <p className="text-gray-500">
                                      Qty {op.quantity}
                                    </p>
                                    <div className="flex">
                                      <button
                                        type="button"
                                        onClick={() =>
                                          removeFromCart(op.product.id)
                                        }
                                      >
                                        <TrashIcon
                                          className="h-5 w-5 text-red-500"
                                          aria-hidden="true"
                                        />
                                      </button>
                                    </div>
                                  </div>
                                </div>
                              </li>
                            ))}
                          </ul>
                        </div>
                      </div>
                    )}
                  </div>

                  <div className="border-t border-gray-200 px-4 py-6 sm:px-6">
                    <div className="flex justify-between text-base font-medium text-gray-900">
                      <p>Subtotal</p>
                      <p>
                        $
                        {cart && cart.orderProducts.length > 0
                          ? normalizeNumberToString(cart?.totalAmount)
                          : 0}
                      </p>
                    </div>
                    <div className="mt-6">
                      <button
                        type="button"
                        className="w-full rounded-md border border-transparent bg-indigo-600 px-6 py-3 text-base font-medium text-white shadow-xs hover:bg-indigo-700 disabled:opacity-50 disabled:cursor-not-allowed"
                        disabled={isCheckoutDisabled || loading}
                        onClick={() => handleCheckout()}
                      >
                        {loading ? "Processing" : "Checkout"}
                      </button>
                    </div>
                    {!user && (
                      <div className="mt-6 flex justify-center text-center text-sm text-gray-500">
                        <a
                          href="/login"
                          className="font-bold text-indigo-600 hover:text-indigo-500"
                          onClick={() => toggleCart()}
                        >
                          Please, login to checkout
                          <span aria-hidden="true"> &rarr;</span>
                        </a>
                      </div>
                    )}
                  </div>
                </div>
              </DialogPanel>
            </div>
          </div>
        </div>
      </Dialog>
    </>
  );
};

export default ShoppingCart;
