import { OrderQuantity } from "./order-quantity.model";

export interface OrderDetails{
    userEmail: string;
    Address: string;
    phoneNumber: string;
    orderProductQuantityList:OrderQuantity[] ;
}