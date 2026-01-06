package com.shoppingcart.product.service;

import java.util.List;
import java.util.Optional;

import com.shoppingcart.product.exception.InvalidProductException;
import com.shoppingcart.product.model.Product;

public interface ProductService {

	String addProduct(Product product);

	List<Product> getProducts() throws Exception;

	String updateProduct(Product product) throws InvalidProductException;

	String deleteProduct(String productId);

	List<Product> getProductByProductCategory(String category) throws Exception;

//	List<Product> getProductByMerchantId(String merchantId) throws Exception;
	
	Optional<Product> getProductById(String productId) throws InvalidProductException;
	
//	List<Product> getProductByIds(List<String> projectIds);
	
	List<Product> getProductDetails(boolean isSingleProductCheckout, String productId, String userEmail);

}
