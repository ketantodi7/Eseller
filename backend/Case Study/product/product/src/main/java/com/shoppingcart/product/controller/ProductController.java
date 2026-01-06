package com.shoppingcart.product.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.shoppingcart.product.exception.InvalidProductException;
import com.shoppingcart.product.model.Product;
import com.shoppingcart.product.service.ProductService;

@RestController
@CrossOrigin(origins = "http://localhost:4200") 
public class ProductController {
	@Autowired
	private ProductService productService;

	@GetMapping("/products")
	public List<Product> getProducts() throws Exception {
		     return (productService.getProducts());
	}
	
	@PostMapping(value="/addProduct", consumes= {MediaType.MULTIPART_FORM_DATA_VALUE})
	public ResponseEntity<String> addProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile[] file){
		List<byte[]> l = new ArrayList<>();
		List<String> i = new ArrayList<>();
		
		
//		for(MultipartFile f: file) {
//			l.add(f.getBytes());
//		}
//		product.setImages(l);
		try {
			for(MultipartFile f: file) {
				l.add(f.getBytes());
				i.add(f.getContentType());
			}
			product.setImages(l);
			product.setImageTypes(i);
            String id = productService.addProduct(product);
            return ResponseEntity.status(HttpStatus.CREATED).body("Product added successfully, Product Id = "+id);
        } 
		
		catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding product");
        }
//		return(productService.addProduct(product));
	}
	
	@PutMapping("/updateProduct")
	public ResponseEntity<String> updateProduct(@RequestBody Product product) {
		 try {
	            String id = productService.updateProduct(product);
	            return ResponseEntity.status(HttpStatus.CREATED).body("Update successful, Product Id = "+id);
	        } 
		 catch(InvalidProductException e) {
			 return ResponseEntity.status(HttpStatus.OK).body("Update Unsuccessful, "+e.getMessage());
		 }
		 catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating product");
	        }
//		return(productService.updateProduct(product));
	}
	
	@DeleteMapping("/deleteProduct/{productId}")
	public ResponseEntity<String> deleteProduct(@PathVariable String productId){
//		 String productId = requestBody.get("productId");
		 try {
	            String id = productService.deleteProduct(productId);
	            return ResponseEntity.status(HttpStatus.OK).body("Deleted successfully, Product Id = "+id);
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting product");
	        }
//		return(productService.deleteProduct(productId));
	}
	
	@GetMapping("/products/{category}")
	public List<Product> getProductByCategory(@PathVariable String category) throws Exception{
		return(productService.getProductByProductCategory(category));
	}
	
//	@GetMapping("/myProducts")
//	public List<Product> getProductByMerchantId(@RequestBody Map<String, String> requestBody) throws Exception{
//		String merchantId = requestBody.get("merchantId");
//		return(productService.getProductByMerchantId(merchantId));
//	}
	
	@GetMapping("/getProduct/{productId}")
	public Optional<Product> getProductById(@PathVariable String productId) throws InvalidProductException{
//		String productId = requestBody.get("productId");
		return productService.getProductById(productId);
		
	}
//	@GetMapping("/getAllProducts")
//	public List<Product> getProductByIds(List<String> projectIds){
//		return (productService.getProductByIds(projectIds));
//	}
	
	@GetMapping("/getProductDetails/{isSingleProductCheckout}/{productId}")
	public List<Product> getProductDetails(@PathVariable boolean isSingleProductCheckout,@PathVariable String productId, @RequestParam String userEmail) {
		return productService.getProductDetails(isSingleProductCheckout, productId, userEmail);
	}
	
	@ExceptionHandler(value=Exception.class)
	public String handleException(Exception e) {
		return e.getMessage();
	}

}
