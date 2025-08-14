import axios from "axios";
import { UserType } from "../../types/UserType";

const api = axios.create({
  //FIXME: Configure .env
  baseURL: process.env.VIPERS_API_BASE_URL || "http://localhost:5014/api",
  withCredentials: true,
});

export async function customerLogin(user: UserType): Promise<UserType> {
  try {
    const response = await api.post("/customer/login", user); // just relative path
    return response.data;
  } catch (error) {
    throw error;
  }
}

