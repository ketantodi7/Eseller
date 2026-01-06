import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { OrderDetails } from '../_model/order-details.model';
import { Product } from '../_model/product.model';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  constructor(private httpClient: HttpClient) { }

  public addProduct(product:FormData){
    return this.httpClient.post("http://localhost:8087/addProduct",product,{
      responseType: 'text'
    });
  }

  public getAllProducts(){
    return this.httpClient.get<Product[]>("http://localhost:8087/products");
  }

  public deleteProduct(productId){
    return this.httpClient.delete("http://localhost:8087/deleteProduct/"+productId,{
      responseType: 'text'
    });
  }

  public getProductDetailsById(productId){
    return this.httpClient.get<Product>("http://localhost:8087/getProduct/"+productId);
  }

  public updateProduct(product:FormData){
    return this.httpClient.put("http://localhost:8087/updateProduct",product,{
      responseType: 'text'
    });
  }

  public getProductDetails(isSingleProductCheckout, productId, userEmail){
    return this.httpClient.get<Product[]>("http://localhost:8087/getProductDetails/"+isSingleProductCheckout+"/"+productId+"?userEmail="+userEmail);
  }

  public placeOrder(orderDetails: OrderDetails){
    return this.httpClient.post("http://localhost:8085/placeOrder", orderDetails);
  }

  public addToCart(productId, userEmail){
    return this.httpClient.post("http://localhost:8086/addToCart/"+productId, userEmail);
  }

  public getCartDetails(userEmail){
    return this.httpClient.get("http://localhost:8086/getCartDetails?userEmail="+userEmail);
  }
}
