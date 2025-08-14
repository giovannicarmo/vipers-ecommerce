import { ProductType } from "./ProductType";

export type OrderType = {
  id?: number;
  customerId?: number;
  createdAt?: Date;
  totalAmount: number;
  orderProducts: OrderProductType[];
};

type OrderProductType = {
  orderId?: number;
  product: ProductType;
  quantity: number;
};

