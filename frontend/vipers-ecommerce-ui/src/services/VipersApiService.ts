import axios from "axios";
import { UserType } from "../types/UserType";
import { OrderType } from "@/types/OrderType";

const api = axios.create({
  //FIXME: Configure .env
  baseURL: process.env.VIPERS_API_BASE_URL || "http://localhost:5014/api",
  withCredentials: true,
});

export async function customerLogin(user: UserType): Promise<UserType> {
  try {
    const response = await api.post("/customer/login", user);
    return response.data;
  } catch (error) {
    throw error;
  }
}

export async function concludeOrder(order: OrderType): Promise<OrderType> {
  try {
    const response = await api.post("/order/conclude", order);
    return response.data;
  } catch (error) {
    throw error;
  }
}

export async function getCustomerOrdersById(userId: number): Promise<OrderType[]> {
  try {
    const response = await api.get(`/order/customer/${userId}`);
    return response.data;
  } catch (error) {
    throw error;
  }
}

