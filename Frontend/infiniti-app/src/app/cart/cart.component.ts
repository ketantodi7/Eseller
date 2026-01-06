import { Component,OnInit } from '@angular/core';
import { ProductService } from '../_services/product.service';

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.css'
})
export class CartComponent implements OnInit{
cartDetails: any[] = [];
displayedColumns: string[] = ['Name','Description','Price'];
constructor(private productService: ProductService){}
ngOnInit(): void {
  this.getCartDetails();
    
}

getCartDetails(){
  const userEmail = localStorage.getItem('userEmail');
  // console.log(userEmail);
  this.productService.getCartDetails(userEmail).subscribe(
    (resp:any)=>{
      this.cartDetails = resp;
      console.log(this.cartDetails);
    },
    (error)=>{

    }
  );
}
}
