import { HttpErrorResponse } from '@angular/common/http';
import { Component,OnInit } from '@angular/core';
import { NgForm } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { OrderDetails } from '../_model/order-details.model';
import { Product } from '../_model/product.model';
import { ProductService } from '../_services/product.service';

@Component({
  selector: 'app-buy-product',
  templateUrl: './buy-product.component.html',
  styleUrl: './buy-product.component.css'
})
export class BuyProductComponent implements OnInit {
productDetails: Product[] = [];

orderDetails: OrderDetails={
  userEmail: "",
    Address: "",
    phoneNumber: "",
    orderProductQuantityList:[] 
}

constructor( private activatedRoute:ActivatedRoute,
  private productService: ProductService,
  private router:Router){}
ngOnInit(): void {
 this.productDetails = this.activatedRoute.snapshot.data['productDetails'];

 this.productDetails.forEach(
  x=> this.orderDetails.orderProductQuantityList.push(
    {productId: x.productId, quantity:1}
  )
 );

 console.log(this.productDetails);
 console.log(this.orderDetails);
    
}

public placeOrder(orderForm: NgForm){
  this.productService.placeOrder(this.orderDetails).subscribe(
    (resp)=>{
      console.log(resp);
      orderForm.reset();
      this,this.router.navigate(["/orderConfirm"]);
    },
    (error:HttpErrorResponse)=>{
      console.log(error);
    }
  )

}

getQuantityForProduct(productId){
  const filteredProduct = this.orderDetails.orderProductQuantityList.filter(
    (productQuantity)=> productQuantity.productId === productId
  );

  return filteredProduct[0].quantity;
}

getCalculatedTotal(productId,productPrice){
  const filteredProduct = this.orderDetails.orderProductQuantityList.filter(
    (productQuantity)=> productQuantity.productId === productId
  );
  return filteredProduct[0].quantity*productPrice;
}

onQuantityChanged(q,productId){
  this.orderDetails.orderProductQuantityList.filter(
    (orderProduct) => orderProduct.productId === productId
  )[0].quantity= q;
}

getCalculatedGrandTotal(){
  let grandTotal = 0;
  this.orderDetails.orderProductQuantityList.forEach(
    (prooductQuantity)=>{
     const price = this.productDetails.filter(product=> product.productId===prooductQuantity.productId)[0].productPrice;
    grandTotal = grandTotal + price* prooductQuantity.quantity;
    }
  );
  return grandTotal;
}
}
