import { create } from 'zustand';
import { persist } from 'zustand/middleware';
import { OrderType } from '../types/OrderType';
import { ProductType } from '../types/ProductType';
import { normalizeNumber } from '@/utils/numberUtils';

const CART_STORAGE_KEY = 'cart-storage';

type CartState = {
    cart: OrderType | null;
    isOpen: boolean;
    toggleCart: () => void;
    addToCart: (product: ProductType) => void;
    removeFromCart: (productId: number) => void;
    // submitOrder: () => void;
    clearCart: () => void;
};

export const useCartStore = create<CartState>()(
    persist(
        set => ({
            cart: null,
            isOpen: false,
            toggleCart: () => 
                set(state => ({ isOpen: !state.isOpen })),
            addToCart: (product: ProductType) => 
                set(state => {
                    if (state.cart) {
                        const existingProduct = state.cart.orderProducts.find(op => op.product.id === product.id);
                        if (existingProduct) {
                            existingProduct.quantity += 1;
                        } else {
                            state.cart.orderProducts.push({ product, quantity: 1 });
                        }
                        state.cart.totalAmount += normalizeNumber(product.price);
                    } else {
                        state.cart = { 
                            orderProducts: [{ product, quantity: 1 }], 
                            totalAmount: normalizeNumber(product.price)
                        };
                    }
                    return { cart: state.cart };
                }),
            removeFromCart: (productId: number) => 
                set(state => {
                    if (state.cart) {
                        const existingProduct = state.cart.orderProducts.find(op => op.product.id === productId);
                        if (existingProduct) {
                            state.cart.totalAmount -= normalizeNumber(existingProduct.product.price) * existingProduct.quantity;
                            state.cart.orderProducts = state.cart.orderProducts.filter(op => op.product.id !== productId);
                        }
                    }
                    return { cart: state.cart };
                }),
            clearCart: () => 
                set(state => {
                    state.cart = null;
                    return { cart: state.cart };
                }),
        }),
        {
            name: CART_STORAGE_KEY,
        }
    )
)