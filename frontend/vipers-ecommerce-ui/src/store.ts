import { create } from 'zustand';
import { persist } from 'zustand/middleware';
import { OrderProductType, OrderType } from './types/OrderType';
import { ProductType } from './types/ProductType';
import { UserType } from './types/UserType';

type CartState = {
    cart: OrderType | null;
    isOpen: boolean;
    toggleCart: () => void;
    addToCart: (product: ProductType) => void;
    removeFromCart: (productId: number) => void;
    // submitOrder: () => void;
    // orderStatus: string;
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
                        state.cart.totalAmount += product.price;
                    } else {
                        const loggedUser: UserType = JSON.parse(localStorage.getItem('user') || '{}');

                        state.cart = { 
                            customerId: loggedUser.id ?? null, 
                            orderProducts: [{ product, quantity: 1 }], 
                            totalAmount: product.price 
                        };
                    }
                    return { cart: state.cart };
                }),
            removeFromCart: (productId: number) => 
                set(state => {
                    if (state.cart) {
                        const existingProduct = state.cart.orderProducts.find(op => op.product.id === productId);
                        if (existingProduct) {
                            state.cart.totalAmount -= existingProduct.product.price * existingProduct.quantity;
                            state.cart.orderProducts = state.cart.orderProducts.filter(op => op.product.id !== productId);
                        }
                    }
                    return { cart: state.cart };
                }),
        }),
        {
            name: 'cart-storage',
        }
    )
)