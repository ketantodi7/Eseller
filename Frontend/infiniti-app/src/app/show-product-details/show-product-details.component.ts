import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { Product } from '../_model/product.model';
import { ProductService } from '../_services/product.service';
import { MatDialog } from '@angular/material/dialog';
import { ShowProductImagesDialogComponent } from '../show-product-images-dialog/show-product-images-dialog.component';
import { ImageProcessingService } from '../_services/image-processing.service';
import { map } from 'rxjs';
import { Router } from '@angular/router';

@Component({
  selector: 'app-show-product-details',
  templateUrl: './show-product-details.component.html',
  styleUrl: './show-product-details.component.css'
})
export class ShowProductDetailsComponent implements OnInit {
  productDetails:Product[]=[];
  displayedColumns: string[] = ['Product Id', 'Product Name', 'Product Category', 'Price','Quantity','Images','Edit','Delete'];
  message:string;
  errorMessage:string;
  showMessage:boolean;
constructor(private productService: ProductService,
  public imageDialog: MatDialog, 
  private imageProcessingService: ImageProcessingService,
  private router: Router) {}

ngOnInit(): void {
    this.getAllProducts();
    showMessage:false;
    this.message=null;
}

public getAllProducts(){
  this.productService.getAllProducts()
  .pipe(
    map((x:Product[], i) => x.map((product:Product)=> this.imageProcessingService.createImages(product)))
  )
  .subscribe(
    (response:Product[])=>{
      this.productDetails= response;
      console.log(response);
    },
    (error:HttpErrorResponse)=>{
      console.log(error);
    }
  );
}

deleteProduct(productId){
this.productService.deleteProduct(productId).subscribe(
  (response:any)=>{
    this.showMessage=true;
      this.message=response;
      this.getAllProducts();
  },
  (error:HttpErrorResponse)=>{
    console.log(error)
    this.showMessage=true;
    this.message="Delete Unsuccessful";
  }
)
}

showImages(product:Product){
  console.log(product);
  this.imageDialog.open(ShowProductImagesDialogComponent,{
    data:{
      images:product.productImages
    },
    height:'500px',
    width:'900px'
  });
}

editProductDetails(productId){
  // console.log(productId);
  this.router.navigate(['/addNewProduct',{productId:productId}]);
}
}
