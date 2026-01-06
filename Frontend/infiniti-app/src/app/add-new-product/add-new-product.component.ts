import { HttpErrorResponse } from '@angular/common/http';
import { Component,OnInit } from '@angular/core';
import { NgForm } from '@angular/forms';
import { DomSanitizer } from '@angular/platform-browser';
import { ActivatedRoute } from '@angular/router';
import { FileHandle } from '../_model/file_handle.model';
import { Product } from '../_model/product.model';
import { ProductService } from '../_services/product.service';

@Component({
  selector: 'app-add-new-product',
  templateUrl: './add-new-product.component.html',
  styleUrl: './add-new-product.component.css'
})
export class AddNewProductComponent implements OnInit{
  isNewProduct = true;
  product: Product ={
    productId:null,
    productName:"",
    productPrice:0.0,
    productQuantity:0,
    productCategory:"",
    productDescription:"",
    productImages:[],
    imageTypes:[],
    images:[]
  };

  message:string;
  errorMessage:string;
  showMessage:boolean;


  constructor(private productService: ProductService, private sanitizer: DomSanitizer, private activatedRoute: ActivatedRoute){}

  ngOnInit(): void {
    this.product = this.activatedRoute.snapshot.data['product'];

    if(this.product&& this.product.productName){
      this.isNewProduct = false;
    }
    
    showMessage:false;
    this.message=null;
    
  }
addProduct(productForm:NgForm){
  // console.log(this.product);
  const productFormData =  this.prepareFormData(this.product);
  this.productService.addProduct(productFormData).subscribe(
    (response:any) =>{
      // console.log(response);
      productForm.reset();
      this.product.productImages=[];
      this.showMessage=true;
      this.message=response;
    },
    (error:HttpErrorResponse)=>{
      // console.log(error);
      productForm.reset();
      this.product.productImages=[];
      this.showMessage=false;
      // this.message="Error Adding Product";
    }
  );
}

prepareFormData(product: Product): FormData{
  const formData = new FormData();
  formData.append('product', new Blob([JSON.stringify(product)],{type:'application/json'}));
  for(var i = 0;i<product.productImages.length; i++){
    formData.append('imageFile',product.productImages[i].file,product.productImages[i].file.name);
  }

  return formData;
}

onFileSelected(event){
  // console.log(event);
  if(event.target.files){
    const file = event.target.files[0];


    const fileHandle: FileHandle ={
      file: file,
      url: this.sanitizer.bypassSecurityTrustUrl(
        window.URL.createObjectURL(file)
      )
    }

    this.product.productImages.push(fileHandle);
  }
}

removeImages(i: number){
  this.product.productImages.splice(i,1);
}

updateProduct(productForm:NgForm){
  // console.log(this.product);
  const productFormData =  this.prepareFormData(this.product);
  this.productService.updateProduct(productFormData).subscribe(
    (response:any) =>{
      // console.log(response);
      productForm.reset();
      this.product.productImages=[];
      this.showMessage=true;
      this.message=response;
    },
    (error:HttpErrorResponse)=>{
      // console.log(error);
      productForm.reset();
      this.product.productImages=[];
      this.showMessage=false;
      // this.message="Error Updating Product";
    }
  );
}

}
