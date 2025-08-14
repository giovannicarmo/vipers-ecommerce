import axios from "axios";
import { UserType } from "../../types/UserType";

// const BASE_URL = process.env.VIPERS_API_BASE_URL;
// axios instance
const api = axios.create({
  baseURL: process.env.VIPERS_API_BASE_URL || "http://localhost:5014/api",
  withCredentials: true,
});

// call
export async function customerLogin(user: UserType): Promise<UserType> {
  try {
    const response = await api.post("/customer/login", user); // just relative path
    return response.data;
  } catch (error) {
    throw error;
  }
}

